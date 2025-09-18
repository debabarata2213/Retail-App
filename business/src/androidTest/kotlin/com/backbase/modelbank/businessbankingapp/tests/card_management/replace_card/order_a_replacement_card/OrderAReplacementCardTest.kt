package com.backbase.modelbank.businessbankingapp.tests.card_management.replace_card.order_a_replacement_card

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.TestData.CardStatus.CANCELLED
import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen.switchToPhysicalCard
import com.backbase.android.uitest.screen.cards.replace_card.ReplaceCardAddressConfirmationScreen
import com.backbase.android.uitest.screen.cards.replace_card.ReplaceCardScreen
import com.backbase.android.uitest.screen.cards.replace_card.ReplaceCardSuccessScreen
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
    feature = "Replace card",
    subfeature = "Order a replacement card"
)

class OrderAReplacementCardTest : BaseTest() {

    @Before
    fun setup() {
        authorize(TestData.User.DUAL_APPROVAL_USER_2_USA)
    }

    @Test
    fun test_order_a_replacement_card() = run {

        var cardNumber = ""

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

        step("Switch to the active card") {
            flakySafely(45000) {
                switchToPhysicalCard()
            }
            CardManagementHelper {
                addNewCardIfNeeded(IdentityAuthenticationCredentials.PASSCODE)
                activateCardIfNeeded(IdentityAuthenticationCredentials.PASSCODE)
            }
        }

        step("Replace card") {
            CardDetailsScreen {
                cardNumber = getCurrentCardLast4Digits()
                tapReplaceCard()
            }
            ReplaceCardScreen {
                validateReplaceCardScreen()
                tapOnDamagedCardReason()
            }
            ReplaceCardAddressConfirmationScreen {
                validateReplaceCardAlert()
                validateDeliveryDetails()
                tapOnReplaceCard()
            }
            flakySafely {
                ReplaceCardSuccessScreen {
                    validateReplaceCardSuccessScreen()
                    tapOnDoneButton()
                }
            }
        }

        step("Validate that replaced card has cancelled status") {
            CardDetailsScreen {
                checkIfCardExist(cardNumber)
                validateCardStatus(CANCELLED)
            }
        }
    }
}