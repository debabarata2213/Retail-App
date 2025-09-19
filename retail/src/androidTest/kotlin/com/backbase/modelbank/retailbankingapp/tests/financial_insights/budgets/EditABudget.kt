/**
 * Created by Backbase RnD BV on 20/05/2025.
 */
package com.backbase.modelbank.retailbankingapp.tests.financial_insights.budgets

import com.backbase.android.uitest.screen.common.application
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.CategoryDetailsScreen
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.CategoryDetailsScreenBottomSheet
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.CreateBudgetSuccessScreen
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.EditBudgetAmountScreen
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
    subfeature = "Edit A Budget"
)
class EditABudget : BaseTest() {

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
    }

    @After
    fun tearDown() {
        try {
            CategoryDetailsScreen {
                tapOnManageButton()
            }
            CategoryDetailsScreenBottomSheet {
                tapOnRemoveBudgetButton()
                tapOnConfirmRemove()
            }
        }catch (_: Exception) {
            // Ignore exception in tearDown
        }
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun budgets_edit_a_budget() = run {
        step("Given the user is in the Insights tab") {
            InsightsScreen {
                assertPeriodNameIsDisplayed()
            }
        }
        step("When the user clicks on the budget with \"\$100.00\"") {
            InsightsScreen {
                openBudgetWithAmount(BUDGET_AMOUNT)
            }
        }
        step("Then the budget details screen is displayed with \"Total spend\" and \"Budget\" texts") {
            CategoryDetailsScreen {
                // kaspresso checks this by itself
            }
        }
        step("When the user clicks on \"Manage\"") {
            CategoryDetailsScreen {
                tapOnManageButton()
            }
        }
        step("Then the option \"Edit budget\" is displayed in a dialog") {
            CategoryDetailsScreenBottomSheet {
                assertHasEditBudgetButton()
            }
        }
        step("When the user clicks on \"Edit budget\"") {
            CategoryDetailsScreenBottomSheet {
                tapOnEditBudgetButton()
            }
        }
        step("Then the budget editor screen is displayed") {
            EditBudgetAmountScreen {
                // kaspresso checks this by itself
            }
        }
        step("And an input field that contains the \"100.00\" monetary sum prefilled is displayed") {
            EditBudgetAmountScreen {
                assertInputHasAmount(BUDGET_AMOUNT)
            }
        }
        step("And the input field is focused") {
            EditBudgetAmountScreen {
                assertInputHasFocus()
            }
        }
        step("When the user clears the input field") {
            EditBudgetAmountScreen {
                clearBudgetAmount()
            }
        }
        step("And the user writes \"200\"") {
            EditBudgetAmountScreen {
                enterBudgetAmount(NEW_BUDGET_AMOUNT)
            }
        }
        step("Then \"\$200\" is shown") {
            EditBudgetAmountScreen {
                assertInputHasAmount(NEW_BUDGET_AMOUNT)
            }
        }
        step("When the user clicks on \"Update budget\"") {
            EditBudgetAmountScreen {
                tapOnUpdateBudgetBtn()
            }
        }
        step("Then it shows a loading spinner") {
            EditBudgetAmountScreen {
                assertUpdateBudgetBtnIsLoading()
            }
        }
        step("And the budget details screen is displayed with \"Total spend\" and \"Budget\" texts") {
            CategoryDetailsScreen {
                // kaspresso checks this by itself
            }
        }
    }

    companion object {
        const val BUDGET_AMOUNT = "100.00"
        const val NEW_BUDGET_AMOUNT = "200.00"
    }
}