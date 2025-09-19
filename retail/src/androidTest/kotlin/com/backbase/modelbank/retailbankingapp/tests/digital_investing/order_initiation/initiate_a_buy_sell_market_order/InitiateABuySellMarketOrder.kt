package com.backbase.modelbank.retailbankingapp.tests.digital_investing.order_initiation.initiate_a_buy_sell_market_order

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingBuyMarketOrderScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingInstrumentViewScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingMarketOrderSuccessScreen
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
    feature = "Order initiation",
    subfeature = "Initiate a buy market order"
)
class InitiateABuySellMarketOrder: BaseTest() {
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
    fun initiate_a_buy_sell_market_order() = run {
        step("Open the search screen") {
            DigitalInvestingPortfolioDetailsScreen {
                tapOnInstrumentSearchBar()
            }
        }
        step("Search an instrument and navigate to detail screen") {
            DigitalInvestingSearchScreen {
                typeInstrumentName(holdings.first())
                tapOnInstrumentWithName(holdings.first())
            }
        }
        step("Initiate a market buy order") {
            DigitalInvestingInstrumentViewScreen {
                clickOnTradeButton()
                assertIfSelectOptionListIsDisplayed()
                clickOnBuyInstrumentButton()
            }
            DigitalInvestingBuyMarketOrderScreen {
                assertIfBuyMarketOrderScreenIsDisplayed()
                enterSharesAmount("1")
                clickOnReviewOrderButton()
            }
        }
        step("Verify order metrics") {
            DigitalInvestingReviewMarketOrderScreen {
                assertOrderInformationIsDisplayed()
            }
        }
        step("Verify market order can be edited") {
            DigitalInvestingReviewMarketOrderScreen {
                clickOnEditOrderButton()
            }
            DigitalInvestingBuyMarketOrderScreen {
                assertIfBuyMarketOrderScreenIsDisplayed()
                enterSharesAmount("2")
                clickOnReviewOrderButton()
            }
        }
        step("Verify market order is completed") {
            DigitalInvestingReviewMarketOrderScreen {
                clickOnPlaceOrderButton()
            }
            DigitalInvestingMarketOrderSuccessScreen {
                assertIfSuccessScreenIsDisplayed()
                clickOnDoneButton()
            }
            DigitalInvestingInstrumentViewScreen {
                checkIfInstrumentViewScreenDisplayed()
            }
        }
    }
}