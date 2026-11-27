package com.lueur.app

import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class SkyCheckWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        val prefs = context.getSharedPreferences("lueur_prefs", Context.MODE_PRIVATE)
        val enabled = prefs.getBoolean("alerts_enabled", true)
        if (!enabled) return@withContext Result.success()

        val lat = prefs.getFloat("lat", 48.8566f).toDouble()
        val lon = prefs.getFloat("lon", 2.3522f).toDouble()
        val threshold = prefs.getInt("threshold", 70)

        try {
            val apiUrl = "https://api.open-meteo.com/v1/forecast?latitude=$lat&longitude=$lon" +
                "&hourly=cloud_cover_low,cloud_cover_mid,cloud_cover_high&timezone=auto&forecast_days=1"
            val conn = URL(apiUrl).openConnection() as HttpURLConnection
            conn.connectTimeout = 10000
            conn.readTimeout = 10000
            val response = conn.inputStream.bufferedReader().use { it.readText() }
            val json = JSONObject(response)
            val hourly = json.getJSONObject("hourly")
            val lowArr = hourly.getJSONArray("cloud_cover_low")
            val midArr = hourly.getJSONArray("cloud_cover_mid")
            val highArr = hourly.getJSONArray("cloud_cover_high")

            // Evaluate around sunset hour (~18h)
            val idx = minOf(18, lowArr.length() - 1)
            val low = lowArr.getDouble(idx)
            val mid = midArr.getDouble(idx)
            val high = highArr.getDouble(idx)

            val score = computeSkyScore(low, mid, high)
            if (score >= threshold) {
                val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                val notification = NotificationCompat.Builder(context, MainActivity.CHANNEL_ID)
                    .setSmallIcon(android.R.drawable.ic_menu_compass)
                    .setContentTitle("Ciel remarquable annoncé ($score%)")
                    .setContentText("Conditions idéales pour le coucher de soleil aujourd'hui. Préparez votre appareil photo !")
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setAutoCancel(true)
                    .build()
                manager.notify(2002, notification)
            }
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }

    private fun computeSkyScore(low: Double, mid: Double, high: Double): Int {
        // High & mid clouds catch the red/orange light; low clouds block the horizon
        val canvasBonus = (high * 0.55 + mid * 0.45).coerceIn(0.0, 65.0)
        val horizonPenalty = (low * 0.65)
        val base = 35.0 + canvasBonus - horizonPenalty
        return base.toInt().coerceIn(5, 98)
    }
}
