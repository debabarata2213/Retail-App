/*
 * Created by Backbase R&D B.V. on 09/10/2024.
 */
package com.backbase.modelbank.businessbankingapp.auth.router

import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.app.ext.isFragmentInBackStack
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.routing.api.OutOfBandAuthenticationRouter

/**
 * Router for Retail Out of Band Authentication.
 *
 * @property appRouting the [AppRouting] instance.
 */
internal class BusinessOutOfBandAuthenticationRouter(
    private val appRouting: AppRouting,
) : OutOfBandAuthenticationRouter {

    override fun onAuthenticationFinished() {
        BBLogger.debug("BusinessOutOfBandAuthenticationRouter", "Out of band Authentication Finished")
        val navController = appRouting.getNavController()
        if (!navController.isFragmentInBackStack(R.id.homeTabBusiness))
            navController.navigate(R.id.homeTabBusiness)
    }

    override fun onDeviceBlocked() {
        BBLogger.warning(
            "BusinessOutOfBandAuthenticationRouter",
            "Device is blocked during Out of band Authentication. Restarting the Auth Journey ..."
        )
    }
}