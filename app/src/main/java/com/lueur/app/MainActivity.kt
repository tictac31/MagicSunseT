package com.lueur.app

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.webkit.GeolocationPermissions
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { _ -> }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createNotificationChannel()
        requestAppPermissions()
        scheduleBackgroundSkyCheck()

        webView = WebView(this)
        setContentView(webView)

        val settings: WebSettings = webView.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.setGeolocationEnabled(true)
        settings.allowFileAccess = true

        webView.webViewClient = WebViewClient()
        webView.webChromeClient = object : WebChromeClient() {
            override fun onGeolocationPermissionsShowPrompt(
                origin: String,
                callback: GeolocationPermissions.Callback
            ) {
                callback.invoke(origin, true, false)
            }
        }

        webView.addJavascriptInterface(AndroidBridge(this), "AndroidLueur")
        webView.loadUrl("file:///android_asset/index.html")
    }

    private fun requestAppPermissions() {
        val permissions = mutableListOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissions.add(Manifest.permission.POST_NOTIFICATIONS)
        }
        val missing = permissions.filter {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }
        if (missing.isNotEmpty()) {
            permissionLauncher.launch(missing.toTypedArray())
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Alertes Ciel Remarquable",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications lorsque le lever ou coucher de soleil s'annonce exceptionnel"
            }
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }
    }

    private fun scheduleBackgroundSkyCheck() {
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val workRequest = PeriodicWorkRequestBuilder<SkyCheckWorker>(6, TimeUnit.HOURS)
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "LueurSkyCheck",
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }

    inner class AndroidBridge(private val context: Context) {
        @JavascriptInterface
        fun saveSettings(lat: Double, lon: Double, threshold: Int, enabled: Boolean) {
            val prefs = context.getSharedPreferences("lueur_prefs", Context.MODE_PRIVATE)
            prefs.edit()
                .putFloat("lat", lat.toFloat())
                .putFloat("lon", lon.toFloat())
                .putInt("threshold", threshold)
                .putBoolean("alerts_enabled", enabled)
                .apply()
        }

        @JavascriptInterface
        fun saveApiKey(apiKey: String) {
            val prefs = context.getSharedPreferences("lueur_prefs", Context.MODE_PRIVATE)
            prefs.edit()
                .putString("sunsethue_key", apiKey.trim())
                .apply()
        }

        @JavascriptInterface
        fun fetchSunsethue(lat: Double, lon: Double, apiKey: String): String {
            return try {
                val url = URL("https://api.sunsethue.com/forecast?latitude=$lat&longitude=$lon")
                val conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "GET"
                conn.setRequestProperty("x-api-key", apiKey.trim())
                conn.setRequestProperty("Accept", "application/json")
                conn.connectTimeout = 10000
                conn.readTimeout = 10000

                val code = conn.responseCode
                if (code == 200) {
                    conn.inputStream.bufferedReader().use { it.readText() }
                } else {
                    val errBody = conn.errorStream?.bufferedReader()?.use { it.readText() } ?: ""
                    "ERROR_HTTP:$code:$errBody"
                }
            } catch (e: Exception) {
                "ERROR_NET:${e.javaClass.simpleName}: ${e.message}"
            }
        }

        @JavascriptInterface
        fun sendTestNotification(title: String, message: String) {
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val notification = NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_menu_compass)
                .setContentTitle(title)
                .setContentText(message)
                .setStyle(NotificationCompat.BigTextStyle().bigText(message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .build()
            manager.notify(1001, notification)
        }
    }

    companion object {
        const val CHANNEL_ID = "lueur_sky_alerts"
    }
}
