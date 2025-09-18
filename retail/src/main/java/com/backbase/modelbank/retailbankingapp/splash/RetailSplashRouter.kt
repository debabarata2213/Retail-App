/*
* Created by Backbase R&D B.V. on 05/07/2024.
*/
package com.backbase.modelbank.retailbankingapp.splash

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.app.COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER
import com.backbase.android.app.splash.SplashRouter
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.android.retail.journey.locale_selector.LocaleSelectorConfiguration
import com.backbase.android.retail.journey.locale_selector.LocaleSelectorJourney
import com.backbase.android.updater.AppUpdaterJourney
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.localeselector.isLocaleSelectionEnabled
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.koin.java.KoinJavaComponent.getKoin

/**
 * Implementation of [SplashRouter] for retail app.
 */
internal class RetailSplashRouter(
    private val appRouting: AppRouting,
    private val localeSelectorConfiguration: LocaleSelectorConfiguration?,
    private val authenticationUseCase: AuthenticationUseCase,
    private val coroutineScope: CoroutineScope = getKoin().get(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER),
) : SplashRouter {

    override fun navigateToApp() {
        coroutineScope.launch {
            if (authenticationUseCase.isDeviceRegistered() && authenticationUseCase.isSessionValid()) {
                appRouting.getNavController().navigate(R.id.action_to_workspaceSelector)
            } else {
                if (localeSelectorConfiguration.isLocaleSelectionEnabled()) {
                    appRouting.getNavController().navigate(
                        R.id.action_global_localeSelector,
                        bundleOf(LocaleSelectorJourney.MODE to LocaleSelectorJourney.Mode.SELECT)
                    )
                } else {
                    appRouting.getNavController().navigate(
                        resId = R.id.action_splashScreen_to_authentication
                    )
                }
            }
        }
    }

    override fun navigateToAppUpdater(isMandatory: Boolean) {
        appRouting.getNavController().navigate(
            resId = R.id.action_splashScreen_to_appUpdater,
            args = AppUpdaterJourney.createArguments {
                isUpdateMandatory = isMandatory
            }
        )
    }
}
