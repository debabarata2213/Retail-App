/*
 * Created by Backbase R&D B.V. on 15/11/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.movemoney

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.payments.EditPaymentCompleteNavigationAction
import com.backbase.android.retail.journey.payments.model.PaymentOrderResponse
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourney
import com.backbase.modelbank.retailbankingapp.R

/**
 * Navigation action that is invoked when a scheduled payment is edited, navigates back to the home
 * screen of the app.
 */
class RetailEditPaymentCompleteNavigationAction(
    private val appRouting: AppRouting
) : EditPaymentCompleteNavigationAction {

    override fun navigate(
        navController: NavController,
        nextStepId: Int,
        paymentOrderResponse: PaymentOrderResponse
    ) {
        appRouting.getAppCompatActivity()?.supportFragmentManager?.let {
            UpcomingPaymentsJourney.requestScheduledPaymentsRefresh(it)
        }
        appRouting.getNavController().popBackStack(R.id.homeScreen, false)
    }
}