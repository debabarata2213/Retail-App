/**
 * Created by Backbase RnD BV on 15/05/2025.
 */
package com.backbase.modelbank.retailbankingapp.tests.financial_insights.budgets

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
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test


@Tag("Financial Insights")
@TestMapping(
    journey = "Financial Insights",
    feature = "Budgets",
    subfeature = "Create A Budget"
)
class CreateABudget : BaseTest() {

    @Before
    fun setUp() = run {
        application(appInitializationRule) {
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
            step("If Budget is already created then delete") {
                InsightsScreen {
                    if(isBudgetWithAmountDisplayed(BUDGET_AMOUNT)) {
                        openBudgetWithAmount(BUDGET_AMOUNT)

                        CategoryDetailsScreen {
                            tapOnManageButton()
                        }
                        CategoryDetailsScreenBottomSheet {
                            tapOnRemoveBudgetButton()
                            tapOnConfirmRemove()
                        }
                        CategoryDetailsScreen{
                            tapOnBackButton()
                        }
                    }
                }
            }
        }
    }

    @After
    fun tearDown() {
        try {
            InsightsScreen {
                openBudgetWithAmount(BUDGET_AMOUNT)
            }
            CategoryDetailsScreen {
                tapOnManageButton()
            }
            CategoryDetailsScreenBottomSheet {
                tapOnRemoveBudgetButton()
                tapOnConfirmRemove()
            }
        }catch (_: Exception){
            //Ignore exception in tearDown
        }
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun budgets_create_a_budget() = run {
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
                selectCategory()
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
        step("When the user writes 100.00 after the dollar sign") {
            SetBudgetAmountScreen {
                enterBudgetAmount(BUDGET_AMOUNT)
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
                assertHasBudgetWithAmount(BUDGET_AMOUNT)
            }
        }
    }

    companion object {
        const val BUDGET_AMOUNT = "100.00"
    }
}