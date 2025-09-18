/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.insights

import android.app.Application
import com.backbase.andriod.retail.journey.gen_2_arrangements_client_2_insights_arrangements_use_case.InsightsArrangementsUseCaseImpl
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apiRoot
import com.backbase.android.clients.arrangementmanagerapiv2.api.ProductSummaryApi
import com.backbase.android.clients.budgetplannerapiv3.api.BudgetsApi
import com.backbase.android.clients.incomeexpenseanalyzerapiv1.api.CategoryTotalsApi
import com.backbase.android.clients.incomeexpenseanalyzerapiv1.api.LeftToSpendApi
import com.backbase.android.clients.transactioncategorycollectorapiv2.api.CategoriesApi
import com.backbase.android.clients.transactionsapiv2.api.TransactionClientApi
import com.backbase.android.dbs.dataproviders.NetworkDBSDataProvider
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsInstanceId
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyConfiguration
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyScope
import com.backbase.android.retail.journey.financialinsights.arrangements_use_case.InsightsArrangementUseCase
import com.backbase.android.retail.journey.financialinsights.budget.selectcategory.SelectBudgetCategoryScreenNavigateUpAction
import com.backbase.android.retail.journey.financialinsights.category.details.CategoryDetailsScreenNavigateUpAction
import com.backbase.android.retail.journey.financialinsights.gen_2_budgets_client_3_use_case.BudgetsUseCaseImpl
import com.backbase.android.retail.journey.financialinsights.gen_2_expense_analyzer_client_1_use_case.IncomeExpenseAnalyzerUseCaseImpl
import com.backbase.android.retail.journey.financialinsights.gen_2_transaction_client_2_use_case.TransactionCategoriesUseCaseImpl
import com.backbase.android.retail.journey.financialinsights.gen_2_transaction_client_2_use_case.TransactionsUseCaseImpl
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenNavigateUpAction
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenOnBudgetItemClickedNavigationAction
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenOnCategoryItemClickedNavigationAction
import com.backbase.android.retail.journey.financialinsights.insights.InsightsScreenOnCreateBudgetClickedNavigationAction
import com.backbase.android.retail.journey.financialinsights.success.budget.create.CreateBudgetSuccessScreenOnDoneNavigationAction
import com.backbase.android.retail.journey.financialinsights.tile.budget.BudgetsTileCreateBudgetNavigationAction
import com.backbase.android.retail.journey.financialinsights.tile.budget.BudgetsTileOnBudgetSelectedNavigationAction
import com.backbase.android.retail.journey.financialinsights.tile.budget.BudgetsTileViewAllNavigationAction
import com.backbase.android.retail.journey.financialinsights.tile.topspend.TopSpendTileOnItemSelectedNavigationAction
import com.backbase.android.retail.journey.financialinsights.tile.topspend.TopSpendTileViewAllNavigationAction
import com.backbase.android.retail.journey.financialinsights.usecase.BudgetsUseCase
import com.backbase.android.retail.journey.financialinsights.usecase.IncomeExpenseAnalyzerUseCase
import com.backbase.android.retail.journey.financialinsights.usecase.TransactionCategoriesUseCase
import com.backbase.android.retail.journey.financialinsights.usecase.TransactionsUseCase
import com.backbase.android.retail.journey.pockets.PocketsJourneyConfiguration
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.BANNERS_CAROUSEL_INSIGHTS
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.FINANCIAL_INSIGHTS_TILE
import org.koin.android.ext.koin.androidContext
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module
import java.net.URI

