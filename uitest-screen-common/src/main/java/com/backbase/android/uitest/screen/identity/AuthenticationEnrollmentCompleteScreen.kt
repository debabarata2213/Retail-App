package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object AuthenticationEnrollmentCompleteScreen: Screen<AuthenticationEnrollmentCompleteScreen>() {

    private val confirmBtn = KButton { withId(R.id.authenticationJourney_flowCompleteScreen_confirmButton) }

    fun confirm() {
        confirmBtn.click()
    }
}