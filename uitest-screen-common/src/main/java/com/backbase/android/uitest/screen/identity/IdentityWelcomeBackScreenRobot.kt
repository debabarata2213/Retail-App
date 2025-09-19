/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.waitForView
import java.util.concurrent.TimeUnit

fun identityWelcomeBackScreen(
    func: IdentityWelcomeBackScreenRobot.() -> Unit
) = IdentityWelcomeBackScreenRobot().apply {
    func()
}

class IdentityWelcomeBackScreenRobot {

    fun waitForDisplay() {
        waitForView(
            R.id.authenticationJourney_welcomeBackScreen_titleTextView,
            screenDisplayTimeout,
            TimeUnit.SECONDS
        )
    }

    fun loginWithPasscode() {
        waitForDisplay()
        clickOnViewWithId(R.id.authenticationJourney_welcomeBackScreen_loginPasscodeButton)
    }

    private companion object {
        const val screenDisplayTimeout = 5 // in seconds
    }
}