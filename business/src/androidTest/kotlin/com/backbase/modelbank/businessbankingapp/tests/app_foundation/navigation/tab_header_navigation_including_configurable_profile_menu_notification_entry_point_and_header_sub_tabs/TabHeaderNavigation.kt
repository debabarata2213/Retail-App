package com.backbase.modelbank.businessbankingapp.tests.app_foundation.navigation.tab_header_navigation_including_configurable_profile_menu_notification_entry_point_and_header_sub_tabs

import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.moremenu.MoreMenuScreen
import com.backbase.android.uitest.screen.notifications.NotificationsScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("App Foundation")
@TestMapping(
    journey = "App Foundation",
    feature = "Navigation",
    subfeature = "Tab Header navigation including configurable profile\n" +
            " menu, notification entry point, and header sub-tabs"
)
class TabHeaderNavigation: BaseTest() {

    @Before
    fun setUp() = run {
        step("Authorize user") {
            authorize()
        }
    }

    @Test
    fun checkEntryPoints() = run {
        step("Check if dashboard screen is displayed") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
        step("Check if user is able to open notifications screen") {
            HeaderTab {
                tapOnNotificationBell()
            }
            NotificationsScreen {
                checkNotificationListIsDisplayed()
                pressBack()
            }
        }
        step("Check if user is able to open more menu screen") {
            HeaderTab {
                tapOnAvatar()
            }
            MoreMenuScreen {
                checkIfScreenIsDisplayed()
            }
        }
    }
}