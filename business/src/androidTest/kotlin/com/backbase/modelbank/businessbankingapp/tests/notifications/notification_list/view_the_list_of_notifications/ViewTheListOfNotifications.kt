package com.backbase.modelbank.businessbankingapp.tests.notifications.notification_list.view_the_list_of_notifications

import com.backbase.android.uitest.screen.notifications.NotificationsScreen
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Notifications")
@TestMapping(
    journey = "Notifications",
    feature = "Notification List",
    subfeature = "View the list of notifications"
)
class ViewTheListOfNotifications: BaseTest() {

    @Before
    fun setUp() = run {
        step("Authorize") {
            authorize()
        }
        step("Open notifications screen") {
            HeaderTab {
                tapOnAvatar()
            }
            moreMenuScreen {
                tapNotificationsButton()
            }
        }
    }

    @Test
    fun viewTheListOfNotifications() = run {
        step("Validate notification list") {
            NotificationsScreen {
                checkSettingsButtonIsDisplayed()
                checkMarkAllAsReadButtonIsDisplayed()
                checkNotificationListIsDisplayed()
            }
        }
    }
}