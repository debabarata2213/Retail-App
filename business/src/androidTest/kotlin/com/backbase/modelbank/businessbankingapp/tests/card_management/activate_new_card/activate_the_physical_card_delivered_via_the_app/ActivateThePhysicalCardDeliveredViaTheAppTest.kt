package com.backbase.modelbank.businessbankingapp.tests.card_management.activate_new_card.activate_the_physical_card_delivered_via_the_app

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.activate_card.ActivateCardCvvScreen
import com.backbase.android.uitest.screen.cards.activate_card.ActivateCardSuccessScreen
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardAddressConfirmationScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardProductListScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardSuccessScreen
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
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
    feature = "Activate new card",
    subfeature = "Activate the physical card delivered via the app"
)

class ActivateThePhysicalCardDeliveredViaTheAppTest : BaseTest() {

    @Before
    fun setup() {
        authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
    }

    @Test
    fun test_activate_the_physical_card_delivered_via_the_app() = run {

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

        step("Order a new card before activating") {
            CardDetailsScreen {
                flakySafely(45000) {
                    tapOnNewCardProductButton()
                }
            }
            NewCardProductListScreen {
                switchToCardProduct(TestData.CardProduct.STANDARD)
                tapOnGetCardButton()
            }
            NewCardAddressConfirmationScreen {
                tapOnOrderNewCardButton()
            }
            IdentityPasscodeScreen {
                flakySafely(15000) {
                    validateTransactionPasscodeScreenIsDisplayed()
                    enterPasscodeForTransaction(IdentityAuthenticationCredentials.PASSCODE)
                }
            }
            NewCardSuccessScreen {
                tapOnDoneButton()
            }
            CardDetailsScreen {
                flakySafely(15000) {
                    waitForLoading()
                }
                validateCardStatus(TestData.CardStatus.INACTIVE)
            }
        }

        step("Activate new card") {
            CardDetailsScreen {
                validateInactiveCardAlert()
                tapActivateCard()
            }
            ActivateCardCvvScreen {
                validateActivateCardScreen()
                enterCvv(TestData.CardInfo.CVV)
                tapActivateButton()
            }
            IdentityPasscodeScreen {
                flakySafely(15000) {
                    validateTransactionPasscodeScreenIsDisplayed()
                    enterPasscodeForTransaction(IdentityAuthenticationCredentials.PASSCODE)
                }
            }
            ActivateCardSuccessScreen {
                validateCardActivatedSuccessScreen()
                tapOnDoneButton()
            }
        }

        step("Validate the card is active") {
            CardDetailsScreen {
                validateCardStatus(TestData.CardStatus.ACTIVE)
                validateInlineAlertIsNotDisplayed()
            }
        }
    }
}