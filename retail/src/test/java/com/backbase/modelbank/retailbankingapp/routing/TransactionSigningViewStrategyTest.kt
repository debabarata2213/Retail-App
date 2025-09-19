package com.backbase.modelbank.retailbankingapp.routing

import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.android.app.notifications.NotificationRoutingStrategy
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.AuthenticationConfiguration
import com.backbase.android.identity.journey.oob_transaction.OutOfBandTransactionSigningHelper
import com.backbase.mobilenotifications.core.model.Routing
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.KEY_ACR_VALUES
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.KEY_CONFIRMATION_ID
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.RoutingDestination
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.TransactionSigningViewStrategy
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.mockkStatic
import io.mockk.verify
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class TransactionSigningViewStrategyTest {
    private val appRouting: AppRouting = mockk(relaxed = true)
    private val authConfiguration: AuthenticationConfiguration = mockk(relaxed = true)

    private val testCoroutineScope = CoroutineScope(Dispatchers.Unconfined)

    private val strategy: NotificationRoutingStrategy =
        TransactionSigningViewStrategy(appRouting, authConfiguration, testCoroutineScope)

    @Before
    fun setup() {
        mockkObject(OutOfBandTransactionSigningHelper)
        every { appRouting.getNavController().context } returns mockk(relaxed = true)
        every { authConfiguration.useSingleActivityApproach.resolve(any()) } returns false
        mockkStatic(BBLogger::class)
    }

    @Test
    fun `route - should call OutOfBandTransactionSigningHelper with correct parameters`() = runTest {
        // Arrange
        val confirmationId = "confirmationId"
        val acrValues = "acrValues"
        val notificationData = NotificationRoutingData(
            id = "123",
            routing = Routing(
                whereTo = RoutingDestination.IDENTITY_ACTION_OOB_TS_VIEW.whereTo,
                data = mapOf(
                    KEY_CONFIRMATION_ID to confirmationId,
                    KEY_ACR_VALUES to acrValues
                )
            )
        )
        coEvery {
            OutOfBandTransactionSigningHelper.resolveOutOfBandTransaction(
                confirmationId,
                acrValues
            )
        } just Runs

        // Act
        strategy.route(notificationData)

        // Assert
        coVerify {
            OutOfBandTransactionSigningHelper.resolveOutOfBandTransaction(
                confirmationId,
                acrValues
            )
        }
    }

    @Test
    fun `route - should log error if exception is thrown`() = runTest {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "123", routing = Routing(
                whereTo = RoutingDestination.IDENTITY_ACTION_OOB_TS_VIEW.whereTo,
                data = mapOf(
                    KEY_CONFIRMATION_ID to "confirmationId",
                    KEY_ACR_VALUES to "acrValues"
                )
            )
        )
        val expectedError = RuntimeException("Test exception")
        coEvery {
            OutOfBandTransactionSigningHelper.resolveOutOfBandTransaction(
                any(),
                any()
            )
        } throws expectedError

        // Act
        strategy.route(notificationData)

        // Assert
        verify { BBLogger.error("TransactionSigningViewStrategy", expectedError) }
    }

    @Test
    fun `route - should handle missing data in routing`() = runTest {
        // Arrange
        val notificationData = NotificationRoutingData(
            id = "123",
            routing = Routing(
                whereTo = RoutingDestination.IDENTITY_ACTION_OOB_TS_VIEW.whereTo,
                data = emptyMap()
            )
        )

        // Act
        strategy.route(notificationData)

        // Assert
        coVerify {
            OutOfBandTransactionSigningHelper.resolveOutOfBandTransaction(
                "null",
                "null"
            )
        }
    }
}
