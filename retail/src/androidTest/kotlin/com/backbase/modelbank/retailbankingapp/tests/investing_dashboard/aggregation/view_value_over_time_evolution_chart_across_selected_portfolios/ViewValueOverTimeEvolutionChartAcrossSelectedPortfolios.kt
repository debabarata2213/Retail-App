package com.backbase.modelbank.retailbankingapp.tests.investing_dashboard.aggregation.view_value_over_time_evolution_chart_across_selected_portfolios

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.wealth.journey.diDashboard.R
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
    subfeature = "View value-over-time evolution chart across selected portfolios"
)
class ViewValueOverTimeEvolutionChartAcrossSelectedPortfolios : BaseTest() {
    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openInvesting(com.backbase.modelbank.retailbankingapp.R.id.wealthInvestingTab)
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
    fun viewValueOverTimeEvolutionChartAcrossSelectedPortfolios() = run {
        step("Verify Value over time information is displayed") {
            InvestingDashboardScreen {
                valueOverTimeCard {
                    flakySafely(8000) {
                        assertIfTotalValueOverTimeIsDisplayed()
                        tapOnPeriodButtonWithText(R.string.wealthDiDashboard_dashboard_investmentsCard_period_6m)
                        assertIfPeriodButtonWithTextIsChecked(R.string.wealthDiDashboard_dashboard_investmentsCard_period_6m)
                    }
                    flakySafely(8000)  {
                        tapOnPeriodButtonWithText(R.string.wealthDiDashboard_dashboard_investmentsCard_period_12m)
                        assertIfPeriodButtonWithTextIsChecked(R.string.wealthDiDashboard_dashboard_investmentsCard_period_12m)
                    }
                }
            }
        }
    }
}