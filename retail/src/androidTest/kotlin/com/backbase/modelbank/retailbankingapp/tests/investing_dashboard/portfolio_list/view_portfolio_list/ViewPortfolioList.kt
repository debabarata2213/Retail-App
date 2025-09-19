package com.backbase.modelbank.retailbankingapp.tests.investing_dashboard.portfolio_list.view_portfolio_list

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingPortfolioDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.portfolioName
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard.InvestingDashboardScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Investing Dashboard")
@TestMapping(
    journey = "Investing Dashboard",
    feature = "Portfolio List",
    subfeature = "View portfolio list"
)
class ViewPortfolioList : BaseTest() {
    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openInvesting(R.id.wealthInvestingTab)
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
    fun viewPortfolioList() = run {
        flakySafely(10000) {
            step("Verify portfolio information in portfolio list") {
                InvestingDashboardScreen {
                    portfolioListCard {
                        assertIfPortfolioWithNameInformation(portfolioName)
                        tapOnPortfolioByName(portfolioName)
                    }
                }
            }
            step("Verify navigation to portfolio details") {
                DigitalInvestingPortfolioDetailsScreen {
                    checkPortfolioName(portfolioName)
                }
            }
        }
    }
}