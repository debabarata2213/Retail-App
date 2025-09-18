/*
 * Created by Backbase R&D B.V. on 11/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.movemoney

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.payments.PaymentJourney
import com.backbase.android.retail.journey.payments.PaymentRouter

/**
 * A [PaymentRouter] implementation for the MoveMoneyHub feature.
 *
 * @property appRouting The [AppRouting] used to navigate from the [PaymentJourney].
 */
internal class RetailPaymentRouter(
    private val appRouting: AppRouting,
) : PaymentRouter {

    override fun onExit(stepNavController: NavController) {
        appRouting.getNavController().popBackStack()
    }
}
