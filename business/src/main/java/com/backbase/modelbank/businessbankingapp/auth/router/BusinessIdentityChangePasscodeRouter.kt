/*
* Created by Backbase R&D B.V. on 09/10/2024.
*/
package com.backbase.modelbank.businessbankingapp.auth.router

import com.backbase.android.app.AppRouting
import com.backbase.android.identity.journey.authentication.routing.api.ChangePasscodeRouter

internal class BusinessIdentityChangePasscodeRouter(
    private val appRouter: AppRouting,
) : ChangePasscodeRouter {

    override fun onCompleted() {
        val navController = appRouter.getNavController()
        navController.popBackStack()
    }
}