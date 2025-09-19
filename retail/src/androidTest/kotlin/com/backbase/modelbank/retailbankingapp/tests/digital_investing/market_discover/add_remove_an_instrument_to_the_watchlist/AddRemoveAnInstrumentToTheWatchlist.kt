package com.backbase.modelbank.retailbankingapp.tests.digital_investing.market_discover.add_remove_an_instrument_to_the_watchlist

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingInstrumentViewScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingPortfolioDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingSearchScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.instrumentName
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.instrumentShareId
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.portfolioName
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard.InvestingDashboardScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.Allure.step
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Digital Investing")
@TestMapping(
    journey = "Digital Investing",
    feature = "Market Discover",
    subfeature = "Add/Remove an instrument to the watchlist"
)
class AddRemoveAnInstrumentToTheWatchlist: BaseTest() {
    val NO_FAVORITE_STATE = "noFavorite"
    val FAVORITE_STATE = "favorite"

    @Before
    fun setUp() {
        step("Navigate to Investing tab") {
            MainBottomMenuScreen {
                openInvesting(R.id.wealthInvestingTab)
            }
        }
        step("Navigate to Portfolio details") {
            InvestingDashboardScreen {
                portfolioListCard {
                    assertIfPortfolioListIsDisplayed()
                    tapOnPortfolioByName(portfolioName)
                }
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
    fun add_remove_an_instrument_to_the_watchlist() = run {
        step("Open the search screen") {
            DigitalInvestingPortfolioDetailsScreen {
                tapOnInstrumentSearchBar()
            }
        }
        step("Search an instrument and navigate to instrument detail screen") {
            DigitalInvestingSearchScreen {
                checkIfSearchScreenIsDisplayed()
                typeInstrumentName(instrumentName)
                flakySafely(8000) {
                    checkIfInstrumentDataIsDisplayed(instrumentName, instrumentShareId)
                    tapOnInstrumentWithName(instrumentName)
                }
            }
        }

        var instrumentIsFavorite = false
        step("Check if instrument is already selected as favorite") {
            DigitalInvestingInstrumentViewScreen {
                instrumentIsFavorite = isFavoriteIconWithTagDisplayed(FAVORITE_STATE)
            }
        }
        if(instrumentIsFavorite) {
            step("Remove instrument from watchlist") {
                DigitalInvestingInstrumentViewScreen {
                    tapOnFavoriteStarIcon()
                    assertIfFavoriteIconWithTagIsDisplayed(NO_FAVORITE_STATE)
                }
            }
            step("Add instrument from watchlist") {
                DigitalInvestingInstrumentViewScreen {
                    tapOnFavoriteStarIcon()
                    assertIfFavoriteIconWithTagIsDisplayed(FAVORITE_STATE)
                }
            }
        } else {
            step("Add instrument from watchlist") {
                DigitalInvestingInstrumentViewScreen {
                    tapOnFavoriteStarIcon()
                    assertIfFavoriteIconWithTagIsDisplayed(FAVORITE_STATE)
                }
            }
            step("Remove instrument from watchlist") {
                DigitalInvestingInstrumentViewScreen {
                    tapOnFavoriteStarIcon()
                    assertIfFavoriteIconWithTagIsDisplayed(NO_FAVORITE_STATE)
                }
            }
        }
    }
}