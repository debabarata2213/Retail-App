package com.backbase.modelbank.retailbankingapp.journey.selfenrollment

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import com.backbase.android.identity.journey.self_enrollment.routers.main_screen.MainScreenExistingAccountRouter
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class SelfEnrollmentExistingAccountRouterTest {

    @Test
    fun `onExistingAccountClicked should navigate to authentication`() {
        val navController = mockk<NavController>(relaxed = true) {
            every { navigate(R.id.action_selfEnrollment_to_authentication) } just Runs
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val router: MainScreenExistingAccountRouter =
            SelfEnrollmentExistingAccountRouter(appRouting)
        router.onExistingAccountClicked()

        verify(exactly = 1) { navController.navigate(R.id.action_selfEnrollment_to_authentication) }
    }
}