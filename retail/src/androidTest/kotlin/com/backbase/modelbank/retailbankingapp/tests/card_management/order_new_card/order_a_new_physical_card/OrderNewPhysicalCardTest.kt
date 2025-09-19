package com.backbase.modelbank.retailbankingapp.tests.card_management.order_new_card.order_a_new_physical_card

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardAddressConfirmationScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardProductListScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardSuccessScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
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
    subfeature = "Order a new physical card"
)

class OrderNewPhysicalCardTest : BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun test_order_a_new_physical_card() = run {

        step("Navigate to the Card details screen") {
            flakySafely(20000) {
                TopBar {
                    openCards()
                }
            }
        }

        step("Order a new physical card") {
            CardDetailsScreen {
                flakySafely(60000) {
                    tapOnNewCardProductButton()
                }
            }
            NewCardProductListScreen {
                validateToolbar()
                switchToCardProduct(TestData.CardProduct.STANDARD)
                validateCardProduct()
                tapOnGetCardButton()
            }
            NewCardAddressConfirmationScreen {
                validateToolbar()
                validateDeliveryDetails()
                tapOnOrderNewCardButton()
            }
            IdentityPasscodeScreen {
                flakySafely(15000) {
                    validateTransactionPasscodeScreenIsDisplayed()
                    enterPasscodeForTransaction(userData.passcode)
                }
            }
            NewCardSuccessScreen {
                validatePhysicalCardSuccessScreen()
                tapOnDoneButton()
            }
            CardDetailsScreen {
                flakySafely(15000) {
                    waitForLoading()
                }
                validateCurrentCardPosition(position = 0)
                validateCardStatus(TestData.CardStatus.INACTIVE)
            }
        }
    }
}