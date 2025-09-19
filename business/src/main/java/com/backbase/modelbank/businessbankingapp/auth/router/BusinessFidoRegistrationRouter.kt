package com.backbase.modelbank.businessbankingapp.auth.router

import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.routing.api.FidoRegistrationRouter

/**
 * Router for Retail Out of Band Transaction Signing.
 *
 * @property appRouting the [AppRouting] instance.
 */
internal class BusinessFidoRegistrationRouter(
    private val appRouting: AppRouting,
) : FidoRegistrationRouter {
    override fun onFidoRegistrationCompleted() {
        BBLogger.debug(
            "RetailLateEnrollBiometricRouter",
            "Late enroll biometric finished"
        )
        val navController = appRouting.getNavController()
        navController.navigate(R.id.homeTabBusiness)
    }
}