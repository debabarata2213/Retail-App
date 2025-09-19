/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.identity

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.identity.journey.authentication.R
import com.backbase.android.uitest.screen.common.clickOnViewWithId

fun identityForgotCredentialsInputRequiredScreen(
    func: IdentityForgotCredentialsInputRequiredScreenRobot.() -> Unit
) = IdentityForgotCredentialsInputRequiredScreenRobot().apply {
    func()
}

class IdentityForgotCredentialsInputRequiredScreenRobot {
    fun enterInputRequiredValue(value: String) {
        onView(withId(R.id.item_inputRequiredScreen_editText))
            .perform(ViewActions.typeText(value))
    }

    fun continueFlow() {
        clickOnViewWithId(R.id.authenticationJourney_inputRequiredScreen_submitButton)
    }
}