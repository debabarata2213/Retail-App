package com.backbase.modelbank.businessbankingapp.tests.authentication

import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.BORY_COFFEE_SA
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.identity.identityWelcomeBackPasscodeScreen
import com.backbase.android.uitest.screen.identity.identityWelcomeBackScreen
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import org.junit.Before
import org.junit.Test

class LoginFlowTest : BaseTest() {

    @Before
    fun setup() {
        authorize()
    }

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
    fun givenAppLaunched_WhenUserEntersCredentials_ThenUserLogsIn_loggedInScreenIsDisplayed() {
        bottomHub {
            bottomHubIsDisplayed()
        }
    }

    @Test
    fun givenAppLaunched_WhenUserIsRegisteredAndEntersPasscode_ThenUserLogsIn() = run {
        logout()

        step("Welcome back screen") {
            identityWelcomeBackScreen {
                loginWithPasscode()
            }
        }

        step("Login with passcode Screen") {
            identityWelcomeBackPasscodeScreen {
                enterPasscode(PASSCODE)
            }
        }

        application(appInitializationRule) {
            chooseServiceAgreement(BORY_COFFEE_SA)
        }

        step("Checks if the user is logged in") {
            bottomHub {
                bottomHubIsDisplayed()
            }
        }
    }
}
