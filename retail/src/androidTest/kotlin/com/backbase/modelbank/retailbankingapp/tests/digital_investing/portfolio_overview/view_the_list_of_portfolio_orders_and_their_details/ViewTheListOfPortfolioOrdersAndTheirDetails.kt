package com.backbase.modelbank.retailbankingapp.tests.digital_investing.portfolio_overview.view_the_list_of_portfolio_orders_and_their_details

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingOrderDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingOrderListScreen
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
    subfeature = "View the list of portfolio orders and their details"
)
class ViewTheListOfPortfolioOrdersAndTheirDetails: BaseTest() {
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
    fun view_the_list_of_portfolio_orders_and_their_details() = run {
        step("Verify Order information in Portfolio overview") {
            DigitalInvestingPortfolioDetailsScreen {
                hasOrders()
                assertIfOrderDetailsAreDisplayed()
                ordersFirstItemTap()
            }
        }
        step("Verify Order information in Order details screen") {
            DigitalInvestingOrderDetailsScreen {
                checkIfOrderDetailsScreenIsDisplayed()
                assertIfOrderHeaderIsDisplayed()
                assertIfOrderDetailsAreDisplayed()
                pressBack()
            }
        }
        step("Verify Order information in Orders List screen") {
            DigitalInvestingPortfolioDetailsScreen {
                clickOnOrdersViewAllLink()
            }
            flakySafely(8000) {
                DigitalInvestingOrderListScreen {
                    checkIfOrderListScreenIsDisplayed()
                    assertIfOrderDetailsAreDisplayed()
                    clickOnFirstOrder()
                }
                DigitalInvestingOrderDetailsScreen {
                    checkIfOrderDetailsScreenIsDisplayed()
                }
            }
        }
    }
}