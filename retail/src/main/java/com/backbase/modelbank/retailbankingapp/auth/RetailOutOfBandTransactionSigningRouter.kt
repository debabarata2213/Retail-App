/*
 * Created by Backbase R&D B.V. on 28/09/2024.
*/
package com.backbase.modelbank.retailbankingapp.auth

import com.backbase.android.app.AppRouting
import com.backbase.android.app.ext.isFragmentInBackStack
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.routing.api.OutOfBandTransactionSigningRouter
import com.backbase.modelbank.retailbankingapp.R

/**
 * Router for Retail Out of Band Transaction Signing.
 *
 * @property appRouting the [AppRouting] instance.
 */
class RetailOutOfBandTransactionSigningRouter(
    private val appRouting: AppRouting,
) : OutOfBandTransactionSigningRouter {

    override fun onTransactionSigningFinished() {
        BBLogger.debug(
            "RetailOutOfBandTransactionSigningRouter",
            "Out of band Transaction Signing Finished"
        )
        val navController = appRouting.getNavController()
        if (!navController.isFragmentInBackStack(R.id.homeScreen))
            navController.navigate(R.id.homeScreen)
    }

    override fun onDeviceBlocked() {
        BBLogger.debug(
            "RetailOutOfBandTransactionSigningRouter",
            "Device is blocked during Out of band transaction signing. Restarting the Auth Journey ..."
        )
    }
}
