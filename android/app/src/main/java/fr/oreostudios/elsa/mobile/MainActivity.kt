package fr.oreostudios.elsa.mobile

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.CheckBox

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 48, 32, 32)
        }
        layout.addView(TextView(this).apply {
            text = "ELSA — Mode écoute local"
            textSize = 24f
        })
        val consent = CheckBox(this).apply {
            text = "Toutes les personnes présentes acceptent la capture audio."
        }
        layout.addView(consent)
        layout.addView(Button(this).apply {
            text = "Activer le microphone"
            setOnClickListener {
                if (!consent.isChecked) return@setOnClickListener
                val permissions = mutableListOf(Manifest.permission.RECORD_AUDIO)
                if (android.os.Build.VERSION.SDK_INT >= 33)
                    permissions.add(Manifest.permission.POST_NOTIFICATIONS)
                val missing = permissions.filter { checkSelfPermission(it) != PackageManager.PERMISSION_GRANTED }
                if (missing.isNotEmpty()) requestPermissions(missing.toTypedArray(), 1)
                else startForegroundService(Intent(this@MainActivity, ListeningService::class.java))
            }
        })
        layout.addView(Button(this).apply {
            text = "Arrêter / mode privé"
            setOnClickListener {
                stopService(Intent(this@MainActivity, ListeningService::class.java))
                consent.isChecked = false
            }
        })
        setContentView(layout)
    }
}
