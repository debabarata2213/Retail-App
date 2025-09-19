package com.backbase.modelbank.retailbankingapp.tests.digital_investing.portfolio_overview.cancel_a_pending_order

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingBuyMarketOrderScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingInstrumentViewScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingMarketOrderSuccessScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingOrderDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingPortfolioDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingReviewMarketOrderScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingSearchScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.holdings
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.portfolioName
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard.InvestingDashboardScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.Allure.step
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Ignore
import org.junit.Test

@Tag("Digital Investing")
@TestMapping(
    journey = "Digital Investing",
    feature = "Portfolio Overview",
    subfeature = "Cancel a pending order"
)
class CancelAPendingOrder: BaseTest() {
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
    @Ignore("Unable to complete buy market order due to reconciliation errors - MAINT-37167")
    fun cancel_a_pending_order() = run {
        step("Open the search screen") {
            DigitalInvestingPortfolioDetailsScreen {
                tapOnInstrumentSearchBar()
            }
        }
        step("Search an instrument and navigate to detail screen") {
            DigitalInvestingSearchScreen {
                typeInstrumentName(holdings.last())
                tapOnInstrumentWithName(holdings.last())
            }
        }
        step("Initiate a market buy order") {
            DigitalInvestingInstrumentViewScreen {
                clickOnTradeButton()
                clickOnBuyInstrumentButton()
            }
            DigitalInvestingBuyMarketOrderScreen {
                enterSharesAmount("1")
                clickOnReviewOrderButton()
            }
            DigitalInvestingReviewMarketOrderScreen {
                clickOnPlaceOrderButton()
            }
        }
        step("Cancel market order") {
            DigitalInvestingMarketOrderSuccessScreen {
                clickOnCheckOrderStatusButton()
            }
            DigitalInvestingOrderDetailsScreen {
                checkIfOrderDetailsScreenIsDisplayed()
                assertIfOrderStatusIsPending()
                clickOnCancelOrderButton()
                clickOnYesCancelButton()
                assertIfOrderStatusIsCancelled()
                assertIfCancellationReasonsIsDisplayed()
            }
        }
    }
}