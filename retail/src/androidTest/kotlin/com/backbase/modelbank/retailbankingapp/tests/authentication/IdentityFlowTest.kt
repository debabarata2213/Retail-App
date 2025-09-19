package com.backbase.modelbank.retailbankingapp.tests.authentication

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.IdentityForgotCredentialsInputRequiredScreen
import com.backbase.android.uitest.screen.identity.IdentityForgotCredentialsScreen
import com.backbase.android.uitest.screen.identity.IdentityForgotCredentialsSuccessScreen
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.identity.IdentityRegisterScreen
import com.backbase.android.uitest.screen.identity.IdentityWelcomeBackScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.moremenu.AvatarScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import org.junit.After
import org.junit.Test

class IdentityFlowTest : IdentityBaseTest() {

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

    private fun navigateToForgotCredentialsScreen() {
        IdentityWelcomeBackScreen {
            loginWithPasscode()
        }

        IdentityPasscodeScreen {
            tapOnForgotPasscodeButton()
        }

        IdentityRegisterScreen {
            tapOnForgotCredentialsButton()
        }
    }

    @Test
    fun givenAppLaunched_WhenUserEntersCredentials_ThenUserLogsIn_loggedInScreenIsDisplayed() =
        run {
            step("Check if authentication successful") {
                MainBottomMenuScreen {
                    screenIsDisplayed()
                }
            }
        }

    @Test
    fun givenAppLaunched_WhenForgotCredentialsAndForgotUsernameTapped_ThenForgotCredentialsFlowIsDisplayedAndCompletable() =
        run {
            logout()

            navigateToForgotCredentialsScreen()

            IdentityForgotCredentialsScreen {
                tapOnForgotUsernameOption()
            }

            IdentityForgotCredentialsInputRequiredScreen {
                enterInputRequiredValue(VALID_EMAIL_ADDRESS)
                continueFlow()
            }

            IdentityForgotCredentialsSuccessScreen {
                screenIsDisplayed()
                continueFlow()
            }

            IdentityRegisterScreen {
                screenIsVisible()
            }
        }

    companion object {
        const val VALID_EMAIL_ADDRESS = "testEmail@test.com"
    }
}
