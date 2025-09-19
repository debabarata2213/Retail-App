package com.backbase.modelbank.retailbankingapp.tests.user_self_service.user_profile

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.moremenu.AvatarScreen
import com.backbase.android.uitest.screen.settings.SettingsScreen
import com.backbase.android.uitest.screen.userprofile.CurrentPasswordScreen
import com.backbase.android.uitest.screen.userprofile.NewPasswordScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import org.junit.After
import org.junit.Before
import org.junit.Test

class ChangePasswordFlowTests : IdentityBaseTest() {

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

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun givenMoreMenuLaunched_whenChangePasswordTapped_displaysChangePasswordFlow() = run {
        SettingsScreen {
            openChangePassword()
        }
        CurrentPasswordScreen {
            typeCurrentPassword(userCredentials.password)
            continueFlow()
        }
        NewPasswordScreen {
            typeNewPassword("Pass1234!")
            continueFlow()
        }
        SettingsScreen {
            openChangePassword()
        }
        CurrentPasswordScreen {
            typeCurrentPassword("Pass1234!")
            continueFlow()
        }
        NewPasswordScreen {
            typeNewPassword(userCredentials.password)
            continueFlow()
        }
        SettingsScreen {
            hasChangePassword()
        }
    }
}