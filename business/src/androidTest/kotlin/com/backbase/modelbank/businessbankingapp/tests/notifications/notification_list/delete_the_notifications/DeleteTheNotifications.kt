package com.backbase.modelbank.businessbankingapp.tests.notifications.notification_list.delete_the_notifications

import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.android.uitest.screen.notifications.NotificationsScreen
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
    subfeature = "Delete the notifications"
)
class DeleteTheNotifications: BaseTest() {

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
    fun deleteTheNotification() = run {
        var firstNotificationText = ""
        var secondNotificationTextIsSame = false
        var notificationsCount = 0
        step("Delete first notification") {
            NotificationsScreen {
                checkSettingsButtonIsDisplayed()
                checkMarkAllAsReadButtonIsDisplayed()
                firstNotificationText = getFirstNotificationTitle()
                secondNotificationTextIsSame = checkIfSecondNotificationTitleIsSame(firstNotificationText)
                notificationsCount = getNotificationsCount()
                deleteFirstNotification()
            }
        }
        step("Validate notification is deleted") {
            NotificationsScreen {
                checkSettingsButtonIsDisplayed()
                checkMarkAllAsReadButtonIsDisplayed()
                checkPreviewTextForFirstNotificationHasNoValue(firstNotificationText, secondNotificationTextIsSame, notificationsCount)
            }
        }
    }
}