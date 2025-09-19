package com.backbase.modelbank.retailbankingapp.journey.insights

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsInstanceId
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourney
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyArgs
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsLaunchScreen
import com.backbase.android.retail.journey.financialinsights.tile.budget.BudgetsTileCreateBudgetNavigationAction
import com.backbase.android.retail.journey.financialinsights.tile.budget.BudgetsTileOnCreateBudgetClickedExitParams
import com.backbase.modelbank.retailbankingapp.R

internal class BudgetsTileCreateBudgetNavigationActionImpl(
    private val appRouting: AppRouting,
    private val instanceId: FinancialInsightsInstanceId? = null
) : BudgetsTileCreateBudgetNavigationAction {
    override fun navigate(exitParams: BudgetsTileOnCreateBudgetClickedExitParams) {
        val bundle = bundleOf(
            FinancialInsightsJourney.START_DESTINATION_ARGS to
                    FinancialInsightsJourneyArgs {
                        launchScreen = FinancialInsightsLaunchScreen.CREATE_BUDGET
                        currencyCode = exitParams.currencyCode
                    },
            FinancialInsightsJourney.INSTANCE_ID to instanceId
        )
        appRouting.getNavController().navigate(R.id.action_to_financialInsightsJourney, bundle)
    }
}