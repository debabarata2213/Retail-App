package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingPositionListRouter
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class RetailPositionListScreenBottomlessTestRouter {

    @Test
    fun `verify the Holdings (Positions) List Screen navigates up`() {
        val navController = mockk<NavController>().apply {
            every { navigateUp() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val router = RetailPositionListScreenBottomlessRouter(
            appRouter = appRouting,
            delegate = DefaultDigitalInvestingPositionListRouter(navController)
        )

        router.onNavigateUp()

        verify {
            navController.navigateUp()
        }
    }
}