package com.backbase.modelbank.retailbankingapp.tests.digital_investing.portfolio_overview.view_the_list_of_portfolio_holdings_and_their_metrics

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingHoldingListScreen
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
    subfeature = "View the list of portfolio holdings and their metrics"
)
class ViewTheListOfPortfolioHoldingsAndTheirMetrics: BaseTest() {
    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openInvesting(R.id.wealthInvestingTab)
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
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun view_the_list_of_portfolio_holdings_and_their_metrics() = run {
        step("Verify Holdings details in Portfolio overview") {
            DigitalInvestingPortfolioDetailsScreen {
                hasHoldings()
                checkHoldingDetails()
                clickOnHoldingsViewAllLink()
            }
        }
        step("Verify Holdings details in Holdings screen") {
            DigitalInvestingHoldingListScreen {
                checkIfHoldingsListScreenDisplayed()
                checkHoldingDetails()
            }
        }
    }
}