/*
 * Created by Backbase R&D B.V. on 02/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.selfenrollment

import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.android.identity.journey.self_enrollment.routers.main_screen.MainScreenExistingAccountRouter

/**
 * A [MainScreenExistingAccountRouter] for the self-enrollment flow.
 *
 * This class handles navigation when the "Login" option is clicked on the main screen
 * during self-enrollment.
 *
 * It uses the [AppRouting] to navigate to the authentication.
 *
 * @property appRouting The [AppRouting] instance used to access the navigation controller.
 */
internal class SelfEnrollmentExistingAccountRouter(
    private val appRouting: AppRouting,
) : MainScreenExistingAccountRouter {

    override fun onExistingAccountClicked() {
        appRouting.getNavController().navigate(R.id.action_selfEnrollment_to_authentication)
    }
}
