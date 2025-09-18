/*
 * Created by Backbase R&D B.V. on 28/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.auth

import com.backbase.android.app.AppRouting
import com.backbase.android.app.ext.isFragmentInBackStack
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.routing.api.OutOfBandAuthenticationRouter
import com.backbase.modelbank.retailbankingapp.R

/**
 * Router for Retail Out of Band Authentication.
 *
 * @property appRouting the [AppRouting] instance.
 */
internal class RetailOutOfBandAuthenticationRouter(
    private val appRouting: AppRouting,
) : OutOfBandAuthenticationRouter {

    override fun onAuthenticationFinished() {
        BBLogger.debug("RetailOutOfBandAuthenticationRouter", "Out of band Authentication Finished")
        val navController = appRouting.getNavController()
        if (!navController.isFragmentInBackStack(R.id.homeScreen))
            navController.navigate(R.id.homeScreen)
    }

    override fun onDeviceBlocked() {
        BBLogger.warning(
            "RetailOutOfBandAuthenticationRouter",
            "Device is blocked during Out of band Authentication. Restarting the Auth Journey ..."
        )
    }
}
