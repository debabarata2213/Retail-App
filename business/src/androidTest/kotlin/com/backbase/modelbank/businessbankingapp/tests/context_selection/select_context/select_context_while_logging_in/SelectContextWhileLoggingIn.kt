package com.backbase.modelbank.businessbankingapp.tests.context_selection.select_context.select_context_while_logging_in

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

@Tag("Context Selection")
@TestMapping(
    journey = "Context Selection",
    feature = "Select Context",
    subfeature = "Select context while logging in"
)
class SelectContextWhileLoggingIn: BaseTest() {

    @Before
    fun setUp() = run {
        step("Lunch app") {
            application(appInitializationRule) {
                launch<BusinessActivity>()
            }
        }
    }

    @Test
    fun selectContextWhileLoggingInWhenUserHasMoreThanOneWorkspace() = run {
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
    fun selectContextWhileLoggingInWhenUserHasOneWorkspace() = run {
        val user = getUserDetails(User.DUAL_APPROVAL_USER_1_UN)

        step("Log in with username and password") {
            identityAuthenticationRobot {
                authenticate(user.username, user.password, user.passcode)
            }
            ServiceAgreementSelectorScreen {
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