internal fun Module.financialInsightsModule(block: FinancialInsightsDependenciesScope.() -> Unit) {
    val dependencies = FinancialInsightsDependenciesScope().apply(block)

    scope<FinancialInsightsJourneyScope> {
        scoped {
            val serverUri = URI("${apiRoot()}/income-expense-analyzer")
            CategoryTotalsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
                backbase = get()
            )
        }

        scoped {
            val serverUri = URI("${apiRoot()}/transaction-category-collector")
            CategoriesApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
                backbase = get()
            )
        }

        scoped {
            val serverUri = URI("${apiRoot()}/budget-planner")
            BudgetsApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
                backbase = get()
            )
        }

        scoped {
            val serverUri = URI("${apiRoot()}/arrangement-manager")
            ProductSummaryApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
                backbase = get()
            )
        }

        scoped {
            val serverUri = URI("${apiRoot()}/income-expense-analyzer")
            LeftToSpendApi(
                context = get<Application>(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = get(),
                backbase = get()
            )
        }

        scoped {
            val serverUri = URI("${apiRoot()}/transaction-manager")
            TransactionClientApi(
                context = androidContext(),
                moshi = get(),
                parser = get(),
                serverUri = serverUri,
                provider = NetworkDBSDataProvider(androidContext()),
                backbase = get()
            )
        }

        scoped(definition = dependencies.journeyConfiguration)
        scoped(
            qualifier = FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE)
        ) {
            defaultFinancialInsightsJourneyConfiguration {
                disableScreenAppBar = false
            }
        }

        scoped(
            qualifier = FinancialInsightsInstanceId.Custom(BANNERS_CAROUSEL_INSIGHTS)
        ) {
            defaultFinancialInsightsJourneyConfiguration {
                disableScreenAppBar = false
            }
        }
        scoped(definition = dependencies.budgetsUseCase)
        scoped(
            definition = dependencies.budgetsUseCase,
            qualifier = FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE)
        )
        scoped(
            definition = dependencies.budgetsUseCase,
            qualifier = FinancialInsightsInstanceId.Custom(BANNERS_CAROUSEL_INSIGHTS)
        )
        scoped(definition = dependencies.transactionCategoriesUseCase)
        scoped(
            definition = dependencies.transactionCategoriesUseCase,
            qualifier = FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE)
        )
        scoped(
            definition = dependencies.transactionCategoriesUseCase,
            qualifier = FinancialInsightsInstanceId.Custom(BANNERS_CAROUSEL_INSIGHTS)
        )

        scoped(definition = dependencies.transactionsUseCase)
        scoped(
            definition = dependencies.transactionsUseCase,
            qualifier = FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE)
        )
        scoped(
            definition = dependencies.transactionsUseCase,
            qualifier = FinancialInsightsInstanceId.Custom(BANNERS_CAROUSEL_INSIGHTS)
        )

        scoped(definition = dependencies.financialInsightsUseCase)
        scoped(
            definition = dependencies.financialInsightsUseCase,
            qualifier = FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE)
        )
        scoped(
            definition = dependencies.financialInsightsUseCase,
            qualifier = FinancialInsightsInstanceId.Custom(BANNERS_CAROUSEL_INSIGHTS)
        )
        scoped(definition = dependencies.insightsArrangementsUseCase)
        scoped(definition = dependencies.insightsArrangementsUseCase, qualifier =  FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE))
        scoped(definition = dependencies.insightsArrangementsUseCase, qualifier =  FinancialInsightsInstanceId.Custom(BANNERS_CAROUSEL_INSIGHTS))

        scoped<TopSpendTileViewAllNavigationAction>(
            qualifier = FinancialInsightsInstanceId.Custom(
                FINANCIAL_INSIGHTS_TILE
            )
        ) {
            TopSpendTileViewAllNavigationActionImpl(
                appRouting = get<AppRouting>(),
                instanceId = FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE)
            )
        }

        scoped<TopSpendTileOnItemSelectedNavigationAction>(
            qualifier = FinancialInsightsInstanceId.Custom(
                FINANCIAL_INSIGHTS_TILE
            )
        ) {
            TopSpendTileOnItemSelectedNavigationActionImpl(
                appRouting = get<AppRouting>(),
                instanceId = FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE)
            )
        }

        scoped<InsightsScreenNavigateUpAction>(
            qualifier = FinancialInsightsInstanceId.Custom(
                FINANCIAL_INSIGHTS_TILE
            )
        ) {
            InsightsScreenNavigateUpActionImpl(get())
        }

        scoped<InsightsScreenNavigateUpAction>(
            qualifier = FinancialInsightsInstanceId.Custom(
                BANNERS_CAROUSEL_INSIGHTS
            )
        ) {
            InsightsScreenNavigateUpActionImpl(get())
        }

        scoped<BudgetsTileViewAllNavigationAction>(
            qualifier = FinancialInsightsInstanceId.Custom(
                FINANCIAL_INSIGHTS_TILE
            )
        ) {
            BudgetsTileViewAllNavigationActionImpl(
                appRouting = get<AppRouting>(),
                instanceId = FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE)
            )
        }

        scoped<BudgetsTileOnBudgetSelectedNavigationAction>(
            qualifier = FinancialInsightsInstanceId.Custom(
                FINANCIAL_INSIGHTS_TILE
            )
        ) {
            BudgetsTileOnBudgetSelectedNavigationActionImpl(
                appRouting = get<AppRouting>(),
                instanceId = FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE)
            )
        }

        scoped<BudgetsTileCreateBudgetNavigationAction>(
            qualifier = FinancialInsightsInstanceId.Custom(
                FINANCIAL_INSIGHTS_TILE
            )
        ) {
            BudgetsTileCreateBudgetNavigationActionImpl(
                appRouting = get<AppRouting>(),
                instanceId = FinancialInsightsInstanceId.Custom(FINANCIAL_INSIGHTS_TILE)
            )
        }

        scoped<InsightsScreenOnBudgetItemClickedNavigationAction> {
            InsightsScreenOnBudgetItemClickedNavigationActionImpl(get())
        }
        scoped<InsightsScreenOnCategoryItemClickedNavigationAction> {
            InsightsScreenOnCategoryItemClickedNavigationActionImpl(get())
        }
        scoped<InsightsScreenOnCreateBudgetClickedNavigationAction> {
            InsightsScreenOnCreateBudgetClickedNavigationActionImpl(get())
        }
        scoped<SelectBudgetCategoryScreenNavigateUpAction> {
            SelectBudgetCategoryScreenNavigateUpActionImpl(get())
        }

        scoped<SelectBudgetCategoryScreenNavigateUpAction>(
            qualifier = FinancialInsightsInstanceId.Custom(
                FINANCIAL_INSIGHTS_TILE
            )
        ) {
            SelectBudgetCategoryScreenNavigateUpActionImpl(get())
        }

        scoped<SelectBudgetCategoryScreenNavigateUpAction>(
            qualifier = FinancialInsightsInstanceId.Custom(
                BANNERS_CAROUSEL_INSIGHTS
            )
        ) {
            SelectBudgetCategoryScreenNavigateUpActionImpl(get())
        }

        scoped<CategoryDetailsScreenNavigateUpAction> {
            CategoryDetailsScreenNavigateUpActionImpl(get())
        }

        scoped<CategoryDetailsScreenNavigateUpAction>(
            qualifier = FinancialInsightsInstanceId.Custom(
                FINANCIAL_INSIGHTS_TILE
            )
        ) {
            CategoryDetailsScreenNavigateUpActionImpl(get())
        }
        scoped<CreateBudgetSuccessScreenOnDoneNavigationAction> {
            CreateBudgetSuccessScreenOnDoneNavigationActionImpl(get())
        }
    }
}

