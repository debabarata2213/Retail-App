package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object IdentityTermsAndConditionsScreen : Screen<IdentityTermsAndConditionsScreen>() {
    private val titleView = KView { withId(R.id.authenticationJourney_termsAndConditionsScreen_titleView) }
    private val checkbox = KView { withId(R.id.authenticationJourney_termsAndConditionsScreen_checkbox) }
    private val submitBtn = KButton { withId(R.id.authenticationJourney_termsAndConditionsScreen_submitButton) }

    fun screenIsVisible() {
        titleView {
            isDisplayed()
        }
    }

    fun tapAcceptTermsAndConditionsCheckbox() {
        checkbox {
            click()
        }
    }

    fun tapSubmitButton() {
        submitBtn {
            click()
        }
    }
}