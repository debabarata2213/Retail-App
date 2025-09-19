package com.backbase.modelbank.businessbankingapp.journey.routing

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.android.app.notifications.NotificationRoutingStrategy
import com.backbase.android.core.utils.BBLogger
import com.backbase.mobilenotifications.core.model.Routing
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.notifications.ConversationViewStrategyBusiness
import com.backbase.modelbank.businessbankingapp.notifications.RoutingDestination
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.verify
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

internal class ConversationViewStrategyTest {

    private val navController: NavController = mockk()

    private val testScope = TestScope()

    private val appRouting: AppRouting = mockk<AppRouting>().apply {
        every { getNavController() } returns navController
    }

    private val strategy: NotificationRoutingStrategy = ConversationViewStrategyBusiness(appRouting,testScope)

    @Before
    fun setup() {
        mockkStatic(BBLogger::class).apply {
            every { BBLogger.warning(any(), any()) } just Runs
        }
    }

    @Test
    fun `should navigate to MessagesJourney when not already in backstack`()= runTest {
        // Arrange
        val notificationRoutingData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.CONVERSATION_VIEW.whereTo,
                data = mapOf("id" to "12345")
            )
        )

        every { navController.navigate(any(), any<Bundle>()) } just Runs
        every { navController.currentDestination?.id } returns 61

        // Act
        strategy.route(notificationRoutingData)
        testScope.testScheduler.advanceUntilIdle()

        // Assert
        verify(exactly = 1) {
            navController.navigate(
                R.id.action_to_messagesJourney,
                any<Bundle>()
            )
        }
    }

    @Test
    fun `should not navigate when destination is already in backstack`() {
        // Arrange
        val notificationRoutingData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.CONVERSATION_VIEW.whereTo,
                data = mapOf("id" to "12345")
            )
        )

        every { navController.currentDestination?.id } returns R.id.messagesJourney

        // Act
        strategy.route(notificationRoutingData)

        // Assert
        verify(exactly = 0) { navController.navigate(any<Int>(), any<Bundle>()) }
    }
}
