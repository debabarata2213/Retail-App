package com.backbase.modelbank.retailbankingapp.tests.user_self_service.manage_security

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.identity.AuthenticationEnrollmentCompleteScreen
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.moremenu.AvatarScreen
import com.backbase.android.uitest.screen.settings.SettingsScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import com.backbase.modelbank.retailbankingapp.tests.common.pressSystemNavigationBackButton
import org.junit.After
import org.junit.Before
import org.junit.Test

class ChangePasscodeFlowTest : IdentityBaseTest() {

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Before
    fun setUp() {
        application(appInitializationRule) {
            TopBar {
                clickOnAvatar()
            }
            AvatarScreen {
                openProfileAndSecurity()
            }
        }
    }

    @Test
    fun givenPasscodeSet_canChangePasscode_andLogin() {
        launchChangePasscode()

        changePasscode()

        pressSystemNavigationBackButton()

        authenticateWithNewPasscode()
    }

    private fun launchChangePasscode() {
        SettingsScreen {
            openChangePasscode()
        }
    }

    private fun changePasscode() {
        IdentityPasscodeScreen {
            enterPasscode(userCredentials.passcode)
            enterPasscode(tempPasscode)
            confirmPasscode(tempPasscode)
        }

        AuthenticationEnrollmentCompleteScreen {
            confirm()
        }
    }

    private fun authenticateWithNewPasscode() {
        AvatarScreen {
            clickLogoutButton()
        }
    }

    companion object {
        const val tempPasscode = "96321"
    }
}