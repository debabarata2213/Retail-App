package com.backbase.modelbank.businessbankingapp.tests.card_management.request_pin

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen.switchToCardWithType
import com.backbase.android.uitest.screen.cards.request_pin.RequestPinCvvScreen
import com.backbase.android.uitest.screen.cards.request_pin.RequestPinScreen
import com.backbase.android.uitest.screen.cards.request_pin.RequestPinSuccessScreen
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
    feature = "Request pin",
    subfeature = "Request card pin"
)

class RequestPinCardTest : BaseTest() {

    @Before
    fun setup() {
        authorize(TestData.User.ZERO_APPROVAL_USER_UN)
    }

    @Test
    fun test_request_pin_for_credit_card() = run {

        var cardNumber = ""

        step("Navigate to the Card details screen") {
            flakySafely(20000)  {
                BottomHub {
                    openAccountsHub()
                }
                HeaderTab {
                    tapOnHeaderTabWithText(R.string.bb_cards_tab)
                }
            }
        }

        step("Switch to the credit card") {
            flakySafely(45000) {
                switchToCardWithType(TestData.CardType.CREDIT)
            }
            CardManagementHelper {
                addNewCardIfNeeded(IdentityAuthenticationCredentials.PASSCODE)
                activateCardIfNeeded(IdentityAuthenticationCredentials.PASSCODE)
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
