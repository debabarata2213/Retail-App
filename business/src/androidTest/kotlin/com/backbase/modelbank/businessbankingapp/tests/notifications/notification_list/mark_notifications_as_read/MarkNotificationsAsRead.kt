package com.backbase.modelbank.businessbankingapp.tests.notifications.notification_list.mark_notifications_as_read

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
    subfeature = "Mark notifications as read"
)
class MarkNotificationsAsRead: BaseTest() {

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
    fun markNotificationsAsRead() = run {
        step("Mark notifications as read") {
            NotificationsScreen {
                checkSettingsButtonIsDisplayed()
                checkMarkAllAsReadButtonIsDisplayed()
                tapMarkAllAsReadButton()
            }
        }
        step("Validate notifications are read") {
            NotificationsScreen {
                checkNotificationsAreRead()
            }
        }
    }
}