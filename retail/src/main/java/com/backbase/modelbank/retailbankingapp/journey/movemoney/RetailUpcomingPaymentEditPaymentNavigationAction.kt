/*
 * Created by Backbase R&D B.V. on 11/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.movemoney

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.payments.PaymentJourney
import com.backbase.android.retail.journey.payments.PaymentJourneyArguments
import com.backbase.android.retail.journey.payments.PaymentJourneyMode
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsEditPaymentNavigationAction
import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentOrderViewData
import com.backbase.android.retail.journey.pockets.PocketPaymentMode
import com.backbase.android.retail.journey.pockets.PocketsJourney
import com.backbase.android.retail.journey.pockets.PocketsJourneyArguments
import com.backbase.android.retail.journey.pockets.PocketsJourneyConfiguration
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.movemoney.OOTBPaymentTypes.mapPaymentType
import com.backbase.modelbank.retailbankingapp.journey.pockets.asPocketPaymentData
import org.koin.java.KoinJavaComponent

/**
 * The [UpcomingPaymentsEditPaymentNavigationAction] implementation for the retail app.
 *
 * @property appRouting The [AppRouting] used for navigation.
 */
class RetailUpcomingPaymentEditPaymentNavigationAction(
    private val appRouting: AppRouting,
) : UpcomingPaymentsEditPaymentNavigationAction {

    override fun navigate(paymentOrderViewData: PaymentOrderViewData) {
        val pocketsJourneyConfiguration =
            KoinJavaComponent.getKoin().getOrNull<PocketsJourneyConfiguration>()
        if (paymentOrderViewData.paymentType == pocketsJourneyConfiguration?.addMoneyScreenConfiguration?.paymentType) {
            val bundle = bundleOf(PocketsJourney.START_DESTINATION_ARGS to
                    bundleOf(
                        PocketsJourney.START_DESTINATION_ARGS to
                                bundleOf(
                                    PocketsJourney.START_DESTINATION_ARGS to PocketsJourneyArguments {
                                        pocketPaymentMode = PocketPaymentMode.EDIT
                                        pocketPaymentData =
                                            paymentOrderViewData.asPocketPaymentData()
                                    }
                                )
                    )
            )

            appRouting.getNavController().navigate(
                R.id.action_upcomingPaymentsJourney_edit_pockets_payment,
                bundle
            )

        } else {
            appRouting.getNavController().navigate(
                R.id.action_upcomingPaymentsJourney_edit_payment,
                bundleOf(
                    PaymentJourney.PAYMENT_JOURNEY_TYPE to paymentOrderViewData.mapPaymentType(),
                    PaymentJourney.PAYMENT_JOURNEY_MODE to PaymentJourneyMode.Edit,
                    PaymentJourney.PAYMENT_JOURNEY_ARGS to PaymentJourneyArguments {
                        paymentData = paymentOrderViewData.asPaymentData()
                    })
            )
        }
    }
}
