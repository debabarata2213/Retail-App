package com.backbase.modelbank.retailbankingapp.tests.user_self_service.manage_security.enable_biometrics

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.moremenu.AvatarScreen
import com.backbase.android.uitest.screen.settings.SettingsScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.authentication.common.IdentityBaseTest
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import org.junit.After
import org.junit.Before
import org.junit.Test

class BiometricToggleFlowTests : IdentityBaseTest() {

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
    fun givenMoreMenuLaunched_whenUseBiometricToggleInMoreMenuEnabled_displaysBiometricToggle() = run {
        SettingsScreen {
            hasBiometricToggle()
        }
    }
}