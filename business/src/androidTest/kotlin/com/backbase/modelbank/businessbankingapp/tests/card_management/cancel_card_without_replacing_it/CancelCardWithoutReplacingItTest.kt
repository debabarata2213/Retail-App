package com.backbase.modelbank.businessbankingapp.tests.card_management.cancel_card.cancel_card_without_replacing_it

import com.backbase.android.retail.journey.test.waitForUiThread
import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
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
    feature = "Cancel card",
    subfeature = "Cancel card without replacing it"
)

class CancelCardWithoutReplacingItTest : BaseTest() {

    @Before
    fun setup() {
        authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
    }

    @Test
    fun test_cancel_card_without_replacing_it() = run {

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

        step("Order a new card before cancelling") {
            CardDetailsScreen {
                flakySafely(45000) {
                    waitForLoading()
                }
                tapOnNewCardProductButton()
            }
            NewCardProductListScreen {
                validateToolbar()
                switchToCardProduct(TestData.CardProduct.SINGLE_USE)
                tapOnGetCardButton()
            }
            IdentityPasscodeScreen {
                flakySafely(15000) {
                    validateTransactionPasscodeScreenIsDisplayed()
                    enterPasscodeForTransaction(IdentityAuthenticationCredentials.PASSCODE)
                }
            }
            NewCardSuccessScreen {
                validateVirtualCardSuccessScreen()
                tapOnDoneButton()
            }
            CardDetailsScreen {
                flakySafely(15000) {
                    waitForLoading()
                }
                validateCardStatus(TestData.CardStatus.ACTIVE)
            }
        }

        step("Cancel the card without replacing it") {
            CardDetailsScreen {
                val cardNumber = getCurrentCardLast4Digits()
                val cardType = getCurrentCardType()
                val cardBrand = TestData.CardInfo.MASTERCARD
                tapCancelCard()
                waitForUiThread()
                validateCancelCardDialog(cardBrand, cardType, cardNumber)
                tapCancelCardInCancelCardDialog()
                flakySafely(15000) {
                    waitForLoading()
                    validateCurrentCardPosition(position = 0)
                    validateCardExists(cardNumber, isExist = false)
                }
            }
        }
    }
}