internal fun financialInsightsModule(): Module = module {
    financialInsightsModule {
        journeyConfiguration = {
            defaultFinancialInsightsJourneyConfiguration()
        }
        budgetsUseCase = {
            BudgetsUseCaseImpl(
                client = get()
            )
        }
        transactionCategoriesUseCase = {
            TransactionCategoriesUseCaseImpl(
                client = get()
            )
        }
        financialInsightsUseCase = {
            IncomeExpenseAnalyzerUseCaseImpl(
                client = get(),
                leftToSpendApi = get()
            )
        }

        insightsArrangementsUseCase = {
            InsightsArrangementsUseCaseImpl(client = get())
        }

        transactionsUseCase = {
            TransactionsUseCaseImpl(client = get())
        }

    }
}

/**
 * A scope class used to define dependencies for the FinancialInsights module.
 *
 * This class allows you to specify the providers for the configuration and usecase
 * required by the FinancialInsights feature.
 */
internal class FinancialInsightsDependenciesScope internal constructor() {
    /**
     * The definition for the [FinancialInsightsJourneyConfiguration] to be used within the scope.
     */
    lateinit var journeyConfiguration: Definition<FinancialInsightsJourneyConfiguration>

    /**
     * The definition for the [BudgetsUseCase] to be used within the scope.
     */
    lateinit var budgetsUseCase: Definition<BudgetsUseCase>

    /**
     * The definition for the [TransactionCategoriesUseCase] to be used within the scope.
     */
    lateinit var transactionCategoriesUseCase: Definition<TransactionCategoriesUseCase>

    /**
     * The definition for the [IncomeExpenseAnalyzerUseCase] to be used within the scope.
     */
    lateinit var financialInsightsUseCase: Definition<IncomeExpenseAnalyzerUseCase>

    /**
     * The definition for the [InsightsArrangementUseCase] to be used within the scope.
     */
    lateinit var insightsArrangementsUseCase : Definition<InsightsArrangementUseCase>

    /**
     * The definition for the [TransactionsUseCase] to be used within the scope.
     */
    lateinit var transactionsUseCase : Definition<TransactionsUseCase>
}

/**
 * Creates a default [PocketsJourneyConfiguration] with the provided [initializer].
 *
 * @param initializer A lambda function that can be used to customize the [PocketsJourneyConfiguration].
 */
fun defaultFinancialInsightsJourneyConfiguration(
    initializer: FinancialInsightsJourneyConfiguration.Builder.() -> Unit = {}
) = FinancialInsightsJourneyConfiguration.Builder().apply {
    disableScreenAppBar = true
}.apply(initializer).build()



//
//package com.backbase.modelbank.retailbankingapp.journey.dashboard.custom_view_model
//
//import androidx.lifecycle.MutableLiveData
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.liveData
//import androidx.lifecycle.viewModelScope
//import com.backbase.android.clients.budgetplannerapiv3.api.BudgetsApi
//import com.backbase.android.clients.budgetplannerapiv3.api.BudgetsApiParams
//import com.backbase.android.clients.budgetplannerapiv3.model.Budget
//import com.backbase.android.clients.budgetplannerapiv3.model.SortDirection
//import kotlinx.coroutines.launch
//
//class BudgetsViewModel(private val budgetsApi: BudgetsApi) : ViewModel() {
//
//    val budgetsLiveData = MutableLiveData<List<Budget>>()
//    val errorLiveData = MutableLiveData<String>()
//
//    fun loadBudgets() {
//        // Build the params (can customize month, direction, orderBy)
//        val params = BudgetsApiParams.GetBudgets {
//        }
//
//        // Launch coroutine to call API (assuming call supports suspend execute)
//        viewModelScope.launch {
//            try {
//                val budgets = budgetsApi.getBudgets(params).execute()
//                budgetsLiveData.postValue(budgets as List<Budget>?)
//            } catch (e: Exception) {
//                errorLiveData.postValue(e.message ?: "Unknown error")
//            }
//        }
//    }
//}
