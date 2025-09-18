package com.backbase.modelbank.businessbankingapp.tests.authentication.mobile_login.log_in_with_passcode

import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.BORY_COFFEE_SA
import com.backbase.android.uitest.screen.common.IdentityAuthenticationCredentials.PASSCODE
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.identity.identityWelcomeBackPasscodeScreen
import com.backbase.android.uitest.screen.identity.identityWelcomeBackScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Authentication")
@TestMapping(
    journey = "Authentication",
    feature = "Mobile login",
    subfeature = "Log in with passcode"
)
class LogInWithPasscode: BaseTest() {

    @Before
    fun setUp() = run {
        step("Authorize user") {
            authorize()
        }
        step("Logout user") {
            logoutUser()
        }
    }

    @Test
    fun loginWithPasscode() = run {
        step("Click Login with passcode") {
            identityWelcomeBackScreen {
                loginWithPasscode()
            }
        }
        step("Login with passcode and select workspace") {
            identityWelcomeBackPasscodeScreen {
                enterPasscode(PASSCODE)
            }
            application(appInitializationRule) {
                chooseServiceAgreement(BORY_COFFEE_SA)
            }
        }
        step("Validate user is logged in") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
    }
}