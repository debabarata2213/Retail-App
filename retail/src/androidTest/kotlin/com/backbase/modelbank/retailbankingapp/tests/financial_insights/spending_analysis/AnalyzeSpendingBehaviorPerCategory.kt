/**
 * Created by Backbase RnD BV on 29/05/2025.
 */
package com.backbase.modelbank.retailbankingapp.tests.financial_insights.spending_analysis

import com.backbase.android.uitest.screen.common.application
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.CategoryDetailsScreen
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
    subfeature = "Analyze spending behavior per category"
)
class AnalyzeSpendingBehaviorPerCategory : BaseTest() {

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
    fun spending_analysis_analyze_spending_behavior_per_category() = run {
        step("Given the user is in the Insights tab") {
            InsightsScreen {
                // kaspresso checks this by itself
            }
        }
        step("Then the \"Spending by category\" is displayed") {
            InsightsScreen {
                assertSpendingByCategoryLabelShown()
            }
        }
        step("When the user taps on first category in the list") {
            InsightsScreen {
                tapOnFirstSpendingCategoryItem()
            }
        }
        step("Then the \"Category Details\" screen is displayed") {
            CategoryDetailsScreen {
                // kaspresso checks this by itself
            }
        }
        step("And the total spend in \"Category Details\" screen is displayed") {
            CategoryDetailsScreen {
                assertPeriodViewShown()
            }
        }
    }
}