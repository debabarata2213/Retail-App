package com.backbase.modelbank.retailbankingapp.tests.card_management.lock_or_unlock_cards.block_unblock_a_debit_or_credit_card_temporarily

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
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
    feature = "Lock or unlock cards",
    subfeature = "Block/unblock a debit or credit card temporarily"
)

class BlockUnblockADebitOrCreditCardTemporarilyTest : BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun test_block_unblock_a_debit_or_credit_card_temporarily() = run {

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