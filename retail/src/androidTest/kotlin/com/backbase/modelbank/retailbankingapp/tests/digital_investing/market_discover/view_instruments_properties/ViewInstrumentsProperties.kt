package com.backbase.modelbank.retailbankingapp.tests.digital_investing.market_discover.view_instruments_properties

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingInstrumentViewScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingPortfolioDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestingSearchScreen
import com.backbase.modelbank.retailbankingapp.screen.digitalinvestingtrading.DigitalInvestmentData.instrumentAssetType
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
    subfeature = "View instrument properties"
)
class ViewInstrumentsProperties: BaseTest() {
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
    fun view_instrument_properties() = run {
        step("Open the search screen") {
            DigitalInvestingPortfolioDetailsScreen {
                tapOnInstrumentSearchBar()
            }
        }
        step("Search an instrument and navigate to instrument detail screen") {
            DigitalInvestingSearchScreen {
                typeInstrumentName(instrumentName)
                flakySafely(7000) {
                    tapOnInstrumentWithName(instrumentName)
                }
            }
        }
        step("Validate instrument properties in instrument details screen") {
            DigitalInvestingInstrumentViewScreen {
                checkIfInstrumentPropertiesAreDisplayed(instrumentShareId, instrumentAssetType)
            }
        }
    }
}