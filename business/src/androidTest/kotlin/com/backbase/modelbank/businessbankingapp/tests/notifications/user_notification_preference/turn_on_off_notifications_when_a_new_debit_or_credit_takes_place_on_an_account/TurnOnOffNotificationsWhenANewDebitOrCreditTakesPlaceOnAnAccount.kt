package com.backbase.modelbank.businessbankingapp.tests.notifications.user_notification_preference.turn_on_off_notifications_when_a_new_debit_or_credit_takes_place_on_an_account

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.android.uitest.screen.notifications.NotificationsScreen
import com.backbase.android.uitest.screen.notifications.BalanceAndDebitsAndCreditsScreen
import com.backbase.android.uitest.screen.notifications.ManageNotificationsScreen
import com.backbase.android.uitest.screen.notifications.NotificationDetailsScreen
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
    subfeature = "Turn on/off notifications when a new debit or credit takes\n" +
            " place on an account (push, sms, email)"
)
class TurnOnOffNotificationsWhenANewDebitOrCreditTakesPlaceOnAnAccount: BaseTest() {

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
    fun debitOrCreditNotification() = run {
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
        step("Open Debits and Credits section") {
            NotificationDetailsScreen {
                checkIfBalanceWithDebitsAndCreditsSectionsAreDisplayed()
                tapOnDebitsAndCredits()
            }
        }
        step("Enable Push channel for Debits and Credits section") {
            BalanceAndDebitsAndCreditsScreen {
                flakySafely(16000) {
                    checkIfDebitsAndCreditsScreeIsDisplayed()
                    changeAllowNotificationToggle(true)
                    checkIfAllowNotificationSwitchIsChecked()
                    checkIfPushChannelIsDisplayed()
                    pressBack()
                }
            }
        }
        step("Check that Push channel is displayed in Debits and Credits section") {
            NotificationDetailsScreen {
                checkIfBalanceWithDebitsAndCreditsSectionsAreDisplayed()
                checkPushChannelIsEnabled()
                tapOnDebitsAndCredits()
            }
        }
    }
}