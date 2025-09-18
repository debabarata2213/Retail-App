/*
* Created by Backbase R&D B.V. on 11/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.movemoney

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsActivityToDetailsNavigationAction
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsJourney
import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentOrderViewData
import com.backbase.modelbank.retailbankingapp.R

/**
 * The [UpcomingPaymentsActivityToDetailsNavigationAction] implementation for the retail app.
 *
 * @property appRouting The [AppRouting] to be used for navigation.
 */
class RetailUpcomingPaymentActivityToDetailsNavigationAction(
    private val appRouting: AppRouting,
) : UpcomingPaymentsActivityToDetailsNavigationAction {

    override fun navigate(paymentOrderViewData: PaymentOrderViewData) {
        // edit feature of allowance payments is intended to be disabled for retail composable apps as part of the requirement.
        paymentOrderViewData.isEditFeatureEnabled = paymentOrderViewData.paymentType != OOTBPaymentTypes.FAMILY_ALLOWANCE

        appRouting.getNavController().navigate(
            R.id.action_mainScreen_to_upcomingPaymentsJourney,
            bundleOf(
                UpcomingPaymentsJourney.LAUNCH_SCREEN to UpcomingPaymentsJourney.ScreenArgs.PAYMENT_DETAILS,
                UpcomingPaymentsJourney.PAYMENT_ORDER_VIEW_DATA to paymentOrderViewData
            )
        )
    }
}
