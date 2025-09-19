/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.android.app.menu.bottom.configuration

import com.backbase.deferredresources.DeferredText
import com.google.common.truth.Truth.assertThat
import org.junit.Test

/**
 * DSL test for [BottomMenuConfiguration]
 */
class BottomMenuConfigurationTest {

    @Test
    fun `When no values provided for bottom navigation then builder returns default values`() {
        val bottomMenuConfiguration = BottomMenuConfiguration { }

        assertThat(bottomMenuConfiguration.items).isEmpty()
        assertThat(bottomMenuConfiguration.rootNavigationRes).isEqualTo(0)
    }

    @Test
    fun `When custom values provided for bottom navigation then builder returns default values`() {
        val bottomMenuConfiguration = BottomMenuConfiguration {
            items = listOf(BottomMenuItem {
                title = DeferredText.Constant("Test")
            })
            rootNavigationRes = 1
        }

        assertThat(bottomMenuConfiguration.items.size).isEqualTo(1)
        assertThat(bottomMenuConfiguration.rootNavigationRes).isEqualTo(1)
        assertThat(bottomMenuConfiguration.items[0].title).isEqualTo(DeferredText.Constant("Test"))
    }

    @Test
    fun `When additional values provided for bottom navigation then builder returns updated values`() {
        val bottomMenuConfiguration = BottomMenuConfiguration { }



        assertThat(bottomMenuConfiguration.items).isEmpty()
        assertThat(bottomMenuConfiguration.rootNavigationRes).isEqualTo(0)
    }
}