/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import com.backbase.android.uitest.screen.common.clickOnViewWithId

fun identityForgotCredentialsScreen(
    func: IdentityForgotCredentialsScreenRobot.() -> Unit
) = IdentityForgotCredentialsScreenRobot().apply {
    func()
}

class IdentityForgotCredentialsScreenRobot {
    fun tapOnForgotUsernameOption() {
        clickOnViewWithId(R.id.authenticationJourney_forgotCredentialsScreen_forgotUsernameOptionView)
    }
}
