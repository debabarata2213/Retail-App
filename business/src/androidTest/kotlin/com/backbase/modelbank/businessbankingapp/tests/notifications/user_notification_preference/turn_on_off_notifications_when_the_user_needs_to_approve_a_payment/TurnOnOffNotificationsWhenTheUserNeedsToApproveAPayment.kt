package com.backbase.modelbank.businessbankingapp.tests.notifications.user_notification_preference.turn_on_off_notifications_when_the_user_needs_to_approve_a_payment

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.android.uitest.screen.notifications.ManageNotificationsScreen
import com.backbase.android.uitest.screen.notifications.ManageNotificationsScreen.ToggleItem.PAYMENTS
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
    subfeature = "Turn on/off notifications when the user needs to approve payment"
)
class TurnOnOffNotificationsWhenTheUserNeedsToApproveAPayment: BaseTest() {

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
            step("Open Awaiting your action section") {
                ManageNotificationsScreen {
                    clickAwaitingYourAction()
                }
            }
        }
    }

    @Test
    fun turnOnOffNotificationsWhenTheUserNeedsToApproveAPayment() = run {
        step("Turn off notifications for payments") {
            ManageNotificationsScreen {
                setToggleState(PAYMENTS, false)
                confirmTurnOffNotifications()
                pressBack()
            }
            ManageNotificationsScreen {
                clickAwaitingYourAction()
            }
        }
        step("Check if toggle is disabled") {
            ManageNotificationsScreen {
                checkToggleState(PAYMENTS, false)
            }
        }
        step("Turn on notifications for payments") {
            ManageNotificationsScreen {
                setToggleState(PAYMENTS, true)
                pressBack()
            }
            ManageNotificationsScreen {
                clickAwaitingYourAction()
            }
        }
        step("Check if toggle is enabled") {
            ManageNotificationsScreen {
                checkToggleState(PAYMENTS, true)
            }
        }
    }
}