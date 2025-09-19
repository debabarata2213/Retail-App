package com.backbase.modelbank.businessbankingapp.tests.card_management.change_pin

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen.switchToCardWithType
import com.backbase.android.uitest.screen.cards.change_pin.ChangePinCvvScreen
import com.backbase.android.uitest.screen.cards.change_pin.ChangePinScreen
import com.backbase.android.uitest.screen.cards.change_pin.ChangePinSuccessScreen
import com.backbase.android.uitest.screen.cards.change_pin.ConfirmPinScreen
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
    feature = "Change pin",
    subfeature = "Change card pin"
)

class ChangePinCardTest : BaseTest() {

    @Before
    fun setup() {
        authorize()
    }

    @Test
    fun test_change_pin_code_for_debit_card() = run {

        var cardNumber = ""

        step("Navigate to the Card details screen") {
            flakySafely(20000) {
                BottomHub {
                    openAccountsHub()
                }
                HeaderTab {
                    tapOnHeaderTabWithText(R.string.bb_cards_tab)
                }
            }
        }

        step("Switch to the debit card") {
            flakySafely(45000) {
                switchToCardWithType(TestData.CardType.DEBIT)
            }
            CardManagementHelper {
                addNewCardIfNeeded(IdentityAuthenticationCredentials.PASSCODE)
                activateCardIfNeeded(IdentityAuthenticationCredentials.PASSCODE)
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
