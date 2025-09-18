package com.backbase.modelbank.retailbankingapp.tests.authentication

import com.backbase.android.flow.testing.ui.waitForUiThread
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.IdentityWelcomeBackPasscodeScreen
import com.backbase.android.uitest.screen.identity.IdentityWelcomeBackScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.moremenu.AvatarScreen
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import org.junit.After
import org.junit.Test
import java.util.concurrent.TimeUnit

class WelcomeBackScreenFlowTest : IdentityBaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    private fun logout() {
        TopBar {
            clickOnAvatar()
        }
        AvatarScreen {
            clickLogoutButton()
        }
    }

    private fun logInFromWelcomeBackScreen() {
        IdentityWelcomeBackScreen {
            loginWithPasscode()
        }

        IdentityWelcomeBackPasscodeScreen {
            enterPasscode(userCredentials.passcode)
        }

        waitForUiThread(3000,TimeUnit.MILLISECONDS)

        MainBottomMenuScreen {
            screenIsDisplayed()
        }
    }

    @Test
    fun givenAppLaunched_whenLoggedOut_ableToLogInFromWelcomeBackScreen() {
        run {
            logout()

            logInFromWelcomeBackScreen()
        }
    }
}