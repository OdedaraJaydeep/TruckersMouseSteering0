package com.example.truckersmousesteering

import android.content.Context
import android.provider.Settings

object SettingsCompat {
    fun canDraw(context: Context): Boolean =
        android.os.Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(context)
}
