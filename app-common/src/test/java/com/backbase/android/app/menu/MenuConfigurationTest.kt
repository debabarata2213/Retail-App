/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.android.app.menu

import com.backbase.android.app.menu.bottom.configuration.BottomMenuConfiguration
import com.backbase.android.app.menu.bottom.configuration.BottomMenuItem
import com.backbase.android.design.header.AvatarConfiguration
import com.backbase.android.design.header.TopBarConfiguration
import com.backbase.deferredresources.DeferredText
import com.google.common.truth.Truth.assertThat
import org.junit.Test

/**
 * DSL test for [MenuConfiguration]
 */
class MenuConfigurationTest {

    @Test
    fun `When no values provided for menu configuration then builder returns default values`() {
        val menuConfiguration = MenuConfiguration { }

        assertThat(menuConfiguration.topBarConfiguration).isNull()
        assertThat(menuConfiguration.bottomMenuConfiguration).isEqualTo(BottomMenuConfiguration {  })
    }

    @Test
    fun `When custom values provided for menu configuration then builder returns custom values`() {
        val customTopBarConfiguration = TopBarConfiguration {
            title = "Title"
            subtitle = "subTitle"
            avatar = AvatarConfiguration {
                initials = "TT"
            }
        }

        val customBottomMenuConfiguration = BottomMenuConfiguration {
            items = listOf(BottomMenuItem {
                title = DeferredText.Constant("Test")
            })
            rootNavigationRes = 1
        }
        val menuConfiguration = MenuConfiguration {
            topBarConfiguration = customTopBarConfiguration
            bottomMenuConfiguration = customBottomMenuConfiguration
        }

        assertThat(menuConfiguration.topBarConfiguration).isEqualTo(customTopBarConfiguration)
        assertThat(menuConfiguration.bottomMenuConfiguration).isEqualTo(customBottomMenuConfiguration)
    }
}