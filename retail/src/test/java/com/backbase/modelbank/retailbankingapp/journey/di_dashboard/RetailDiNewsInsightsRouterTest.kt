package com.backbase.modelbank.retailbankingapp.journey.di_dashboard

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.diDashboard.routing.DefaultDiNewsInsightsScreenRouter
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.confirmVerified
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

class RetailDiNewsInsightsRouterTest {

    @Test
    fun `verify navigates back to the previous screen when the up button is clicked`() {
        val navController = mockk<NavController> {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val router = RetailDiNewsInsightsRouter(
            appRouter = appRouting,
            delegate = DefaultDiNewsInsightsScreenRouter(navController, null),
        )

        router.onNavigateUp()

        verify {
            navController.popBackStack()
        }
        confirmVerified(navController)
    }
}