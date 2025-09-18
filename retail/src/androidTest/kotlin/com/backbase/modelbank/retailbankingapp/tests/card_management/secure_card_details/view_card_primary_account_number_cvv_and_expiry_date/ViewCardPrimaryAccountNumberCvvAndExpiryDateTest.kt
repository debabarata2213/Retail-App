package com.backbase.modelbank.retailbankingapp.tests.card_management.secure_card_details.view_card_primary_account_number_cvv_and_expiry_date

import com.backbase.android.uitest.screen.cards.CardManagementHelper
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.modelbank.retailbankingapp.BuildConfig
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.cards.ViewCardNumberAndCvvScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Assume.assumeTrue
import org.junit.Test

@Tag("Card Management")
@TestMapping(
    journey = "Card Management",
    feature = "Secure card details",
    subfeature = "View card primary account number (PAN), CVV and expiry date"
)

class ViewCardPrimaryAccountNumberCvvAndExpiryDateTest : BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun test_view_card_primary_account_number_cvv_and_expiry_date() = run {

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

        step("View Card number and CVV") {
            CardDetailsScreen {
                tapCardDetailsQuickAction()
                tapViewCardNumberAndCvv()
            }
            IdentityPasscodeScreen {
                flakySafely(15000) {
                    validateTransactionPasscodeScreenIsDisplayed()
                    enterPasscodeForTransaction(userData.passcode)
                }
            }
        }

        step("Validate View Card number and CVV screen and close it") {
            ViewCardNumberAndCvvScreen {
                checkViewCardNumberAndCvvScreen()
                tapCopyPanBtn()
                tapCloseBtn()
            }
            CardDetailsScreen {
                waitForLoading()
                checkCardDetailsQuickActionIsDisplayed()
            }
        }
    }
}