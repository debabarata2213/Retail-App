package com.backbase.android.app.ext

import android.content.Context
import android.content.ContextWrapper
import android.content.res.Configuration
import android.view.Window
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.LifecycleOwner

/**
 * Checks if the current device is in light mode.
 *
 * @return `true` if the device is in light mode, `false` otherwise.
 */
fun Context.isInLightMode(): Boolean {
    val currentNightMode = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
    return currentNightMode == Configuration.UI_MODE_NIGHT_NO
}

/**
 * Retrieves the [LifecycleOwner] associated with the given [Context].
 */
fun Context?.getLifeCycleOwner(): AppCompatActivity? = when (this) {
    is ContextWrapper -> if (this is AppCompatActivity) this else this.baseContext.getLifeCycleOwner()
    else -> null
}

fun setStatusBarTheme(window: Window, isStatusBarDark: Boolean) {
    WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars =
        !isStatusBarDark
}

fun setNavigationBarTheme(window: Window, isNavigationBarDark: Boolean) {
    WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightNavigationBars =
        !isNavigationBarDark
}