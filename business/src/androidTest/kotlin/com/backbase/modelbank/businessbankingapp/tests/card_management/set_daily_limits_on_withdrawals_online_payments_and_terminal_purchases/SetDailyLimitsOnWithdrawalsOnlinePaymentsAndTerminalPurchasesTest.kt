package com.backbase.modelbank.businessbankingapp.tests.card_management.manage_spending_limitms.set_daily_limits_on_withdrawals_online_payments_and_terminal_purchases

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.spending_limits.SpendingLimitsEditLimitScreen
import com.backbase.android.uitest.screen.cards.spending_limits.SpendingLimitsSelectOptionScreen
import com.backbase.android.uitest.screen.cards.spending_limits.SpendingLimitsSelectFrequencyScreen
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Card Management")
@TestMapping(
    journey = "Card Management",
    feature = "Manage spending limits",
    subfeature = "Set daily limits on withdrawals, online payments, and terminal purchases"
)

class SetDailyLimitsOnWithdrawalsOnlinePaymentsAndTerminalPurchasesTest : BaseTest() {

    @Before
    fun setup() {
        authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
    }

    @Test
    fun test_set_daily_limits_on_withdrawals_online_payments_and_terminal_purchases() = run {
        val newLimit = "5005"

        step("Navigate to the Card details screen") {
            flakySafely() {
                BottomHub {
                    openAccountsHub()
                }
                HeaderTab {
                    tapOnHeaderTabWithText(R.string.bb_cards_tab)
                }
            }
        }

        step("Switch to the active card and unlock card if needed") {
            CardDetailsScreen {
                flakySafely(45000) {
                    switchToActiveCard()
                }
            }
            CardManagementHelper {
                addNewCardIfNeeded(IdentityAuthenticationCredentials.PASSCODE)
                activateCardIfNeeded(IdentityAuthenticationCredentials.PASSCODE)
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
