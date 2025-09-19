package com.backbase.modelbank.retailbankingapp.auth

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.android.identity.journey.authentication.navigation.AuthenticationJourneyRouter
import com.backbase.modelbank.retailbankingapp.R

class RetailAppAuthenticationJourneyRouter(private val appRouting: AppRouting
) : AuthenticationJourneyRouter{
    override fun launchAuthJourney(bundle: Bundle) {
        appRouting.getNavController().navigate(R.id.action_global_authenticationJourney_withPopBack, bundle)
    }

}