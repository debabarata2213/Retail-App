/*
 * Created by Backbase R&D B.V. on 11/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.movemoney

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsDetailsToActivityNavigationAction
import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentOrderViewData

/**
 * The [UpcomingPaymentsDetailsToActivityNavigationAction] implementation for the retail app.
 *
 * @property appRouting The [AppRouting] instance used for navigation.
 */
class RetailUpcomingPaymentDetailsToActivityNavigationAction(
    private val appRouting: AppRouting,
) : UpcomingPaymentsDetailsToActivityNavigationAction {

    override fun navigate(paymentOrderViewData: PaymentOrderViewData) {
        appRouting.getNavController().popBackStack()
    }
}
