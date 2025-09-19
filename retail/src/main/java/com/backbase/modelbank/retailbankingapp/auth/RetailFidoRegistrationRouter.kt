/*
 * Created by Backbase R&D B.V. on 28/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.auth

import com.backbase.android.app.AppRouting
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.routing.api.FidoRegistrationRouter
import com.backbase.modelbank.retailbankingapp.R

/**
 * Router for Retail Out of Band Authentication.
 *
 * @property appRouting the [AppRouting] instance.
 */
internal class RetailFidoRegistrationRouter(
    private val appRouting: AppRouting,
) : FidoRegistrationRouter {
    override fun onFidoRegistrationCompleted() {
        BBLogger.debug(
            "LateEnrollBiometricRouter",
            "Late enroll biometric Finished"
        )
        appRouting.getNavController().navigate(R.id.action_to_home_tab)
    }
}
