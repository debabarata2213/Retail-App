/*
 * Created by Backbase R&D B.V. on 17/09/2024.
 */
package com.backbase.android.app.locale

import android.content.Context
import android.content.res.Configuration
import androidx.core.os.ConfigurationCompat
import com.backbase.deferredresources.DeferredText
import java.util.Locale

/**
 * A [DeferredText] which resolves the [displayName][Locale.getDisplayName] of a [Context]'s primary locale.
 */
object LocaleDeferredText : DeferredText {

    /**
     * Resolves to the capitalized [Locale.getDisplayName] for [context]'s primary locale. In the rare case that
     * [context] has no locales, [Locale.getDefault] is used instead. In the extra-rare case the [Locale.getDefault] is
     * also null, resolves to an empty string.
     */
    override fun resolve(context: Context): CharSequence {
        val locale = context.primaryLocale ?: Locale.getDefault()
        return locale?.getDisplayName(locale)?.capitalize(locale) ?: ""
    }

    /**
     * Get the primary [Locale] for this [Context], or null if there is none.
     */
    private val Context.primaryLocale: Locale?
        get() = resources.configuration.primaryLocale

    /**
     * Get the primary [Locale] for this [Configuration], or null if there is none.
     */
    private val Configuration.primaryLocale: Locale?
        get() {
            val list = ConfigurationCompat.getLocales(this)
            return if (list.isEmpty) null else list[0]
        }
}
