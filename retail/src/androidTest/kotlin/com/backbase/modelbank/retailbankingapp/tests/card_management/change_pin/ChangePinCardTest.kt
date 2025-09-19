package com.backbase.modelbank.retailbankingapp.tests.card_management.change_pin

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen.switchToCardWithType
import com.backbase.android.uitest.screen.cards.change_pin.ChangePinCvvScreen
import com.backbase.android.uitest.screen.cards.change_pin.ChangePinScreen
import com.backbase.android.uitest.screen.cards.change_pin.ChangePinSuccessScreen
import com.backbase.android.uitest.screen.cards.change_pin.ConfirmPinScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Test

@Tag("Card Management")
@TestMapping(
    journey = "Card Management",
    feature = "Change pin",
    subfeature = "Change card pin"
)

class ChangePinCardTest : BaseTest() {

    @Test
    fun test_change_pin_code_for_debit_card() = run {

        var cardNumber = ""

        step("Navigate to the Card details screen") {
            flakySafely(20000) {
                TopBar {
                    openCards()
                }
            }
        }

        step("Switch to the debit card") {
            flakySafely(45000) {
                switchToCardWithType(TestData.CardType.DEBIT)
            }
            CardManagementHelper {
                addNewCardIfNeeded(userData.passcode)
                activateCardIfNeeded(userData.passcode)
            }
        }

        step("Change pin card") {
            CardDetailsScreen {
                cardNumber = getCurrentCardLast4Digits()
                tapChangePin()
            }

            ChangePinCvvScreen {
                ChangePinCvvScreen.validateToolbar()
                ChangePinCvvScreen.validateScreenContent()
                ChangePinCvvScreen.enterCvv(TestData.CardInfo.CVV)
            }

            ChangePinScreen {
                validateToolbar()
                validateCardNumber(cardNumber)
                validateCardType(TestData.CardType.DEBIT)
                validateMessageAndDescription()
                enterNewPin(TestData.CardInfo.PIN)
            }

            ConfirmPinScreen {
                validateToolbar()
                validateCardNumber(cardNumber)
                validateCardType(TestData.CardType.DEBIT)
                checkIfMessageIsDisplayed()
                confirmNewPin(TestData.CardInfo.PIN)
                tapOnConfirmNewPin()
            }
        }

        step("Validate pin is changed") {
            ChangePinSuccessScreen {
                ChangePinSuccessScreen.validateChangePinSuccessScreen()
                ChangePinSuccessScreen.tapOnDoneButton()
            }

            CardDetailsScreen {
                flakySafely(20000) {
                    waitForLoading()
                    validateCardExists(cardNumber, true)
                }
            }
        }
    }
}
