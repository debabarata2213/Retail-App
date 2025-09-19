package com.backbase.modelbank.retailbankingapp.tests.card_management.manage_spending_limitms.set_daily_limits_on_withdrawals_online_payments_and_terminal_purchases

import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.spending_limits.SpendingLimitsEditLimitScreen
import com.backbase.android.uitest.screen.cards.spending_limits.SpendingLimitsSelectOptionScreen
import com.backbase.android.uitest.screen.cards.spending_limits.SpendingLimitsSelectFrequencyScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Test

@Tag("Card Management")
@TestMapping(
    journey = "Card Management",
    feature = "Manage spending limits",
    subfeature = "Set daily limits on withdrawals, online payments, and terminal purchases"
)

class SetDailyLimitsOnWithdrawalsOnlinePaymentsAndTerminalPurchasesTest : BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun test_set_daily_limits_on_withdrawals_online_payments_and_terminal_purchases() = run {
        val newLimit = "5005"

        step("Navigate to the Card details screen") {
            flakySafely(20000) {
                TopBar {
                    openCards()
                }
            }
        }

        step("Switch to the active card and unlock card if needed") {
            CardDetailsScreen {
                flakySafely(60000) {
                    switchToActiveCard()
                }
            }
            CardManagementHelper {
                addNewCardIfNeeded(userData.passcode)
                activateCardIfNeeded(userData.passcode)
            }
            CardDetailsScreen {
                setLockUnlockCardSwitchTo(false)
            }
        }

        step("Navigate to spending limits") {
            CardDetailsScreen {
                tapCardSpendingLimits()
            }
        }

        step("Change limit") {
            SpendingLimitsSelectOptionScreen {
                validateSpendingLimitsSelectOptionScreen()
                validateDefaultLimitOptions()
                tapOnAtmLimitType()
            }
            SpendingLimitsSelectFrequencyScreen {
                validateDailyLimitOption()
                tapOnDailyLimitOption()
            }
            SpendingLimitsEditLimitScreen {
                enterNewLimitAmount(newLimit)
                tapOnUpdate()
            }
        }

        step("Validate that limit is updated") {
            SpendingLimitsSelectFrequencyScreen {
                validateDailyLimitOptionHasValue(newLimit)
            }
        }
    }
}
