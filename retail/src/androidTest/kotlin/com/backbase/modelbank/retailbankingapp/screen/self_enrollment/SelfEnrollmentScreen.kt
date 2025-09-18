package com.backbase.modelbank.retailbankingapp.screen.self_enrollment

import com.backbase.android.identity.journey.self_enrollment.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object SelfEnrollmentScreen : Screen<SelfEnrollmentScreen>() {

    private val newToBackbaseBtn = KButton { withId(R.id.selfEnrollmentJourney_selfEnrollmentScreen_newButton) }
    private val loginBtn = KButton { withId(R.id.selfEnrollmentJourney_selfEnrollmentScreen_login) }
    private val signUpButton = KButton { withId(R.id.selfEnrollmentJourney_selfEnrollmentScreen_signup) }

    fun openOnboardingFlow() {
        newToBackbaseBtn.click()
    }

    fun login() {
        loginBtn.isDisplayed()
        loginBtn.click()
    }

    fun tapOnRegisterButton() {
        signUpButton.click()
    }
}