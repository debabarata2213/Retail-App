package com.backbase.modelbank.retailbankingapp.routing

import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.AuthenticationConfiguration
import com.backbase.android.identity.journey.oob_authentication.OutOfBandAuthenticationHelper
import com.backbase.mobilenotifications.core.model.Routing
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.KEY_ACR_VALUES
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.KEY_CONFIRMATION_ID
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.KEY_SECRET
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.OOBAuthenticationViewStrategy
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.RoutingDestination
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.mockkStatic
import io.mockk.verify
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

class OOBAuthenticationViewStrategyTest {
    private val appRouting: AppRouting = mockk(relaxed = true)
    private val authConfiguration: AuthenticationConfiguration = mockk(relaxed = true)

    private val strategy = OOBAuthenticationViewStrategy(appRouting, authConfiguration)

    @Before
    fun setup() {
        mockkObject(OutOfBandAuthenticationHelper)
        mockkStatic(BBLogger::class)
        every { appRouting.getNavController().context } returns mockk(relaxed = true)
        every { authConfiguration.useSingleActivityApproach.resolve(any()) } returns false
        every { BBLogger.error(any(), any<Throwable>()) } just Runs
    }

    @Test
    fun `route - should call OutOfBandAuthenticationHelper with correct parameters`() {
        // Arrange
        val confirmationId = "confirmationId"
        val acrValues = "acrValues"
        val secret = "secret"
        val notificationData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.IDENTITY_ACTION_OOB_AUTH_VIEW.whereTo,
                data = mapOf(
                    KEY_CONFIRMATION_ID to confirmationId,
                    KEY_ACR_VALUES to acrValues,
                    KEY_SECRET to secret
                )
            )
        )
        every {
            OutOfBandAuthenticationHelper.startOutOfBandAuthentication(
                confirmationId,
                acrValues,
                secret
            )
        } just Runs

        // Act
        strategy.route(notificationData)

        // Assert
        verify {
            OutOfBandAuthenticationHelper.startOutOfBandAuthentication(
                confirmationId,
                acrValues,
                secret
            )
        }
    }

    @Test
    fun `route - should log error if exception is thrown`() {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.IDENTITY_ACTION_OOB_AUTH_VIEW.whereTo,
                data = mapOf(
                    KEY_CONFIRMATION_ID to "confirmationId",
                    KEY_ACR_VALUES to "acrValues",
                    KEY_SECRET to "secret"
                )
            )
        )
        val expectedError = RuntimeException("Test exception")
        every {
            OutOfBandAuthenticationHelper.startOutOfBandAuthentication(
                any(),
                any(),
                any()
            )
        } throws expectedError

        // Act
        strategy.route(notificationData)

        // Assert
        verify { BBLogger.error("OOBAuthenticationViewStrategy", expectedError) }
    }

    @Test
    fun `route - should handle missing data in routing`() {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.IDENTITY_ACTION_OOB_AUTH_VIEW.whereTo,
                data = emptyMap()
            )
        )

        // Act
        strategy.route(notificationData)

        // Assert
        verify {
            OutOfBandAuthenticationHelper.startOutOfBandAuthentication(
                "null",
                "null",
                "null"
            )
        }
    }

    @Test
    fun `route - should handle null routing`() {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "61",
            routing = null // Routing is null here
        )

        // Act
        strategy.route(notificationData)

        // Assert
        verify {
            OutOfBandAuthenticationHelper.startOutOfBandAuthentication(
                "null",
                "null",
                "null"
            )
        }
    }

    @Test
    fun `route - should handle null values in routing data`() {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "61",
            routing = Routing(
                whereTo = RoutingDestination.IDENTITY_ACTION_OOB_AUTH_VIEW.whereTo,
                data = mapOf(
                    KEY_CONFIRMATION_ID to null,
                    KEY_ACR_VALUES to null,
                    KEY_SECRET to null
                )
            )
        )

        // Act
        strategy.route(notificationData)

        // Assert
        verify {
            OutOfBandAuthenticationHelper.startOutOfBandAuthentication(
                "null",
                "null",
                "null"
            )
        }
    }

    @Test
    fun `isLoginRequired should be false`() {
        // Assert
        assertFalse(strategy.isLoginRequired)
    }
}
