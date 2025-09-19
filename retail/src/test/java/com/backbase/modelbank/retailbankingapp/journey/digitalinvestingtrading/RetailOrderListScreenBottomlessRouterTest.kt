package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.wealth.journey.digitalinvesting.routing.DefaultDigitalInvestingOrderListRouter
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner

@RunWith(RobolectricTestRunner::class)
internal class RetailOrderListScreenBottomlessRouterTest {

    @Test
    fun `verify the Order List Screen navigates up with app routing`() {
        val navController = mockk<NavController>().apply {
            every { navigateUp() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val router = RetailOrderListScreenBottomlessRouter(
            appRouter = appRouting,
            delegate = DefaultDigitalInvestingOrderListRouter(navController)
        )

        router.onNavigateUp()

        verify {
            navController.navigateUp()
        }
    }
}