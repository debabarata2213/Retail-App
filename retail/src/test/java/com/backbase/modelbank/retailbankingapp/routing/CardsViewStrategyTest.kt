package com.backbase.modelbank.retailbankingapp.routing

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.android.app.notifications.NotificationRoutingStrategy
import com.backbase.android.core.utils.BBLogger
import com.backbase.mobilenotifications.core.model.Routing
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.households.HouseholdsContext
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.CardsViewStrategy
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.RoutingDestination
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.verify
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.koin.dsl.module
import org.koin.test.AutoCloseKoinTest
import org.koin.test.KoinTestRule

internal class CardsViewStrategyTest : AutoCloseKoinTest() {

    @get:Rule
    val koinTestRule = KoinTestRule.create {
        modules(
            listOf(
                module {
                    single {
                        HouseholdsContext("61")
                    }
                }
            )
        )
    }

    private val navController: NavController = mockk()

    private val appRouting: AppRouting = mockk<AppRouting>().apply {
        every { getNavController() } returns navController
    }

    private val strategy: NotificationRoutingStrategy = CardsViewStrategy(appRouting)

    @Before
    fun setup() {
        mockkStatic(BBLogger::class).apply {
            every { BBLogger.warning(any(), any()) } just Runs
        }
    }

    @Test
    fun `should navigate to CardsJourney when not already in backstack`() {
        // Arrange
        val notificationRoutingData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.CARDS_VIEW.whereTo,
                data = mapOf("id" to "12345")
            )
        )

        every { navController.navigate(any(), any<Bundle>()) } just Runs
        every { navController.currentDestination?.id } returns 61

        // Act
        strategy.route(notificationRoutingData)

        // Assert
        verify(exactly = 1) {
            navController.navigate(
                R.id.action_to_cardsJourney,
                any<Bundle>()
            )
        }
    }

    @Test
    fun `should not navigate and log warning when destination is already in backstack`() {
        // Arrange
        val notificationRoutingData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.CARDS_VIEW.whereTo,
                data = mapOf("id" to "12345")
            )
        )

        every { navController.currentDestination?.id } returns R.id.cardsJourney

        // Act
        strategy.route(notificationRoutingData)

        // Assert
        verify(exactly = 0) { navController.navigate(any<Int>(), any<Bundle>()) }
        verify(exactly = 1) {
            BBLogger.warning(
                "CardsViewStrategy",
                "Cards journey is already in display to the user."
            )
        }
    }
}
