package com.backbase.modelbank.businessbankingapp.tests.notifications.user_notification_preference.turn_on_off_notifications_when_the_initiated_batch_or_payment_in_batch_is_rejected

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.android.uitest.screen.notifications.ManageNotificationsScreen
import com.backbase.android.uitest.screen.notifications.ManageNotificationsScreen.ToggleItem.BATCHES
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
    feature = "User Notification Preference",
    subfeature = "Turn on/off notifications when the initiated batch or payment in batch is rejected"
)
class TurnOnOffNotificationsWhenTheInitiatedBatchOrPaymentInBatchIsRejected: BaseTest() {

    @Before
    fun setup() = run {
        step("Authorize and open Notifications screen") {
            authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
            HeaderTab {
                tapOnAvatar()
            }
            moreMenuScreen {
                tapNotificationsButton()
            }
            step("Open Notification Preferences screen") {
                NotificationsScreen {
                    tapNotificationSettings()
                }
            }
            step("Open Requests you made section") {
                ManageNotificationsScreen {
                    clickRequestsYouMade()
                }
            }
        }
    }

    @Test
    fun turnOnOffNotificationsWhenTheInitiatedBatchOrPaymentInBatchIsRejected() = run {
        step("Turn off notifications for batches") {
            ManageNotificationsScreen {
                setToggleState(BATCHES, false)
                confirmTurnOffNotifications()
                pressBack()
            }
            ManageNotificationsScreen {
                clickRequestsYouMade()
            }
        }
        step("Check if toggle is disabled") {
            ManageNotificationsScreen {
                checkToggleState(BATCHES, false)
            }
        }
        step("Turn on notifications for batches") {
            ManageNotificationsScreen {
                setToggleState(BATCHES, true)
                pressBack()
            }
            ManageNotificationsScreen {
                clickRequestsYouMade()
            }
        }
        step("Check if toggle is enabled") {
            ManageNotificationsScreen {
                checkToggleState(BATCHES, true)
            }
        }
    }
}