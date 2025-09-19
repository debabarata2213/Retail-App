/**
 * Created by Backbase RnD BV on 28/05/2025.
 */
package com.backbase.modelbank.retailbankingapp.tests.financial_insights.budgets

import androidx.test.espresso.Espresso
import com.backbase.android.uitest.screen.common.application
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.CategoryDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.CategoryDetailsScreenBottomSheet
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.CreateBudgetSuccessScreen
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.InsightsScreen
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.SelectBudgetCategoryScreen
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.SetBudgetAmountScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import com.kaspersky.kaspresso.testcases.core.testcontext.TestContext
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.random.Random


@Tag("Financial Insights")
@TestMapping(
    journey = "Financial Insights",
    feature = "Budgets",
    subfeature = "View List of Budget"
)
class ViewListOfBudgets : BaseTest() {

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
                    assertPeriodNameIsDisplayed()
                }
            }
            step("If budgets are not present, create two budgets") {
                InsightsScreen{
                    if (isBudgetWithAmountDisplayed(BUDGET_AMOUNT_1) == false) {
                        createBudget(2,BUDGET_AMOUNT_1)
                    }

                    if (isBudgetWithAmountDisplayed(BUDGET_AMOUNT_2) == false) {
                        createBudget(3,BUDGET_AMOUNT_2)
                    }
                }
            }
        }
    }

    private fun TestContext<Unit>.createBudget(
        categoryPosition: Int,
        amount: String,
    ) {
        step("When the user clicks on \"Create a budget\"") {
            InsightsScreen {
                createBudget()
            }
        }
        step("Then \"Choose a category\" screen is displayed") {
            SelectBudgetCategoryScreen {
                assertHasBudgetCategories()
            }
        }
        step("When the user clicks on a category") {
            SelectBudgetCategoryScreen {
                selectCategory(categoryPosition)
            }
        }
        step("Then \"Set an amount\" screen is displayed") {
            SetBudgetAmountScreen {
                // kaspresso checks this by itself
            }
        }
        step("And an input field for the monthly budget is focused") {
            SetBudgetAmountScreen {
                assertEditableBudgetAmountHasFocus()
            }
        }
        step("When the user writes $amount after the dollar sign") {
            SetBudgetAmountScreen {
                enterBudgetAmount(amount)
            }
        }
        step("And clicks on the \"Create budget\" button") {
            SetBudgetAmountScreen {
                createBudgetWithAmount()
            }
        }
        step("Then the success screen is displayed") {
            CreateBudgetSuccessScreen {
                // kaspresso checks this by itself
            }
        }
        step("When the user clicks on the \"Done\" button") {
            CreateBudgetSuccessScreen {
                tapOnDoneButton()
            }
        }
        step("Then the user is redirected to the \"Insights\" screen") {
            InsightsScreen {
                // kaspresso checks this by itself
            }
        }
        step("And the new budget is visible") {
            InsightsScreen {
                assertHasBudgetWithAmount(amount)
            }
        }
    }

    private fun deleteBudget(amount: String) {

        InsightsScreen {
            openBudgetWithAmount(amount)
        }
        CategoryDetailsScreen {
            tapOnManageButton()
        }
        CategoryDetailsScreenBottomSheet {
            tapOnRemoveBudgetButton()
            tapOnConfirmRemove()
        }
    }

    @After
    fun tearDown() = run {
        try {
            step("Tear down") {
                deleteBudget(BUDGET_AMOUNT_1)
                CategoryDetailsScreen {
                    tapOnBackButton()
                }
                // the list is not shown right away. needs to wait:
                flakySafely(timeoutMs = 5_000L, intervalMs = 1_000L) {
                    deleteBudget(BUDGET_AMOUNT_2)
                }
            }
        }catch (_: Exception) {
           //Ignore exception in tearDown
        }
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun budgets_view_list_of_budgets() = run {
        step("Given the user is in the Insights tab") {
            InsightsScreen {
                // kaspresso checks this by itself
            }
        }
        step("Then the budget of \$101.00 is shown") {
            InsightsScreen {
                assertHasBudgetWithAmount(BUDGET_AMOUNT_1)
            }
        }
        step("And the budget of \$102.00 is shown") {
            InsightsScreen {
                assertHasBudgetWithAmount(BUDGET_AMOUNT_2)
            }
        }
    }

    companion object {
        const val BUDGET_AMOUNT_1 = "101.00"
        const val BUDGET_AMOUNT_2 = "102.00"
    }
}