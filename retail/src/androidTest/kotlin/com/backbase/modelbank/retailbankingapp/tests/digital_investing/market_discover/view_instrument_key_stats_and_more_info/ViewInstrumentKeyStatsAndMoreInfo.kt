package com.backbase.modelbank.retailbankingapp.tests.digital_investing.market_discover.view_instrument_key_stats_and_more_info

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingInstrumentViewScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingPortfolioDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingSearchScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.instrumentCategory
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.instrumentCurrency
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.instrumentDescription
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.instrumentISIN
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.instrumentMarket
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.instrumentName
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
    subfeature = "View instrument key stats and more info"
)
class ViewInstrumentKeyStatsAndMoreInfo: BaseTest() {
    @Before
    fun setUp() {
        application(appInitializationRule) {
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
    fun view_instrument_key_stats_and_more_info() = run {
        step("Open the search screen") {
            DigitalInvestingPortfolioDetailsScreen {
                tapOnInstrumentSearchBar()
            }
        }
        step("Search an instrument and navigate to instrument detail screen") {
            DigitalInvestingSearchScreen {
                flakySafely(8000) {
                    typeInstrumentName(instrumentName)
                    tapOnInstrumentWithName(instrumentName)
                }
            }
        }
        step("Validate instrument statistics") {
            DigitalInvestingInstrumentViewScreen {
                flakySafely(8000) {
                    checkIfInstrumentStatisticsAreDisplayed()
                    checkIfInstrumentAboutInformationIsDisplayed(instrumentISIN, instrumentMarket,
                        instrumentCurrency, instrumentCategory, instrumentDescription)
                }
            }
        }
    }
}