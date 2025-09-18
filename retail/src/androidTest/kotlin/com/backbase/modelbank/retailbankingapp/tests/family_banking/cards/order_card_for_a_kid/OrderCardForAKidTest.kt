package com.backbase.modelbank.retailbankingapp.tests.family_banking.cards.order_card_for_a_kid

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardAddressConfirmationScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardProductListScreen
import com.backbase.android.uitest.screen.cards.new_card_product.NewCardSuccessScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.households.ParticipantListScreen
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Family Banking")
@TestMapping(
    journey = "Family Banking",
    feature = "Cards",
    subfeature = "Order Card for a kid"
)

class OrderCardForAKidTest : BaseTest() {

    @Before
    override fun launchApp() {
        userName = userData.usernameFamily
        super.launchApp()

        application(appInitializationRule) {
            MainBottomMenuScreen {
                openTab(R.id.retailAccountsTab)
            }
            TopBar {
                openFamily()
            }
            ParticipantListScreen {
                tapOnParticipantWithName(userData.familyChildName)
            }
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun test_order_card_for_a_kid() = run {

        step("Validate Cards tile on the Participant Dashboard screen") {
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                }
            }
        }
        step("Navigate to the Cards management via Cards tile") {
            DashboardScreen {
                navigateToTheCardsJourneyViaTile()
            }
            CardDetailsScreen {
                flakySafely(20000) {
                    waitForLoading()
                }
                hasTitle()
            }
        }
        step("Order new junior card") {
            CardDetailsScreen {
                tapOnNewCardProductButton()
            }
            NewCardProductListScreen {
                validateAmountOfCardsProducts(1)
                switchToCardProduct("Backbase Under 18s")
                tapOnGetCardButton()
            }
            NewCardAddressConfirmationScreen {
                tapOnOrderNewCardButton()
            }
            IdentityPasscodeScreen {
                validateTransactionPasscodeScreenIsDisplayed()
                enterPasscodeForTransaction(userData.passcode)
            }
            NewCardSuccessScreen {
                validatePhysicalCardSuccessScreen()
                tapOnDoneButton()
            }
        }
        step("Validate new card position and status on the Card details screen") {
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