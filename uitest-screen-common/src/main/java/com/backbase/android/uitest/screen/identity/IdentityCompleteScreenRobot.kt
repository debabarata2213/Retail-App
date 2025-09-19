/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.android.uitest.screen.identity

import com.backbase.android.identity.journey.authentication.R
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import com.backbase.android.uitest.screen.common.waitForView
import java.util.concurrent.TimeUnit

inline fun identityCompleteScreen(
    func: IdentityCompleteScreenRobot.() -> Unit
) = IdentityCompleteScreenRobot().apply {
    func()
}

class IdentityCompleteScreenRobot {

    fun waitForDisplay() {
        waitForView(
            R.id.authenticationJourney_flowCompleteScreen_container,
            screenDisplayTimeout,
            TimeUnit.SECONDS
        )
    }

    private companion object {
        const val screenDisplayTimeout = 5 // in seconds
    }

    fun tapContinueButton() {
        waitForView(
            R.id.authenticationJourney_flowCompleteScreen_confirmButton,
            screenDisplayTimeout,
            TimeUnit.SECONDS
        )
        clickOnViewWithId(R.id.authenticationJourney_flowCompleteScreen_confirmButton)
    }

}