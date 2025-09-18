package com.backbase.modelbank.retailbankingapp.tests.digital_investing.portfolio_overview.view_portfolio_valuation_evolution_over_time_in_various_periods

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.android.wealth.journey.digitalinvesting.R.string
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingPortfolioDetailsScreen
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
    feature = "Portfolio Overview",
    subfeature = "View portfolio valuation evolution over time in various periods"
)
class ViewPortfolioValuationEvolutionOverTimeInVariousPeriods: BaseTest() {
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
    fun view_portfolio_valuation_evolution_over_time_in_various_periods() = run {
        step("Validate price history chart is visible and interactable") {
            DigitalInvestingPortfolioDetailsScreen {
                hasValueOverTime()
                flakySafely(8000) {
                    assertIfPeriodButtonWithTextCanBeTapped(string.wealthManagement_periods_6m)
                }
                flakySafely(8000) {
                    assertIfPeriodButtonWithTextCanBeTapped(string.wealthManagement_periods_12m)
                }
            }
        }
    }
}