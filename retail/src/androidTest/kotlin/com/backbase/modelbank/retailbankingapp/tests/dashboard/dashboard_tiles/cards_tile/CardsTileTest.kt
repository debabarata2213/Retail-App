package com.backbase.modelbank.retailbankingapp.tests.dashboard.dashboard_tiles.cards_tile

import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Test

@Tag("Card Management")
@TestMapping(
    journey = "Dashboard",
    feature = "Dashboard tiles",
    subfeature = "Cards tile"
)

class CardsTileTest : BaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun test_cards_tile() = run {
        var cardNumber = ""

        step("Validate Cards tile on the Dashboard screen") {
            TopBar {
                flakySafely(20000) {
                    openDashboard()
                }
            }
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                }
                cardNumber = getCardLast4DigitsFromCardsTile()
            }
        }
        step("Navigate to the Cards management via the Cards tile and validate the displayed card") {
            DashboardScreen {
                navigateToTheCardsJourneyViaTile()
            }
            CardDetailsScreen {
                flakySafely(20000) {
                    waitForLoading()
                    hasTitle()
                }
            }
            CardDetailsScreen {
                validateCurrentCardNumber(cardNumber)
            }
        }
        step("Navigate back to the Dashboard screen and validate Cards tile") {
            CardDetailsScreen {
                tapBackButton()
            }
            DashboardScreen {
                flakySafely(20000) {
                    validateCardsTile()
                }
            }
        }
    }
}