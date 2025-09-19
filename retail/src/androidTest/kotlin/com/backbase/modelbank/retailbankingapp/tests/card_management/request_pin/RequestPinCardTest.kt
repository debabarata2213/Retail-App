package com.backbase.modelbank.retailbankingapp.tests.card_management.request_pin

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen.switchToCardWithType
import com.backbase.android.uitest.screen.cards.request_pin.RequestPinCvvScreen
import com.backbase.android.uitest.screen.cards.request_pin.RequestPinScreen
import com.backbase.android.uitest.screen.cards.request_pin.RequestPinSuccessScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Card Management")
@TestMapping(
    journey = "Card Management",
    feature = "Request pin",
    subfeature = "Request card pin"
)

class RequestPinCardTest : BaseTest() {

    @Before
    override fun launchApp() {
        userName = userData.usernameSuper
        super.launchApp()
    }

    @Test
    fun test_request_pin_for_credit_card() = run {

        var cardNumber = ""

        step("Navigate to the Card details screen") {
            flakySafely(20000) {
                TopBar {
                    openCards()
                }
            }
        }

        step("Switch to the credit card") {
            flakySafely(45000) {
                switchToCardWithType(TestData.CardType.CREDIT)
            }
            CardManagementHelper {
                addNewCardIfNeeded(userData.passcode)
                activateCardIfNeeded(userData.passcode)
            }
        }

        step("Request pin card") {
            CardDetailsScreen {
                cardNumber = getCurrentCardLast4Digits()
                tapRequestPin()
            }

            RequestPinCvvScreen {
                RequestPinCvvScreen.validateToolbar()
                RequestPinCvvScreen.validateScreenContent()
                RequestPinCvvScreen.enterCvv(TestData.CardInfo.CVV)
            }

            RequestPinScreen {
                validateToolbar()
                hasDeliveryAddress()
                tapRequestPin()
            }

        }

        step("Validate request pin executed successfully") {
            RequestPinSuccessScreen {
                RequestPinSuccessScreen.validateRequestPinSuccessScreen()
                RequestPinSuccessScreen.tapOnDoneButton()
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
