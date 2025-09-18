package com.backbase.modelbank.retailbankingapp.tests.digital_investing.market_discover.view_instrument_price_dynamics_over_time

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.wealth.journey.digitalinvesting.R.string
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
    subfeature = "View instrument's price dynamic over time"
)
class ViewInstrumentPriceDynamicsOverTime: BaseTest() {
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
    fun view_instrument_price_dynamic_over_time() = run {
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
        step("Validate price history chart is visible and interactable") {
            DigitalInvestingInstrumentViewScreen {
                checkIfPriceChangeChartIsDisplayed()
                flakySafely(9000) {
                    tapOnSixMonthsPeriodButton()
                    assertIfSixMonthsPeriodButtonIsChecked()
                }
                flakySafely(9000) {
                    tapOn12MonthsPeriodButton()
                    assertIf12MonthsPeriodButtonIsChecked()
                }
            }
        }
    }
}