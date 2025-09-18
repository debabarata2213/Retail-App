package com.backbase.modelbank.retailbankingapp.auth

import com.backbase.android.app.AppRouting
import com.backbase.android.identity.journey.authentication.routing.api.ChangePasscodeRouter

/**
 * The router that is called when the user has successfully changed their passcode.
 *
 * @property appRouting The [AppRouting] instance.
 */
internal class RetailIdentityChangePasscodeRouter(
    private val appRouting: AppRouting,
) : ChangePasscodeRouter {

    override fun onCompleted() {
        appRouting.getNavController().popBackStack()
    }
}
