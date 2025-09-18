package com.backbase.modelbank.businessbankingapp.tests.card_management.lock_or_unlock_cards.temporarily_block_unblock_debit_credit_card

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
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
    feature = "Lock or unlock cards",
    subfeature = "Block/unblock a debit or credit card temporarily"
)

class TemporarilyBlockUnblockDebitCreditCard : BaseTest() {

    @Before
    fun setup() {
        authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
    }

    @Test
    fun test_block_unblock_a_debit_or_credit_card_temporarily() = run {

        step("Navigate to the Card details screen") {
            flakySafely {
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

        step("Lock the card") {
            CardDetailsScreen {
                setLockUnlockCardSwitchTo(true)
                validateCardLockedAlert()
                validateCardStatus(TestData.CardStatus.LOCKED)
            }
        }

        step("Unlock the card") {
            CardDetailsScreen {
                setLockUnlockCardSwitchTo(false)
                validateCardStatus(TestData.CardStatus.ACTIVE)
            }
        }
    }
}