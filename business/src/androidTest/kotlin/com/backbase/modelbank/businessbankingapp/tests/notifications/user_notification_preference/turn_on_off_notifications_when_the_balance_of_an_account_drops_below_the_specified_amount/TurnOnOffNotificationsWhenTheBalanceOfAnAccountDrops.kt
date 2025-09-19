package com.backbase.modelbank.businessbankingapp.tests.notifications.user_notification_preference.turn_on_off_notifications_when_the_balance_of_an_account_drops_below_the_specified_amount

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.android.uitest.screen.notifications.BalanceAndDebitsAndCreditsScreen
import com.backbase.android.uitest.screen.notifications.NotificationDetailsScreen
import com.backbase.android.uitest.screen.notifications.NotificationsScreen
import com.backbase.android.uitest.screen.notifications.ManageNotificationsScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Notifications")
@TestMapping(
    journey = "Notifications",
    feature = "User Notification Preference",
    subfeature = "Turn on/off notifications when the balance of an \n" +
            "account drops below the specified amount \n" +
            "(push, sms, email)"
)
class TurnOnOffNotificationsWhenTheBalanceOfAnAccountDrops: BaseTest() {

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
        }
    }

    @After
    fun tearDown() = run {
        step("Disable notifications") {
            BalanceAndDebitsAndCreditsScreen {
                changeAllowNotificationToggle(false)
                confirmTurnOffNotifications()
                checkIfAllowNotificationSwitchIsNotChecked()
            }
        }
    }

    @Test
    fun balanceNotification() = run {
        step("Open Notification Preferences screen") {
            NotificationsScreen {
                tapNotificationSettings()
            }
        }
        step("Open first account preferences") {
            ManageNotificationsScreen {
                tapOnFirstAccount()
            }
        }
        step("Open Balance section") {
            NotificationDetailsScreen {
                checkIfBalanceWithDebitsAndCreditsSectionsAreDisplayed()
                tapOnLowBalance()
            }
        }
        step("Set Balance amount") {
            BalanceAndDebitsAndCreditsScreen {
                flakySafely(16000) {
                    checkIfBalanceScreenIsDisplayed()
                    changeAllowNotificationToggle(true)
                    checkIfBalanceFieldIsDisplayed()
                    checkIfPushChannelIsDisplayed()
                    changeBalanceAmountTo(90)
                    tapSaveAmountButton()
                    pressBack()
                }
            }
        }
        step("Check that Push channel is displayed in Balance section") {
            NotificationDetailsScreen {
                checkIfBalanceWithDebitsAndCreditsSectionsAreDisplayed()
                checkPushChannelForBalanceIsEnabled()
                tapOnLowBalance()
            }
        }
    }
}
