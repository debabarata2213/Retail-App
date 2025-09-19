/*
* Created by Backbase R&D B.V. on 12/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.auth

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.app.auth.session.SessionEndedRouter
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.AuthenticationJourney

internal class BusinessSessionEndedRouter(
    private val appRouting: AppRouting,
) : SessionEndedRouter {
    override fun onSessionEnded() {
        BBLogger.debug(
            "BusinessSessionEndedRouter",
            "Session ended; routing back to the Authentication Journey"
        )

        val navController = appRouting.getNavController()

        val currentDestination = navController.currentDestination
        val currentDestinationId = navController.currentDestination?.id ?: 0
        if (currentDestinationId != 0 && currentDestinationId != R.id.authenticationJourney) {
            navController.navigate(
                R.id.action_global_authenticationJourney,
                bundleOf(
                    AuthenticationJourney.LAUNCH_ACTION_END_SESSION to true
                )
            )
        } else
            BBLogger.warning(
                "BusinessSessionEndedRouter",
                "Cannot handle session ended when current destination is $currentDestination"
            )
    }
}
