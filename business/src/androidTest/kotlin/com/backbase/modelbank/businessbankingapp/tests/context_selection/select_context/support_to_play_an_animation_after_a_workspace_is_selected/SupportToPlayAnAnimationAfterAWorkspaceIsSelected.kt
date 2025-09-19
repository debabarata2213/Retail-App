package com.backbase.modelbank.businessbankingapp.tests.context_selection.select_context.support_to_play_an_animation_after_a_workspace_is_selected

import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import com.backbase.android.uitest.screen.TestData.User
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.identity.identityAuthenticationRobot
import com.backbase.android.uitest.screen.overlays.OverlaysScreen
import com.backbase.android.uitest.screen.service_agreements.ServiceAgreementSelectorScreen
import com.backbase.modelbank.businessbankingapp.BusinessActivity
import org.junit.Before
import org.junit.Test

@Tag("Context Selection")
@TestMapping(
    journey = "Context Selection",
    feature = "Select Context",
    subfeature = "Support to play an animation after a Workspace is selected"
)
class SupportToPlayAnAnimationAfterAWorkspaceIsSelected: BaseTest() {

     @Before
    fun setUp() = run {
        step("Lunch app") {
            application(appInitializationRule) {
                launch<BusinessActivity>()
            }
        }
    }

    @Test
    fun supportToPlayAnAnimationAfterAWorkspaceIsSelected() = run {
        val user = getUserDetails(User.DUAL_APPROVAL_USER_2_UN)

        step("Log in with username and password") {
            identityAuthenticationRobot {
                authenticate(user.username, user.password, user.passcode)
            }
        }
        step("Select workspace and check if animation is displayed") {
            ServiceAgreementSelectorScreen {
                isScreenDisplayed()
                selectOrWaitForServiceAgreementSelection(user.serviceAgreement)
                hasLottieAnimation()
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