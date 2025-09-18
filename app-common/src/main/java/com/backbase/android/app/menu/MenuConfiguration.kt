/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.android.app.menu

import com.backbase.android.app.menu.bottom.configuration.BottomMenuConfiguration
import com.backbase.android.design.header.TopBarConfiguration
import dev.drewhamilton.poko.Poko

/**
 * Configuration to set top and bottom menu.
 *
 * @property topBarConfiguration Configuration to change the TopBar inside the TabHeaderFragment.
 * @property bottomMenuConfiguration Configuration options for the bottom menu screen.
 */
@Poko
class MenuConfiguration private constructor(
    val topBarConfiguration: TopBarConfiguration?,
    val bottomMenuConfiguration: BottomMenuConfiguration
) {
    /**
     * A builder for this configuration class.
     *
     * Should be used directly by Java callers. Kotlin callers should use the DSL initializer instead.
     */
    class Builder {

        /**
         * @see [MenuConfiguration.topBarConfiguration]
         */
        var topBarConfiguration: TopBarConfiguration? = null

        /**
         * @see [MenuConfiguration.bottomMenuConfiguration]
         */
        var bottomMenuConfiguration: BottomMenuConfiguration = BottomMenuConfiguration { }

        /**
         * Build the [MenuConfiguration] with configured properties.
         */
        fun build() = MenuConfiguration(
            topBarConfiguration,
            bottomMenuConfiguration
        )
    }
}

/**
 * DSL to create [MenuConfiguration]
 */
@JvmSynthetic
fun MenuConfiguration(initializer: MenuConfiguration.Builder.() -> Unit) =
    MenuConfiguration.Builder().apply(initializer).build()