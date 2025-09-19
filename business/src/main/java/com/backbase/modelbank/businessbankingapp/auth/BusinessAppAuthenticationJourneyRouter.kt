package com.backbase.modelbank.businessbankingapp.auth

import android.os.Bundle
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.identity.journey.authentication.navigation.AuthenticationJourneyRouter

class BusinessAppAuthenticationJourneyRouter(private val appRouting: AppRouting
) : AuthenticationJourneyRouter{
    override fun launchAuthJourney(bundle: Bundle) {
        appRouting.getNavController().navigate(R.id.action_global_authenticationJourney_withPopBack, bundle)
    }

}