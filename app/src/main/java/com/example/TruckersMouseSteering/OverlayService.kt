package com.example.truckersmousesteering

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView
import kotlin.math.abs

class OverlayService : Service() {
    private lateinit var wm: WindowManager
    private var view: LinearLayout? = null
    private var sensitivity = 1.0f
    private var lastX = 0f
    private var lastDispatch = 0L

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (view == null) showPad()
        return START_STICKY
    }

    private fun showPad() {
        if (!SettingsCompat.canDraw(this)) return
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(14, 10, 14, 10)
            setBackgroundColor(0xCC202A36.toInt())
        }
        panel.addView(TextView(this).apply {
            text = "MOUSE STEER • move over pad"
            setTextColor(0xFFFFFFFF.toInt())
            textSize = 12f
        })
        panel.addView(SeekBar(this).apply {
            max = 200
            progress = 100
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                    sensitivity = (progress.coerceAtLeast(10) / 100f)
                }
                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            })
        })
        panel.setOnHoverListener { _, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_HOVER_ENTER -> lastX = event.x
                MotionEvent.ACTION_HOVER_MOVE -> {
                    val dx = event.x - lastX
                    lastX = event.x
                    val now = System.currentTimeMillis()
                    if (abs(dx) > 1.5f && now - lastDispatch > 140) {
                        SteeringAccessibilityService.instance?.steer(
                            if (dx > 0) 1f else -1f,
                            (abs(dx) * sensitivity * 2.0f).coerceAtMost(140f)
                        )
                        lastDispatch = now
                    }
                }
            }
            true
        }
        val type = if (Build.VERSION.SDK_INT >= 26)
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else WindowManager.LayoutParams.TYPE_PHONE
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL
            y = 180
        }
        wm.addView(panel, params)
        view = panel
    }

    override fun onDestroy() {
        view?.let { try { wm.removeView(it) } catch (_: Exception) {} }
        view = null
        super.onDestroy()
    }
}
