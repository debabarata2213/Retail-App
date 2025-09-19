/*
* Created by Backbase R&D B.V. on 05/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.splash

import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.app.splash.SplashRouter
import com.backbase.android.updater.AppUpdaterJourney

/**
 * Implementation of [SplashRouter] for retail app.
 */
internal class BusinessSplashRouter(
    private val appRouting: AppRouting,
) : SplashRouter {

    override fun navigateToApp() {
        appRouting.getNavController().navigate(R.id.action_splashScreen_to_authentication)
    }

    override fun navigateToAppUpdater(isMandatory: Boolean) {
        appRouting.getNavController().navigate(
            R.id.action_splashScreen_to_appUpdater,
            AppUpdaterJourney.createArguments {
                isUpdateMandatory = isMandatory
            }
        )
    }
}
