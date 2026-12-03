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
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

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
        val apiKey = prefs.getString("sunsethue_key", "")?.trim() ?: ""

        var bestScore = -1
        var bestLabel = "Coucher de soleil"
        var bestTime = ""
        var sunsethueSuccess = false

        // 1. Priorité à Sunsethue si une clé API est enregistrée
        if (apiKey.isNotEmpty()) {
            try {
                val url = URL("https://api.sunsethue.com/forecast?latitude=$lat&longitude=$lon")
                val conn = url.openConnection() as HttpURLConnection
                conn.setRequestProperty("x-api-key", apiKey)
                conn.connectTimeout = 10000
                conn.readTimeout = 10000

                if (conn.responseCode == 200) {
                    val response = conn.inputStream.bufferedReader().use { it.readText() }
                    val dataArray = JSONObject(response).optJSONArray("data")
                    if (dataArray != null && dataArray.length() > 0) {
                        // Vérifie les 2 prochains événements (prochain lever et prochain coucher)
                        val count = minOf(2, dataArray.length())
                        for (i in 0 until count) {
                            val item = dataArray.getJSONObject(i)
                            val score = Math.round(item.optDouble("quality", 0.0) * 100).toInt()
                            if (score > bestScore) {
                                bestScore = score
                                val type = item.optString("type", "sunset")
                                bestLabel = if (type == "sunrise") "Lever de soleil" else "Coucher de soleil"
                                bestTime = formatEventTime(item.optString("time", ""))
                            }
                        }
                        sunsethueSuccess = true
                    }
                }
            } catch (_: Exception) {
                // Bascule sur Open-Meteo en cas de problème réseau
            }
        }

        // 2. Mode secours Open-Meteo uniquement si Sunsethue n'est pas configuré ou indisponible
        if (!sunsethueSuccess) {
            try {
                val apiUrl = "https://api.open-meteo.com/v1/forecast?latitude=$lat&longitude=$lon" +
                    "&daily=sunrise,sunset&hourly=cloud_cover_low,cloud_cover_mid,cloud_cover_high&timezone=auto&forecast_days=1"
                val conn = URL(apiUrl).openConnection() as HttpURLConnection
                conn.connectTimeout = 10000
                conn.readTimeout = 10000
                val response = conn.inputStream.bufferedReader().use { it.readText() }
                val json = JSONObject(response)
                val daily = json.getJSONObject("daily")
                val hourly = json.getJSONObject("hourly")
                val lowArr = hourly.getJSONArray("cloud_cover_low")
                val midArr = hourly.getJSONArray("cloud_cover_mid")
                val highArr = hourly.getJSONArray("cloud_cover_high")

                val srStr = daily.getJSONArray("sunrise").getString(0)
                val srHour = srStr.substring(11, 13).toIntOrNull() ?: 7
                val srIdx = minOf(srHour, lowArr.length() - 1)
                val srScore = computeSkyScore(
                    lowArr.getDouble(srIdx),
                    midArr.getDouble(srIdx),
                    highArr.getDouble(srIdx)
                )

                val ssStr = daily.getJSONArray("sunset").getString(0)
                val ssHour = ssStr.substring(11, 13).toIntOrNull() ?: 18
                val ssIdx = minOf(ssHour, lowArr.length() - 1)
                val ssScore = computeSkyScore(
                    lowArr.getDouble(ssIdx),
                    midArr.getDouble(ssIdx),
                    highArr.getDouble(ssIdx)
                )

                if (srScore >= ssScore) {
                    bestScore = srScore
                    bestLabel = "Lever de soleil"
                    bestTime = srStr.substring(11, 16)
                } else {
                    bestScore = ssScore
                    bestLabel = "Coucher de soleil"
                    bestTime = ssStr.substring(11, 16)
                }
            } catch (_: Exception) {
                return@withContext Result.retry()
            }
        }

        if (bestScore >= threshold) {
            val timeInfo = if (bestTime.isNotEmpty()) " prévu à $bestTime" else ""
            val message = "$bestLabel$timeInfo. Conditions idéales, préparez votre appareil photo !"
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val notification = NotificationCompat.Builder(context, MainActivity.CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_menu_compass)
                .setContentTitle("$bestLabel remarquable ($bestScore%)")
                .setContentText(message)
                .setStyle(NotificationCompat.BigTextStyle().bigText(message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .build()
            manager.notify(2002, notification)
        }

        Result.success()
    }

    private fun formatEventTime(rawTime: String): String {
        if (rawTime.isEmpty()) return ""
        return try {
            val normalized = rawTime
                .replace("Z", "+0000")
                .replace(Regex("([+-]\\d\\d):(\\d\\d)$"), "$1$2")
            val parser = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US)
            val date = parser.parse(normalized) ?: return rawTime.substringAfter("T", "").take(5)
            val formatter = SimpleDateFormat("HH:mm", Locale.FRANCE)
            formatter.timeZone = TimeZone.getDefault()
            formatter.format(date)
        } catch (_: Exception) {
            rawTime.substringAfter("T", "").take(5)
        }
    }

    private fun computeSkyScore(low: Double, mid: Double, high: Double): Int {
        val canvasBonus = (high * 0.55 + mid * 0.45).coerceIn(0.0, 65.0)
        val horizonPenalty = (low * 0.65)
        val base = 35.0 + canvasBonus - horizonPenalty
        return base.toInt().coerceIn(5, 98)
    }
}
