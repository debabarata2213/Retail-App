/**
 * Created by Backbase RnD BV on 30/05/2025.
 */
package com.backbase.modelbank.retailbankingapp.tests.financial_insights.spending_analysis

import com.backbase.android.uitest.screen.common.application
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.InsightsScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test


@Tag("Financial Insights")
@TestMapping(
    journey = "Financial Insights",
    feature = "Spending Analysis",
    subfeature = "View Total Spending"
)
class ViewTotalSpending : BaseTest() {

    @Before
    fun setUp() = run {
        application(appInitializationRule) {
            // we're already in dashboard
            step("When the user taps on the \"Insights\" from top navigation bar") {
                TopBar {
                    flakySafely(
                        timeoutMs = 10_000,
                        intervalMs = 500,
                    ) {
                        openInsightsFromTopBar()
                    }
                }
            }
            step("Then Insights screen is displayed") {
                InsightsScreen {
                    // kaspresso checks this by itself
                }
            }
        }
    }

    @Test
    fun spending_analysis_view_total_spending() = run {
        step("Given the \"Insights\" screen is displayed") {
            InsightsScreen {
                // kaspresso checks this by itself
            }
        }
        step("And the \"Total\" spending is displayed") {
            // flakySafely to make up for the unpredictable shimmer duration
            InsightsScreen {
                flakySafely(
                    timeoutMs = LOADING_TIMEOUT,
                    intervalMs = INTERVAL_DURATION,
                ) {
                    assertPeriodTotalSpendingShown()
                }
            }
        }
        step("When the user taps on previous month") {
            InsightsScreen {
                tapOnPreviousPeriodAction()
            }
        }
        step("Then the \"Total\" spending for the previous month is displayed") {
            // flakySafely to make up for the unpredictable shimmer duration
            InsightsScreen {
                flakySafely(
                    timeoutMs = LOADING_TIMEOUT,
                    intervalMs = INTERVAL_DURATION,
                ) {
                    assertPeriodTotalSpendingShown()
                }
            }
        }
        step("When the user taps on Next month") {
            InsightsScreen {
                tapOnNextPeriodAction()
            }
        }
        step("Then the \"Total\" spending for the next month is displayed") {
            // flakySafely to make up for the unpredictable shimmer duration
            InsightsScreen {
                flakySafely(
                    timeoutMs = LOADING_TIMEOUT,
                    intervalMs = INTERVAL_DURATION,
                ) {
                    assertPeriodTotalSpendingShown()
                }
            }
        }
    }

    companion object {
        const val LOADING_TIMEOUT = 5_000L
        const val INTERVAL_DURATION = 500L
    }
}