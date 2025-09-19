/*
 * Created by Backbase R&D B.V. on 17/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.localeselector

import com.backbase.android.app.AppRouting
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.android.retail.journey.locale_selector.select.LocaleSelectedRouter
import com.backbase.modelbank.retailbankingapp.R

/**
 * A [LocaleSelectedRouter] implementation that handles navigation after the user confirms their locale selection.
 * This class uses the[AppRouting] to navigate to the self-enrollment screen.
 *
 * @property appRouting The [AppRouting] instance used for navigation.
 */
internal class LocaleSelectedRouterImpl(
    private val appRouting: AppRouting,
    private val authenticationUseCase: AuthenticationUseCase,
) : LocaleSelectedRouter {

    override fun onLocaleSelectionConfirmed() {
        if (authenticationUseCase.isDeviceRegistered()) {
            appRouting.getNavController().navigate(R.id.action_localeSelector_to_authentication)
        } else {
            appRouting.getNavController().navigate(R.id.action_localeSelector_selfEnrollment)
        }
    }
}
