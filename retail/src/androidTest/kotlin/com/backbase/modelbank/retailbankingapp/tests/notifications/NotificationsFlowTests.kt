package com.backbase.modelbank.retailbankingapp.tests.notifications

import com.backbase.android.uitest.screen.common.application
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.notifications.BalanceAndDebitsAndCreditsScreen
import com.backbase.modelbank.retailbankingapp.screen.notifications.NotificationDetailScreen
import com.backbase.modelbank.retailbankingapp.screen.notifications.NotificationJourney
import com.backbase.modelbank.retailbankingapp.screen.notifications.NotificationJourney.tapNotificationSettings
import com.backbase.modelbank.retailbankingapp.screen.notifications.NotificationSettingScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import org.junit.After
import org.junit.Before
import org.junit.Test

class NotificationsFlowTests : BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            TopBar {
                openNotifications()
            }
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun givenMoreJourneyLaunched_whenUserTapsNotificationIcon_showsNotificationsJourney() = run {
        run {
            NotificationJourney {
                checkNotificationsListScreenIsDisplayed()
            }
        }
    }

    @Test
    fun givenNotificationsJourneyLaunched_whenUserTapsSettingsIcon_showsManageNotificationsScreen() =
        run {
            NotificationDetailScreen {
                tapNotificationSettings()
            }
            NotificationSettingScreen {
                checkNotificationSettingScreenIsDisplayed()
            }
        }

    @Test
    fun givenNotificationsSettingsLaunched_whenUserTapsAccount_showsNotificationDetailsScreen() =
        run {
            NotificationDetailScreen {
                tapNotificationSettings()
            }
            NotificationSettingScreen {
                tapOnFirstAccount()
            }
            NotificationDetailScreen {
                checkNotificationDetailIsDisplayed()
            }
        }

    @Test
    fun givenManageNotificationPreferencesLaunched_wheUserTapOnBalanceScreen_BalanceScreenIsAvailableForUpdating() =
        run {
            NotificationDetailScreen {
                tapNotificationSettings()
            }
            NotificationSettingScreen {
                tapOnFirstAccount()
            }
            NotificationDetailScreen {
                balanceWithDebitsAndCreditsOptionsAreDisplayed()
                tapOnLowBalance()
            }
            BalanceAndDebitsAndCreditsScreen {
                flakySafely(timeoutMs = 10_000) {
                    changeAllowNotificationToggle(true)
                    balanceFieldIsDisplayed()
                    pushChannelIsDisplayed()
                    changeBalanceAmountTo(90)
                    closeSoftKeyboard()
                    pressBack()
                    balanceFieldIsDisplayed()
                    pushChannelIsDisplayed()
                    amountIsNotChanged(DEFAULT_BALANCE_AMOUNT)
                    changeAllowNotificationToggle(false)
                    confirmTurnOffNotifications()
                    hasAllowNotificationSwitchIsNotChecked()
                }
            }
        }

    @Test
    fun givenManageNotificationPreferencesLaunched_wheUserTapOnDebitsAndCreditsScreen_NewTransactionIsAvailableForUpdating() =
        run {
            NotificationDetailScreen {
                tapNotificationSettings()
            }
            NotificationSettingScreen {
                tapOnFirstAccount()
            }
            NotificationDetailScreen {
                balanceWithDebitsAndCreditsOptionsAreDisplayed()
                tapOnDebitsAndCredits()
            }
            BalanceAndDebitsAndCreditsScreen {
                flakySafely(timeoutMs = 10_000) {
                    debitsAndCreditsScreeIsDisplayed()
                    changeAllowNotificationToggle(true)
                    hasAllowNotificationSwitchIsChecked()
                    pushChannelIsDisplayed()
                    changeAllowNotificationToggle(false)
                    confirmTurnOffNotifications()
                    hasAllowNotificationSwitchIsNotChecked()
                }
            }
        }

    companion object {
        const val DEFAULT_BALANCE_AMOUNT = "$0"
    }
}