package com.backbase.modelbank.retailbankingapp.journey.selfenrollment

import android.content.Intent
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.journey.flowselector.FlowSelectorDependenciesScope.Companion.FLOW_SELECTOR_REQUEST_CODE
import com.backbase.android.flow.selector.ui.FlowSelectorActivity
import com.backbase.android.identity.journey.self_enrollment.routers.main_screen.SelfEnrollmentSignupRouter

/**
 * Implementation of the [SelfEnrollmentSignupRouter] interface, responsible for handling
 * the user action of clicking the "Sign Up" button during self-enrollment. This router
 * triggers the navigation flow to start the `FlowSelectorActivity`, which is designed
 * to handle user onboarding or other related flows.
 *
 * The class interacts with the global [AppRouting] interface to manage activity launching
 * and navigation. When the "Sign Up" action is triggered, it initiates an activity for a result,
 * allowing for future processing based on the outcome of the `FlowSelectorActivity`.
 *
 * @property appRouting The shared routing interface used to manage navigation and activity
 *                      launches within the application. Provides necessary context for
 *                      launching activities.
 *
 * @see FlowSelectorActivity
 */
internal class SelfEnrollmentSignUpRouterImpl(
    private val appRouting: AppRouting,
) : SelfEnrollmentSignupRouter {

    override fun onSignupClicked() {
        val intent = Intent(appRouting.getNavController().context, FlowSelectorActivity::class.java)
        appRouting.launchActivityForResult(FLOW_SELECTOR_REQUEST_CODE, intent)
    }
}
