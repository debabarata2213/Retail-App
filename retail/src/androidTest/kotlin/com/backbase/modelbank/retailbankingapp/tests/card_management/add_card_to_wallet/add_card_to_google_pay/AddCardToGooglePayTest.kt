package com.backbase.modelbank.retailbankingapp.tests.card_management.add_card_to_wallet.add_card_to_google_pay

import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.modelbank.retailbankingapp.BuildConfig
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.cards.AddedToWalletSuccessScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Assume.assumeTrue
import org.junit.Test

@Tag("Card Management")
@TestMapping(
    journey = "Card Management",
    feature = "Add card to wallet (Add-On)",
    subfeature = "Add card to Google Pay"
)

class AddCardToGooglePayTest : BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun test_add_card_to_google_pay() = run {

        assumeTrue(
            "The Entrust features aren't available for this App and/or Environment",
            BuildConfig.FLAVOR == "1rtStg"
        )

        step("Navigate to the Card details screen") {
            flakySafely(20000) {
                TopBar {
                    openCards()
                }
            }
        }

        step("Switch to the active card and unlock card if needed") {
            CardDetailsScreen {
                flakySafely(60000) {
                    switchToActiveCard()
                }
            }
            CardManagementHelper {
                addNewCardIfNeeded(userData.passcode)
                activateCardIfNeeded(userData.passcode)
            }
            CardDetailsScreen {
                setLockUnlockCardSwitchTo(false)
            }
        }

        step("Add card to Google Wallet") {
            CardDetailsScreen {
                validateThatAddToWalletButtonIsVisible()
                tapOnAddToWalletButton()
                tapOnAddToWalletConfirmationButton()
            }
        }

        step("Validate that the card is added to Google Wallet") {
            AddedToWalletSuccessScreen {
                validateAddedToWalletSuccessScreen()
                tapOnDoneButton()
            }
            CardDetailsScreen {
                waitForLoading()
                validateThatAddToWalletButtonIsNotVisible()
                validateAddedToWalletTextIsVisible()
            }
        }
    }
}