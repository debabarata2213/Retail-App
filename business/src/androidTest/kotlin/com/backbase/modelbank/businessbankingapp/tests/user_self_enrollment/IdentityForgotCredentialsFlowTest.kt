/*
 * Created by Backbase R&D B.V. on 09/08/2024.
 */
package com.backbase.modelbank.businessbankingapp.tests.user_self_enrollment

import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.BusinessActivity
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.VALID_EMAIL_ADDRESS
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.identityForgotCredentialsInputRequiredScreen
import com.backbase.android.uitest.screen.identity.identityForgotCredentialsScreen
import com.backbase.android.uitest.screen.identity.identityForgotCredentialsSuccessScreen
import com.backbase.android.uitest.screen.identity.identityPasscodeScreen
import com.backbase.android.uitest.screen.identity.identityUsernameScreen
import com.backbase.android.uitest.screen.identity.identityWelcomeBackScreen
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import org.junit.Test

class IdentityForgotCredentialsFlowTest : BaseTest() {

    private fun logout() {
        HeaderTab {
            tapOnAvatar()
        }

        moreMenuScreen {
            swipeToBottom()
            tapLogoutButton(R.string.bb_more_menu_item_title_logout)
            confirmLogout(R.string.bb_more_menu_dialog_button_logout)
        }
    }

    @Test
    fun givenAppLaunched_WhenUserIsNotRegistered_ForgotUsernameOptionTappedAndEmailAddressIsProvided_ThenEmailIsReceived() =
        run {
            application(appInitializationRule) {
                launch<BusinessActivity>()
            }
            identityUsernameScreen {
                checkScreenIsVisible()
            }
            step("Forgot Username for unregistered user") {
                test_ForgotUsername()
            }
        }

    @Test
    fun givenAppLaunched_WhenUserIsRegistered_ForgotUsernameOptionTappedAndEmailAddressIsProvided_ThenEmailIsReceived() =
        run {
            authorize()
            logout()
            identityWelcomeBackScreen {
                loginWithPasscode()
            }
            identityPasscodeScreen {
                tapOnForgotPasscodeButton()
            }
            step("Forgot Username for registered user") {
                test_ForgotUsername()
            }
        }

    private fun test_ForgotUsername() {
        identityUsernameScreen {
            tapOnForgotCredentialsButton()
        }
        identityForgotCredentialsScreen {
            tapOnForgotUsernameOption()
        }
        identityForgotCredentialsInputRequiredScreen {
            enterInputRequiredValue(VALID_EMAIL_ADDRESS)
            continueFlow()
        }
        identityForgotCredentialsSuccessScreen {
            screenIsDisplayed()
            continueFlow()
        }
        identityUsernameScreen {
            checkScreenIsVisible()
        }
    }
}
