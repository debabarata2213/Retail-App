package com.backbase.modelbank.businessbankingapp.journey.appointments

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.appointments.appointmentsscreen.AppointmentsScreenNavigationUpAction
import com.backbase.modelbank.businessbankingapp.BusinessAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class AppointmentsScreenNavigationUpActionImplTest {

    @Test
    fun testNavigateUp() {
        val navController = mockk<NavController>(relaxed = true) {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = BusinessAppRouter().apply {
            bind(navController)
        }

        val appointmentsScreenNavigationUpAction: AppointmentsScreenNavigationUpAction =
            AppointmentsScreenNavigationUpActionImpl(appRouting)
        appointmentsScreenNavigationUpAction.onNavigateUp()

        verify { navController.popBackStack() }
    }
}