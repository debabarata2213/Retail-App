/*
* Created by Backbase R&D B.V. on 12/09/2024.
*/
package com.backbase.modelbank.businessbankingapp.journey.moremenu

import com.backbase.modelbank.businessbankingapp.R
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.deferredresources.DeferredText
import org.koin.java.KoinJavaComponent

internal fun getBiometricsTitle(): DeferredText {
    val authUseCase: AuthenticationUseCase by KoinJavaComponent.inject(AuthenticationUseCase::class.java)

    val isBiometricsRegistered = isBiometricsRegistered(authUseCase)
    return if (isBiometricsRegistered)
        DeferredText.Resource(R.string.bb_more_menu_item_title_biometrics_enabled)
    else
        DeferredText.Resource(R.string.bb_more_menu_item_title_enable_biometrics)
}

internal fun getBiometricsSubtitle(): DeferredText? {
    val authUseCase: AuthenticationUseCase by KoinJavaComponent.inject(AuthenticationUseCase::class.java)

    val isBiometricsRegistered = isBiometricsRegistered(authUseCase)
    return if (isBiometricsRegistered)
        null
    else
        DeferredText.Resource(R.string.bb_more_menu_item_subtitle_enable_biometrics)
}

internal fun isBiometricsRegistered(
    authenticationUseCase: AuthenticationUseCase?
): Boolean {
    return authenticationUseCase?.isBiometricRegistered() == true
}