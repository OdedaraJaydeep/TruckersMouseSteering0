package com.example.truckersmousesteering

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.view.accessibility.AccessibilityEvent

class SteeringAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}

    fun steer(direction: Float, distance: Float) {
        val w = resources.displayMetrics.widthPixels.toFloat()
        val h = resources.displayMetrics.heightPixels.toFloat()
        val centerX = w * 0.5f
        val centerY = h * 0.78f
        val delta = (direction * distance).coerceIn(-w * 0.18f, w * 0.18f)
        val path = Path().apply {
            moveTo(centerX, centerY)
            lineTo((centerX + delta).coerceIn(2f, w - 2f), centerY)
        }
        val gesture = GestureDescription.Builder()
            .addStroke(GestureDescription.StrokeDescription(path, 0, 120))
            .build()
        dispatchGesture(gesture, null, null)
    }

    companion object {
        @Volatile var instance: SteeringAccessibilityService? = null
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
    }

    override fun onDestroy() {
        instance = null
        super.onDestroy()
    }
}
