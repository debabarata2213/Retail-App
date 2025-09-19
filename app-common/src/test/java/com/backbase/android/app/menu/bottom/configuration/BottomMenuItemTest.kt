/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.android.app.menu.bottom.configuration

import android.os.Bundle
import com.backbase.android.design.header.TabListConfiguration
import com.backbase.deferredresources.DeferredDrawable
import com.backbase.deferredresources.DeferredText
import com.google.common.truth.Truth.assertThat
import org.junit.Test
import org.junit.jupiter.api.assertThrows

class BottomMenuItemTest {

    @Test
    fun `When no values provided for bottom menu item then builder returns default values`() {
        assertThrows<IllegalStateException> {
            val bottomMenuConfiguration = BottomMenuItem { }
            assertThat(bottomMenuConfiguration.title).isNull()
            assertThat(bottomMenuConfiguration.icon).isEqualTo(DeferredDrawable.Constant(null))
            assertThat(bottomMenuConfiguration.startDestinationArgs).isNull()
            assertThat(bottomMenuConfiguration.tabListConfiguration).isNull()
            assertThat(bottomMenuConfiguration.startDestinationArgs).isNull()
        }
    }

    @Test
    fun `When all values provided for bottom menu item then builder returns default values`() {
        val defaultTabBarConfiguration = TabListConfiguration { }
        val bundle = Bundle()
        val bottomMenuConfiguration = BottomMenuItem {
            title = DeferredText.Constant("Title")
            icon = DeferredDrawable.Constant(null)
            contentDescription = DeferredText.Constant("ContentDescription")
            navGraphResId = 1
            startDestinationArgs = bundle
            tabListConfiguration = defaultTabBarConfiguration
        }
        assertThat(bottomMenuConfiguration.title).isEqualTo(DeferredText.Constant("Title"))
        assertThat(bottomMenuConfiguration.navGraphResId).isEqualTo(1)
        assertThat(bottomMenuConfiguration.icon).isEqualTo(DeferredDrawable.Constant(null))
        assertThat(bottomMenuConfiguration.startDestinationArgs).isEqualTo(bundle)
        assertThat(bottomMenuConfiguration.contentDescription).isEqualTo(DeferredText.Constant("ContentDescription"))
        assertThat(bottomMenuConfiguration.navGraphResId).isEqualTo(1)
        assertThat(bottomMenuConfiguration.tabListConfiguration).isEqualTo(defaultTabBarConfiguration)
    }
}