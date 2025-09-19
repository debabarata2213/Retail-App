/*
* Created by Backbase R&D B.V. on 11/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.movemoney

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsDetailsOnCancelNavigationAction
import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentOrderViewData

/**
 * The [UpcomingPaymentsDetailsOnCancelNavigationAction] implementation for the retail app.
 *
 * @property appRouting The [AppRouting] used to navigate back.
 */
internal class RetailUpcomingPaymentDetailsOnCancelNavigationAction(
    private val appRouting: AppRouting,
) : UpcomingPaymentsDetailsOnCancelNavigationAction {

    override fun navigate(paymentOrderViewData: PaymentOrderViewData) {
        appRouting.getNavController().popBackStack()
    }
}
