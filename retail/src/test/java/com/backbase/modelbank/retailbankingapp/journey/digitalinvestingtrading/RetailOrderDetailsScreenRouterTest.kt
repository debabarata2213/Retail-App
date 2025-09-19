package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingOrderDetailsScreenRouter
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class RetailOrderDetailsScreenRouterTest {

    @Test
    fun `verify the Order Details Screen navigates up`() {
        val navController = mockk<NavController>().apply {
            every { navigateUp() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val router = RetailOrderDetailsScreenRouter(
            appRouter = appRouting,
            delegate = DefaultDigitalInvestingOrderDetailsScreenRouter(navController)
        )

        router.onOrderDetailsNavigateUp()

        verify {
            navController.navigateUp()
        }
    }
}