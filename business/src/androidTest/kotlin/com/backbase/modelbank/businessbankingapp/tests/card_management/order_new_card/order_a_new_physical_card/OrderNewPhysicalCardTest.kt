package com.backbase.modelbank.businessbankingapp.tests.card_management.order_new_card.order_a_new_physical_card

import com.backbase.android.uitest.screen.TestData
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
    feature = "Order new card",
    subfeature = "Order a new physical card"
)

class OrderNewPhysicalCardTest : BaseTest() {

    @Before
    fun setup() {
        authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
    }

    @Test
    fun test_order_a_new_physical_card() = run {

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

        step("Order a new physical card") {
            CardDetailsScreen {
                flakySafely(45000) {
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
                    enterPasscodeForTransaction(IdentityAuthenticationCredentials.PASSCODE)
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