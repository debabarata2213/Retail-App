/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.creditscore

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.credit_score.CreditScoreJourney
import com.backbase.android.retail.journey.credit_score.models.CreditScoreWebAppArgs
import com.backbase.android.retail.journey.credit_score.widgetView.CreditScoreWidgetView
import com.backbase.android.retail.journey.credit_score.widgetView.CreditScoreWidgetViewNavigateActions
import com.backbase.modelbank.retailbankingapp.R

/**
 * Navigate action when user clicked on [CreditScoreWidgetView].
 *
 * @property appRouting The [AppRouting] to navigate to the credit score screen.
 */
internal class RetailCreditScoreWidgetViewNavigateAction(
    private val appRouting: AppRouting,
) : CreditScoreWidgetViewNavigateActions {

    override fun navigateOnClick(webAppArgs: CreditScoreWebAppArgs) {
        appRouting.getNavController().navigate(
            R.id.action_to_creditScoreJourney, bundleOf(
                Pair(
                    CreditScoreJourney.CREDIT_JOURNEY_LAUNCH_ARGS, webAppArgs
                )
            )
        )
    }
}
