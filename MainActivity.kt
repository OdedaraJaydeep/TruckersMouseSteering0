package com.example.truckersmousesteering

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 28)
        }
        layout.addView(TextView(this).apply {
            text = "Experimental mouse steering\n\n1. Enable the accessibility service.\n2. Allow display over other apps.\n3. Start the steering pad, then open the game.\n4. Move the mouse over the floating pad to send steering swipes.\n\nThis is a prototype, not a guaranteed global mouse mapper."
            textSize = 17f
        })
        layout.addView(Button(this).apply {
            text = "Enable accessibility service"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        })
        layout.addView(Button(this).apply {
            text = "Allow display over other apps"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")))
            }
        })
        layout.addView(Button(this).apply {
            text = "Start floating steering pad"
            setOnClickListener { startService(Intent(this@MainActivity, OverlayService::class.java)) }
        })
        layout.addView(Button(this).apply {
            text = "Stop floating steering pad"
            setOnClickListener { stopService(Intent(this@MainActivity, OverlayService::class.java)) }
        })
        layout.addView(TextView(this).apply {
            text = "\nSensitivity is adjustable on the floating pad. Keep the pad visible while playing."
            textSize = 14f
        })
        setContentView(layout)
    }
}
