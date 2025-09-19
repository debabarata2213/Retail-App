package com.backbase.modelbank.retailbankingapp.journey.insights

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsInstanceId
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourney
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourneyArgs
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsLaunchScreen
import com.backbase.android.retail.journey.financialinsights.dto.SpendingCategory
import com.backbase.android.retail.journey.financialinsights.tile.topspend.TopSpendTileOnItemSelectedNavigationAction
import java.time.LocalDate

/**
 * An implementation of [TopSpendTileOnItemSelectedNavigationAction] that navigates to the Budgets screen.
 * @property appRouting The [AppRouting] instance to navigate to the pockets journey.
 * @property instanceId The [FinancialInsightsInstanceId] of the Insights screen.
 */
internal class TopSpendTileOnItemSelectedNavigationActionImpl(
    private val appRouting: AppRouting,
    private val instanceId: FinancialInsightsInstanceId? = null
) : TopSpendTileOnItemSelectedNavigationAction {
    override fun navigate(exitParams: SpendingCategory) {
        val bundle = bundleOf(
            FinancialInsightsJourney.START_DESTINATION_ARGS to FinancialInsightsJourneyArgs {
                launchScreen = FinancialInsightsLaunchScreen.CATEGORY_DETAILS
                spendingCategory = exitParams
                period = LocalDate.now()
            },
            FinancialInsightsJourney.INSTANCE_ID to instanceId
        )
        appRouting.getNavController().navigate(R.id.action_to_financialInsightsJourney, bundle)
    }
}