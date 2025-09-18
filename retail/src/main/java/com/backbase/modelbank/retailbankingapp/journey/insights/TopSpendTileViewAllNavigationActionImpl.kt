package com.backbase.modelbank.retailbankingapp.journey.insights

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsInstanceId
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourney
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyArgs
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsLaunchScreen
import com.backbase.android.retail.journey.financialinsights.tile.topspend.TopSpendTileViewAllNavigationAction

/**
 * Routing when View All button  is clicked in TopSpend tile.
 * @property appRouting App Router
 * @property instanceId FinancialInsightsInstanceId for Koin qualifier
 */
internal class TopSpendTileViewAllNavigationActionImpl(
    private val appRouting: AppRouting,
    private val instanceId: FinancialInsightsInstanceId? = null
) : TopSpendTileViewAllNavigationAction {
    override fun navigate() {
        val bundle = bundleOf(
            FinancialInsightsJourney.START_DESTINATION_ARGS to FinancialInsightsJourneyArgs {
                launchScreen = FinancialInsightsLaunchScreen.DEFAULT
            },
            FinancialInsightsJourney.INSTANCE_ID to instanceId
        )
        appRouting.getNavController().navigate(R.id.action_to_financialInsightsJourney, bundle)
    }
}