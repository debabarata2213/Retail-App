/*
* Created by Backbase R&D B.V. on 12/07/2024.
*/
package com.backbase.modelbank.retailbankingapp.auth

import android.content.Context
import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.app.auth.session.SessionEndedRouter
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.AuthenticationJourney
import com.backbase.modelbank.retailbankingapp.R

internal class RetailSessionEndedRouter(
    private val context: Context,
    private val appRouting: AppRouting,
) : SessionEndedRouter {
    override fun onSessionEnded() {
        BBLogger.debug(
            "RetailSessionEndedRouter",
            "Session ended; routing back to the Authentication Journey"
        )

        val navController = appRouting.getNavController()

        val currentDestination = navController.currentDestination
        val currentDestinationId = navController.currentDestination?.id ?: 0
        if (currentDestinationId != 0 && currentDestinationId != R.id.authenticationJourney) {
            navController.navigate(
                R.id.action_global_authenticationJourney,
                bundleOf(
                    AuthenticationJourney.LAUNCH_ACTION_END_SESSION to true,
                    AuthenticationJourney.LAUNCH_ALERT_TITLE to
                            context.getText(R.string.usApp_alerts_sessionExpired_title),
                    AuthenticationJourney.LAUNCH_ALERT_MESSAGE to
                            context.getText(R.string.usApp_alerts_sessionExpired_message)
                )
            )
        } else
            BBLogger.warning(
                "RetailSessionEndedRouter",
                "Cannot handle session ended when current destination is $currentDestination"
            )
    }
}
