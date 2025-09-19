package com.backbase.modelbank.retailbankingapp.auth

import com.backbase.android.app.AppRouting
import com.backbase.android.identity.journey.userprofile.password.ChangePasswordRouter

/**
 * The router that is called when the user has successfully changed their password.
 *
 * @property appRouting The [AppRouting] instance.
 */
class RetailIdentityChangePasswordRouter(
    private val appRouting: AppRouting,
) : ChangePasswordRouter {

    override fun onCompleted() {
        appRouting.getNavController().popBackStack()
    }
}
