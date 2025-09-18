package com.backbase.modelbank.retailbankingapp.routing

import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.android.app.notifications.NotificationRoutingStrategy
import com.backbase.android.app.notifications.NotificationStore
import com.backbase.android.app.notifications.PushNotificationsAppStateProvider
import com.backbase.mobilenotifications.core.model.Routing
import com.backbase.modelbank.retailbankingapp.RetailAppRouter
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.AccountsAndTransactionsStrategy
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.ConversationViewStrategy
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.DefaultNotificationRoutingStrategy
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.RetailPushNotificationRouter
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.RoutingDestination
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.verify
import org.junit.Before
import org.junit.Test
import kotlin.test.assertTrue

internal class RetailPushNotificationRouterTest {

    private val navController = mockk<NavController>().apply {
        every { currentDestination?.id } returns 61
        every { navigate(any<Int>(), any()) } just Runs
    }

    private val appRouting: AppRouting = RetailAppRouter().apply {
        bind(navController)
    }

    private lateinit var appStateProvider: PushNotificationsAppStateProvider

    private lateinit var notificationStore: NotificationStore

    private lateinit var notificationRouter: NotificationRouter

    @Before
    fun setup() {
        appStateProvider = mockk()
        notificationStore = mockk(relaxed = true)
        notificationRouter =
            RetailPushNotificationRouter(appRouting, appStateProvider, notificationStore, mockk())
    }

    @Test
    fun `should use AccountsAndTransactionsStrategy when whereTo is ARRANGEMENT_VIEW or TRANSACTION_VIEW`() {
        // Arrange
        val notificationData1 = NotificationRoutingData(
            id = "61",
            routing = Routing(whereTo = RoutingDestination.ARRANGEMENT_VIEW.whereTo)
        )
        val notificationData2 = NotificationRoutingData(
            id = "61",
            routing = Routing(whereTo = RoutingDestination.TRANSACTION_VIEW.whereTo)
        )

        // Act
        val strategy1 = notificationRouter.selectRoutingStrategy(notificationData1)
        val strategy2 = notificationRouter.selectRoutingStrategy(notificationData2)

        // Assert
        assertTrue(strategy1 is AccountsAndTransactionsStrategy)
        assertTrue(strategy2 is AccountsAndTransactionsStrategy)
    }

    @Test
    fun `should use ConversationViewStrategy when whereTo is CONVERSATION_VIEW`() {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "61",
            routing = Routing(RoutingDestination.CONVERSATION_VIEW.whereTo)
        )

        // Act
        val strategy = notificationRouter.selectRoutingStrategy(notificationData)

        // Assert
        assertTrue(strategy is ConversationViewStrategy)
    }

    @Test
    fun `should use DefaultNotificationRoutingStrategy when whereTo is not matched`() {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "61",
            routing = Routing(RoutingDestination.UNKNOWN_VIEW.whereTo)
        )

        // Act
        val strategy = notificationRouter.selectRoutingStrategy(notificationData)

        // Assert
        assertTrue(strategy is DefaultNotificationRoutingStrategy)
    }

    @Test
    fun `routeNotification should route immediately if login is not required and user is logged in`() {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.ARRANGEMENT_VIEW.whereTo,
                data = mapOf()
            )
        )
        val strategy = mockk<NotificationRoutingStrategy>(relaxed = true)
        every { appStateProvider.canDisplayInApp() } returns true
        every { strategy.isLoginRequired } returns false
        mockkObject(notificationRouter)
        every { notificationRouter.selectRoutingStrategy(notificationData) } returns strategy

        // Act
        notificationRouter.routeNotification(notificationData)

        // Assert
        verify(exactly = 1) { strategy.route(notificationData) }
        verify(exactly = 0) { notificationStore.storeNotification(any()) }
    }

    @Test
    fun `routeNotification should store notification if login is required and user is not logged in`() {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.ARRANGEMENT_VIEW.whereTo,
                data = mapOf()
            )
        )
        val strategy = mockk<NotificationRoutingStrategy>(relaxed = true)
        every { appStateProvider.canDisplayInApp() } returns false
        every { strategy.isLoginRequired } returns true
        mockkObject(notificationRouter)
        every { notificationRouter.selectRoutingStrategy(notificationData) } returns strategy

        // Act
        notificationRouter.routeNotification(notificationData)

        // Assert
        verify(exactly = 0) { strategy.route(any()) }
        verify(exactly = 1) { notificationStore.storeNotification(notificationData) }
    }

    @Test
    fun `routeNotification should route immediately if login is required but user is logged in`() {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.ARRANGEMENT_VIEW.whereTo,
                data = mapOf()
            )
        )
        val strategy = mockk<NotificationRoutingStrategy>(relaxed = true)
        every { appStateProvider.canDisplayInApp() } returns true
        every { strategy.isLoginRequired } returns true
        mockkObject(notificationRouter)
        every { notificationRouter.selectRoutingStrategy(notificationData) } returns strategy

        // Act
        notificationRouter.routeNotification(notificationData)

        // Assert
        verify(exactly = 1) { strategy.route(notificationData) }
        verify(exactly = 0) { notificationStore.storeNotification(any()) }
    }
}
