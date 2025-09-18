package com.backbase.modelbank.businessbankingapp.tests.authentication.mobile_login.log_in_with_username_and_password

import com.backbase.android.uitest.screen.TestData.User
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.identity.identityAuthenticationRobot
import com.backbase.android.uitest.screen.overlays.OverlaysScreen
import com.backbase.android.uitest.screen.service_agreements.ServiceAgreementSelectorScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.BusinessActivity
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Authentication")
@TestMapping(
    journey = "Authentication",
    feature = "Mobile login",
    subfeature = "Log in with username and password"
)
class LogInWithUsernameAndPassword: BaseTest() {

    @Before
    fun setUp() = run {
        step("Lunch app") {
            application(appInitializationRule) {
                launch<BusinessActivity>()
            }
        }
    }

    @Test
    fun logInWithUsernameAndPasswordUniversal() = run {
        val user = getUserDetails(User.DUAL_APPROVAL_USER_2_UN)

        step("Log in with username and password") {
            identityAuthenticationRobot {
                authenticate(user.username, user.password, user.passcode)
            }
            ServiceAgreementSelectorScreen {
                isScreenDisplayed()
                selectOrWaitForServiceAgreementSelection(user.serviceAgreement)
            }
            OverlaysScreen {
                tapDismissBtnIfDisplayed()
            }
        }
        step("Validate user is logged in") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
    }

    @Test
    fun logInWithUsernameAndPasswordUsa() = run {
        val user = getUserDetails(User.DUAL_APPROVAL_USER_2_USA)

        step("Log in with username and password") {
            identityAuthenticationRobot {
                authenticate(user.username, user.password, user.passcode)
            }
            ServiceAgreementSelectorScreen {
                isScreenDisplayed()
                selectOrWaitForServiceAgreementSelection(user.serviceAgreement)
            }
            OverlaysScreen {
                tapDismissBtnIfDisplayed()
            }
        }
        step("Validate user is logged in") {
            DashboardScreen {
                validateDashboardScreenIsDisplayed()
            }
        }
    }
}