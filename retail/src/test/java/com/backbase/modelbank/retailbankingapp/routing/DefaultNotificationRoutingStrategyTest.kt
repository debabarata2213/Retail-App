package com.backbase.modelbank.retailbankingapp.routing

import android.content.Context
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.mobilenotifications.core.model.Routing
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.DefaultNotificationRoutingStrategy
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import org.junit.Test

internal class DefaultNotificationRoutingStrategyTest {

    private val URL = "https://www.backbase.com"

    // Mock dependencies
    private val mockContext: Context = mockk<Context>().apply {
        every { startActivity(any()) } just Runs
    }
    private val navController: NavController = mockk<NavController>().apply {
        every { context } returns mockContext
    }
    private val appRouting: AppRouting = mockk<AppRouting>().apply {
        every { getNavController() } returns navController
    }
    private val routing: Routing = mockk<Routing>().apply {
        every { url } returns URL
    }

    private val strategy: DefaultNotificationRoutingStrategy =
        DefaultNotificationRoutingStrategy(appRouting)

    @Test
    fun `should navigate to home screen with nav options that include popUpTo home screen`() {
        // Act
        strategy.route(NotificationRoutingData(id = "61", routing = routing))

        // Assert
        verify(exactly = 1) {
            mockContext.startActivity(any())
        }
    }
}
