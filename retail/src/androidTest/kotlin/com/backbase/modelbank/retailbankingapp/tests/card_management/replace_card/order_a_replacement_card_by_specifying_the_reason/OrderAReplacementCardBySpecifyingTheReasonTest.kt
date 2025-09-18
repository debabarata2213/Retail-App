package com.backbase.modelbank.retailbankingapp.tests.card_management.replace_card.order_a_replacement_card_by_specifying_the_reason

import com.backbase.android.uitest.screen.TestData.CardStatus.CANCELLED
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.replace_card.ReplaceCardAddressConfirmationScreen
import com.backbase.android.uitest.screen.cards.replace_card.ReplaceCardScreen
import com.backbase.android.uitest.screen.cards.replace_card.ReplaceCardSuccessScreen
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
    feature = "Order new card",
    subfeature = "Order a replacement card by specifying the reason (e.g. damaged, stolen, lost)"
)

class OrderAReplacementCardBySpecifyingTheReasonTest : BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun test_order_a_replacement_card_by_specifying_the_reason() = run {

        var cardNumber = ""

        step("Navigate to the Card details screen") {
            flakySafely(20000) {
                TopBar {
                    openCards()
                }
            }
        }

        step("Switch to the active card") {
            CardDetailsScreen {
                flakySafely(60000) {
                    switchToPhysicalCard()
                }
            }
            CardManagementHelper {
                addNewCardIfNeeded(userData.passcode)
                activateCardIfNeeded(userData.passcode)
            }
        }

        step("Replace card") {
            CardDetailsScreen {
                cardNumber = getCurrentCardLast4Digits()
                tapReplaceCard()
            }
            ReplaceCardScreen {
                validateReplaceCardScreen()
                tapOnDamagedCardReason()
            }
            ReplaceCardAddressConfirmationScreen {
                validateReplaceCardAlert()
                validateDeliveryDetails()
                tapOnReplaceCard()
            }
            flakySafely {
                ReplaceCardSuccessScreen {
                    validateReplaceCardSuccessScreen()
                    tapOnDoneButton()
                }
            }
        }

        step("Validate that replaced card has cancelled status") {
            CardDetailsScreen {
                checkIfCardExist(cardNumber)
                validateCardStatus(CANCELLED)
            }
        }
    }
}