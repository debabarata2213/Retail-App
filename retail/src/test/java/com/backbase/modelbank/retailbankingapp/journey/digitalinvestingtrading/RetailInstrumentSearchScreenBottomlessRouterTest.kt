package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingInstrumentSearchRouter
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class RetailInstrumentSearchScreenBottomlessRouterTest {

    @Test
    fun `verify the Search screen Screen navigates up`() {
        val navController = mockk<NavController>().apply {
            every { navigateUp() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val router = RetailInstrumentSearchScreenBottomlessRouter(
            appRouter = appRouting,
            delegate = DefaultDigitalInvestingInstrumentSearchRouter(navController)
        )

        router.onNavigateUp()

        verify {
            navController.navigateUp()
        }
    }
}