package com.backbase.android.uitest.screen.cards

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.activate_card.ActivateCardCvvScreen
import com.backbase.android.uitest.screen.cards.activate_card.ActivateCardSuccessScreen
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardAddressConfirmationScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardProductListScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardSuccessScreen
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import io.github.kakaocup.kakao.screen.Screen

object CardManagementHelper : Screen<CardManagementHelper>() {

    fun activateCardIfNeeded(passcode: String) {
        CardDetailsScreen {
            waitForLoading()
        }
        if (CardDetailsScreen.isActivateCardButtonIsDisplayed()) {
            CardDetailsScreen {
                tapActivateCard()
            }
            ActivateCardCvvScreen {
                enterCvv(TestData.CardInfo.CVV)
                tapActivateButton()
            }
            IdentityPasscodeScreen {
                validateTransactionPasscodeScreenIsDisplayed()
                enterPasscodeForTransaction(passcode)
            }
            ActivateCardSuccessScreen {
                tapOnDoneButton()
            }
        }
        CardDetailsScreen {
            waitForLoading()
        }
    }

    fun addNewCardIfNeeded(passcode: String) {
        val lockedStatus = CardDetailsScreen.getCurrentCardLockedStatus()
        val cardsCount = CardDetailsScreen.getCardsCount()
        if (lockedStatus == TestData.CardStatus.CANCELLED || lockedStatus == TestData.CardStatus.BLOCKED || cardsCount <= 1) {
            CardDetailsScreen {
                waitForLoading()
                tapOnNewCardProductButton()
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
                validateTransactionPasscodeScreenIsDisplayed()
                enterPasscodeForTransaction(passcode)
            }
            NewCardSuccessScreen {
                validatePhysicalCardSuccessScreen()
                tapOnDoneButton()
            }
            CardDetailsScreen {
                waitForLoading()
            }
        }
    }
}