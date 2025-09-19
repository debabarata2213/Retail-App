package com.backbase.modelbank.businessbankingapp.journey.routing

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.android.app.notifications.NotificationRoutingStrategy
import com.backbase.mobilenotifications.core.model.Routing
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.notifications.PaymentDetailsViewStrategyBusiness
import com.backbase.modelbank.businessbankingapp.notifications.RoutingDestination
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.Test

internal class PaymentDetailsViewStrategyBusinessTest {

    private val navController: NavController = mockk()

    private val appRouting: AppRouting = mockk<AppRouting>().apply {
        every { getNavController() } returns navController
    }
    private val testScope = TestScope()

    private val strategy: NotificationRoutingStrategy =
        PaymentDetailsViewStrategyBusiness(appRouting, testScope)

    @Test
    fun `should navigate to payment details screen when where-to is payment-approve-view`() = runTest {
        //Arrange
        val notificationRoutingData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.PAYMENT_APPROVE_VIEW.whereTo,
                data = mapOf("id" to "12345")
            )
        )

        every { navController.navigate(any(), any<Bundle>()) } just Runs

        // Act
        strategy.route(notificationRoutingData)
        testScope.testScheduler.advanceUntilIdle()

        // Verify payment details navigation
        verify(exactly = 1) {
            navController.navigate(R.id.action_global_paymentDetailsJourney, any<Bundle>())
        }
    }

    @Test
    fun `should navigate to payment details screen when where-to is payment-view`() = runTest {
        //Arrange
        val notificationRoutingData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.PAYMENT_VIEW.whereTo,
                data = mapOf("id" to "12345")
            )
        )

        every { navController.navigate(any(), any<Bundle>()) } just Runs

        // Act
        strategy.route(notificationRoutingData)
        testScope.testScheduler.advanceUntilIdle()

        // Verify payment details navigation
        verify(exactly = 1) {
            navController.navigate(R.id.action_global_paymentDetailsJourney, any<Bundle>())
        }
    }
}
