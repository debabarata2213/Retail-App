package com.backbase.modelbank.retailbankingapp.tests.investing_dashboard.aggregation.view_asset_allocation_across_selected_portfolios

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import com.backbase.modelbank.retailbankingapp.screen.investing_dashboard.dashboard.InvestingDashboardScreen
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Investing Dashboard")
@TestMapping(
    journey = "Investing Dashboard",
    feature = "Aggregation",
    subfeature = "View aggregated balance and performance across selected portfolios"
)
class ViewAssetAllocationAcrossSelectedPortfolios: BaseTest() {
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
    fun viewAssetAllocationAcrossSelectedPortfolios() = run {
        step("Verify total allocation by type information is displayed") {
            InvestingDashboardScreen {
                allocationsCard {
                    assertIfAllocationsChartIsDisplayed()
                    flakySafely(9000) {
                        assertIfAllocationLabelsAreDisplayed()
                    }
                }
            }
        }
    }

}