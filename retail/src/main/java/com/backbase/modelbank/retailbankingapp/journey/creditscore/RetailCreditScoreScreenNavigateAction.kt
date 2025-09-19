/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.creditscore

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.credit_score.creditScreen.CreditScoreScreen
import com.backbase.android.retail.journey.credit_score.creditScreen.CreditScoreScreenNavigateUpAction

/**
 * Navigate up action when user click on back button in credit score screen [CreditScoreScreen].
 *
 * @property appRouting The [AppRouting] to navigate up.
 */
internal class RetailCreditScoreScreenNavigateAction(
    private val appRouting: AppRouting,
) : CreditScoreScreenNavigateUpAction {

    override fun onNavigateUp() {
        appRouting.getNavController().popBackStack()
    }
}
