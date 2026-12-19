package fr.oreostudios.elsa.mobile

import android.app.*
import android.content.Intent
import android.os.IBinder

class ListeningService : Service() {
    private var capture: LocalCapture? = null
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == "STOP" || intent == null) {
            stopSelf()
            return START_NOT_STICKY
        }
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(NotificationChannel(
            "listening", "Microphone ELSA", NotificationManager.IMPORTANCE_LOW))
        val stop = PendingIntent.getService(this, 1,
            Intent(this, ListeningService::class.java).setAction("STOP"),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
        startForeground(1, Notification.Builder(this, "listening")
            .setSmallIcon(android.R.drawable.ic_btn_speak_now)
            .setContentTitle("ELSA — microphone actif")
            .setContentText("Capture locale de test, aucun envoi audio")
            .setOngoing(true)
            .addAction(Notification.Action.Builder(null, "Arrêter", stop).build())
            .build())
        if (capture == null) {
            try {
                capture = LocalCapture().also { it.start() }
            } catch (_: Exception) {
                stopSelf()
            }
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        capture?.close()
        capture = null
        stopForeground(STOP_FOREGROUND_REMOVE)
        super.onDestroy()
    }
}
