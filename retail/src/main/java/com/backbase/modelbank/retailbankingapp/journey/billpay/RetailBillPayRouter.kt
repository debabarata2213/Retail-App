/*
* Created by Backbase R&D B.V. on 11/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.journey.billpay

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.billPaySso.BillPayIntegratorSsoJourney
import com.backbase.android.retail.journey.billPaySso.BillPayIntegratorSsoRouter

/**
 * A router implementation for the [BillPayIntegratorSsoJourney].
 *
 * @property appRouter The [AppRouting] instance used to navigate within the application.
 */
internal class RetailBillPayRouter(
    private val appRouter: AppRouting,
) : BillPayIntegratorSsoRouter {

    override fun exit() {
        appRouter.getNavController().popBackStack()
    }
}
