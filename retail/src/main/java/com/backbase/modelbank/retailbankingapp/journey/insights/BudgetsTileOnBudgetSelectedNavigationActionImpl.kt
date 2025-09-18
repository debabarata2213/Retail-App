package com.backbase.modelbank.retailbankingapp.journey.insights

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsInstanceId
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourney
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyArgs
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsLaunchScreen
import com.backbase.android.retail.journey.financialinsights.dto.BudgetItem
import com.backbase.android.retail.journey.financialinsights.tile.budget.BudgetsTileOnBudgetSelectedNavigationAction
import com.backbase.modelbank.retailbankingapp.R
import java.time.LocalDate

/**
 * Routing when budget is clicked in Budgets tile.
 * @property appRouting App Router
 * @property instanceId FinancialInsightsInstanceId for Koin qualifier
 */
internal class BudgetsTileOnBudgetSelectedNavigationActionImpl(
    private val appRouting: AppRouting,
    private val instanceId: FinancialInsightsInstanceId? = null
):
    BudgetsTileOnBudgetSelectedNavigationAction {
    override fun navigate(exitParams: BudgetItem) {
        val bundle = bundleOf(
            FinancialInsightsJourney.START_DESTINATION_ARGS to FinancialInsightsJourneyArgs {
                launchScreen = FinancialInsightsLaunchScreen.BUDGET_DETAILS
                budgetItem = exitParams
                period = LocalDate.now()
            },
            FinancialInsightsJourney.INSTANCE_ID to instanceId
        )
        appRouting.getNavController().navigate(R.id.action_to_financialInsightsJourney, bundle)
    }
}