package com.backbase.modelbank.retailbankingapp.journey.movemoney

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.payments.upcoming.UpcomingPaymentsDetailsToActivityNavigationAction
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import io.mockk.confirmVerified
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class RetailUpcomingPaymentDetailsToActivityNavigationActionTest {

    @Test
    fun navigate_withPaymentJourneyArguments() {
        val navController = mockk<NavController> {
            every { popBackStack() } returns true
        }
        val appRouting: AppRouting = RetailAppRouter().apply {
            bind(navController)
        }

        val action: UpcomingPaymentsDetailsToActivityNavigationAction =
            RetailUpcomingPaymentDetailsToActivityNavigationAction(appRouting)
        action.navigate(TEST_PAYMENT)

        verify {
            navController.popBackStack()
        }

        confirmVerified(navController)
    }
}
