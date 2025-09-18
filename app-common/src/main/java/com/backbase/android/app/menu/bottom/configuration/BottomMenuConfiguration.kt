/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.android.app.menu.bottom.configuration

import androidx.annotation.NavigationRes
import dev.drewhamilton.poko.Poko

/**
 * Configuration options for the bottom menu screen.
 *
 * @property items The list of items to show in the bottom menu. Generally should contain 2-5 items.
 * @property rootNavigationRes main root navigation resource that is used in bottom menu screen.
 */
@Poko
class BottomMenuConfiguration private constructor(
    val items: List<BottomMenuItem>,
    @NavigationRes val rootNavigationRes: Int
) {

    private lateinit var builder: Builder

    /**
     * Builds upon the current instance of [BottomMenuConfiguration].
     *
     * @property initializer applied after the builder's fields are initialised to the values
     * of the respective fields current instance of [BottomMenuConfiguration].
     *
     * @return a new instance of [BottomMenuConfiguration],.
     */
    fun buildUpon(initializer: Builder.() -> Unit): BottomMenuConfiguration =
        builder.apply(initializer).build()

    /**
     * A builder for this configuration class.
     *
     * Should be used directly by Java callers. Kotlin callers should use the DSL function instead.
     */
    class Builder {
        /**
         * @see [BottomMenuConfiguration.items]
         */
        @set:JvmSynthetic
        var items: List<BottomMenuItem> = emptyList()

        /**
         * @see [BottomMenuConfiguration.rootNavigationRes]
         */
        @set:JvmSynthetic
        var rootNavigationRes: Int = 0

        /**
         * Build the [BottomMenuConfiguration] with configured properties.
         */
        fun build() = BottomMenuConfiguration(
            items = items,
            rootNavigationRes = rootNavigationRes,
        ).also {
            it.builder = this
        }
    }
}

/**
 * DSL function to create a [BottomMenuConfiguration] in Kotlin.
 */
// DSL initializer
@JvmSynthetic // Hide from Java callers who should use Builder
public fun BottomMenuConfiguration(
    initializer: BottomMenuConfiguration.Builder.() -> Unit
): BottomMenuConfiguration = BottomMenuConfiguration.Builder().apply(initializer).build()
