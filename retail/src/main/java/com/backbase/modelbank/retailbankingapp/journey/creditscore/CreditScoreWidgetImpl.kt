/*
* Created by Backbase R&D B.V. on 21/08/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.creditscore

import android.content.Context
import android.view.View
import com.backbase.android.retail.journey.accounts_and_transactions.ViewProvider
import com.backbase.android.retail.journey.credit_score.widgetView.CreditScoreWidgetView

class CreditScoreWidgetImpl : ViewProvider {

    override fun getView(context: Context): View {
        return CreditScoreWidgetView(context)
    }
}