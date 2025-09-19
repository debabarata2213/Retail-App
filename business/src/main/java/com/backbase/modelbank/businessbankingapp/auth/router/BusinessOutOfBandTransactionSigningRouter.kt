/*
 * Created by Backbase R&D B.V. on 28/09/2024.
 */
package com.backbase.modelbank.businessbankingapp.auth.router

import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.app.ext.isFragmentInBackStack
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.routing.api.OutOfBandTransactionSigningRouter

/**
 * Router for Retail Out of Band Transaction Signing.
 *
 * @property appRouting the [AppRouting] instance.
 */
internal class BusinessOutOfBandTransactionSigningRouter(
    private val appRouting: AppRouting,
) : OutOfBandTransactionSigningRouter {

    override fun onTransactionSigningFinished() {
        BBLogger.debug(
            "RetailOutOfBandTransactionSigningRouter",
            "Out of band Transaction Signing Finished"
        )
        val navController = appRouting.getNavController()
        if (!navController.isFragmentInBackStack(R.id.homeTabBusiness))
            navController.navigate(R.id.homeTabBusiness)
    }

    override fun onDeviceBlocked() {
        BBLogger.debug(
            "RetailOutOfBandTransactionSigningRouter",
            "Device is blocked during Out of band transaction signing. Restarting the Auth Journey ..."
        )
    }
}