/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.android.app.menu.bottom.configuration

import android.os.Bundle
import androidx.annotation.IdRes
import androidx.navigation.NavDestination
import com.backbase.android.design.header.TabHeaderFragment
import com.backbase.android.design.header.TabListConfiguration
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.google.android.material.bottomnavigation.BottomNavigationView
import dev.drewhamilton.poko.Poko

/**
 * Model representing a single item on the bottom navigation menu.
 * @property title The title of the navigation item. Should be concise as to fit in a limited area.
 * @property icon The icon to show above the item's title. Tint will be applied by the menu.
 * @property startDestinationArgs Optional arguments passed to the navigation graph's start destination.
 * @property contentDescription Accessibility Label of this [BottomMenuItem].
 * @property navGraphResId An [action][NavDestination.getAction] id or a destination id to navigate to of every [BottomMenuItem] in [BottomNavigationView]
 * @property tabListConfiguration TabListConfiguration for list of tab with neo nav design.
 */
@Poko
class BottomMenuItem private constructor(
    val title: DeferredText,
    val icon: DeferredDrawable,
    val startDestinationArgs: Bundle?,
    val contentDescription: DeferredText?,
    @IdRes val navGraphResId: Int,
    val tabListConfiguration: TabListConfiguration?
) {

    private lateinit var builder: Builder

    /**
     * A builder for this configuration class
     *
     * Should be directly used by Java consumers. Kotlin consumers should use DSL function.
     */
    class Builder {
        /**
         * @see [BottomMenuItem.title]
         */
        var title: DeferredText? = null

        /**
         * @see [BottomMenuItem.icon]
         */
        var icon: DeferredDrawable = DeferredDrawable.Constant(null)

        /**
         * @see [BottomMenuItem.startDestinationArgs]
         */
        var startDestinationArgs: Bundle? = null

        /**
         * @see [BottomMenuItem.contentDescription]
         */
        var contentDescription: DeferredText? = null

        /**
         * @see [BottomMenuItem.navGraphResId]
         */
        @IdRes
        var navGraphResId: Int = 0

        /**
         * @see [BottomMenuItem.tabListConfiguration]
         */
        var tabListConfiguration: TabListConfiguration? = null

        /**
         * Build the [BottomMenuItem] with configured properties.
         */
        fun build() = BottomMenuItem(
            title = checkNotNull(title) { "Menu item must have a title" },
            icon = icon,
            startDestinationArgs = startDestinationArgs,
            contentDescription = contentDescription,
            navGraphResId = navGraphResId,
            tabListConfiguration = tabListConfiguration
        ).also {
            it.builder = this
        }
    }

    /**
     * Builds upon the current instance of [BottomMenuItem].
     *
     * @property initializer applied after the builder's fields are initialised to the values
     * of the respective fields current instance of [BottomMenuItem].
     *
     * @return a new instance of [BottomMenuItem],
     * with the values provided through [initializer] replacing the respective ones
     * from the current instance of [BottomMenuItem].
     */
    fun buildUpon(initializer: Builder.() -> Unit): BottomMenuItem =
        builder.apply(initializer).build()
}

/**
 * DSL to create [BottomMenuItem]
 */
// Factory DSL
@JvmSynthetic
fun BottomMenuItem(initializer: BottomMenuItem.Builder.() -> Unit): BottomMenuItem =
    BottomMenuItem.Builder().apply(initializer).build()

fun BottomMenuItem.toBundle(): Bundle =
    Bundle().apply {
        putParcelable(
            TabHeaderFragment.TabListConfigurationKey,
            tabListConfiguration
        )
        startDestinationArgs?.let { putAll(it) }
    }
