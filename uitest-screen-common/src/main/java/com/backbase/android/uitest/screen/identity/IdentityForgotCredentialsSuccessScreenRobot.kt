/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.isDisplayedWithId

fun identityForgotCredentialsSuccessScreen(
    func: IdentityForgotCredentialsSuccessScreenRobot.() -> Unit
) = IdentityForgotCredentialsSuccessScreenRobot().apply {
    func()
}

class IdentityForgotCredentialsSuccessScreenRobot {
    fun screenIsDisplayed() {
        isDisplayedWithId(
            viewId = R.id.authenticationJourney_forgotUsernameConfirmationScreen_titleView,
            viewDisplayTimeout = 200
        )
    }

    fun continueFlow() {
        clickOnViewWithId(R.id.authenticationJourney_forgotUsernameConfirmationScreen_confirmButton)
    }
}
