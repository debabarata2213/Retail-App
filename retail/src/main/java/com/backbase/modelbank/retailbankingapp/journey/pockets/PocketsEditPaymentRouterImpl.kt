/*
 * Created by Backbase R&D B.V. on 16/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.pockets

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.pockets.PocketsEditPaymentRouter

/**
 * An implementation of [PocketsEditPaymentRouter] that navigates up in the navigation stack.
 *
 * @property appRouting The [AppRouting] to navigate up in the navigation stack.
 */
class PocketsEditPaymentRouterImpl(
    private val appRouting: AppRouting,
) : PocketsEditPaymentRouter {

    override fun onExit() {
        appRouting.getNavController().popBackStack()
    }
}
