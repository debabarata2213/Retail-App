package com.backbase.modelbank.retailbankingapp.tests.family_banking.cards.change_pin_code_for_debit_credit_cards

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.change_pin.ChangePinCvvScreen
import com.backbase.android.uitest.screen.cards.change_pin.ChangePinScreen
import com.backbase.android.uitest.screen.cards.change_pin.ChangePinSuccessScreen
import com.backbase.android.uitest.screen.cards.change_pin.ConfirmPinScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.households.ParticipantListScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Family Banking")
@TestMapping(
    journey = "Family Banking",
    feature = "Cards",
    subfeature = "Change PIN code for debit/credit cards"
)

class ChangePinCodeForDebitCreditCardsFamilyBankingTest : BaseTest() {
    @Before
    override fun launchApp() {
        userName = userData.usernameFamily
        super.launchApp()

        application(appInitializationRule) {
            MainBottomMenuScreen {
                openTab(R.id.retailAccountsTab)
            }
            TopBar {
                openFamily()
            }
            ParticipantListScreen {
                tapOnParticipantWithName(userData.familyChildName)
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
    fun test_change_pin_code_for_debit_credit_cards() = run {
        var cardNumber = ""

        step("Validate Cards tile on the Participant Dashboard screen") {
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                }
            }
        }
        step("Navigate to the Cards management via Cards tile") {
            DashboardScreen {
                navigateToTheCardsJourneyViaTile()
            }
            CardDetailsScreen {
                flakySafely(20000) {
                    waitForLoading()
                    switchToActiveCard()
                }
                hasTitle()
            }
            CardManagementHelper {
                activateCardIfNeeded(userData.passcode)
            }
        }
        step("Change PIN for the child's card") {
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
                    validateCurrentCardNumber(cardNumber)
                }
            }
        }
    }
}