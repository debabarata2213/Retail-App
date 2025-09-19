/*
 * Created by Backbase R&D B.V. on 01/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.appointments

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.appointments.appointmentsscreen.AppointmentsScreenNavigationUpAction

/**
 * Implementation of [AppointmentsScreenNavigationUpAction] that navigates up in the navigation stack.
 *
 * @property appRouting The [AppRouting] instance used for navigation.
 */
internal class AppointmentsScreenNavigationUpActionImpl(
    private val appRouting: AppRouting,
) : AppointmentsScreenNavigationUpAction {

    override fun onNavigateUp() {
        appRouting.getNavController().popBackStack()
    }
}
