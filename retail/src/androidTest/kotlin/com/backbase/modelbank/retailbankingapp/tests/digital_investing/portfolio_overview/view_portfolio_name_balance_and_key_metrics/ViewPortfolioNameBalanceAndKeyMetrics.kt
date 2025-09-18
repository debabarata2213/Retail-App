package com.backbase.modelbank.retailbankingapp.tests.digital_investing.portfolio_overview.view_portfolio_name_balance_and_key_metrics

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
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
    subfeature = "View Portfolio header with name, balance and key metrics"
)
class ViewPortfolioNameBalanceAndKeyMetrics: BaseTest() {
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
    fun view_portfolio_name_balance_and_key_metrics() = run {
        step("Validate portfolio details") {
            DigitalInvestingPortfolioDetailsScreen {
                checkPortfolioName(portfolioName)
                //TODO: Refactor to use unique id instead of matcher when be available
                checkIfPortfolioLastUpdatedIsDisplayed()
                //TODO: Refactor to use unique id instead of matcher when be available
                checkIfPortfolioBalanceIsDisplayed()
            }
        }
        step("Validate portfolio summary card") {
            DigitalInvestingPortfolioDetailsScreen {
                checkIfPortfolioSummaryDataIsDisplayed()
            }
        }
    }
}