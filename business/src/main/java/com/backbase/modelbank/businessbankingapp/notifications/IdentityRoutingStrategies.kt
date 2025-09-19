/*
 * Created by Backbase R&D B.V. on 28/09/2024.
 */
package com.backbase.modelbank.businessbankingapp.notifications

import com.backbase.android.app.COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.android.app.notifications.NotificationRoutingStrategy
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.oob_authentication.OutOfBandAuthenticationHelper
import com.backbase.android.identity.journey.oob_transaction.OutOfBandTransactionSigningHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.koin.java.KoinJavaComponent.getKoin

internal const val KEY_CONFIRMATION_ID = "confirmationId"
internal const val KEY_ACR_VALUES = "acrValues"
internal const val KEY_SECRET = "secret"

/**
 * A [NotificationRoutingStrategy] for handling out-of-band (OOB) authentication notifications.
 *
 * This strategy extracts the necessary data from the [NotificationRoutingData] and initiates the
 * OOB authentication flow using the [OutOfBandAuthenticationHelper].
 */
internal class OOBAuthenticationViewStrategy : NotificationRoutingStrategy {

    override val isLoginRequired: Boolean
        get() = false

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val routing = notificationRoutingData.routing
        try {
            OutOfBandAuthenticationHelper.startOutOfBandAuthentication(
                routing?.data?.get(KEY_CONFIRMATION_ID).toString(),
                routing?.data?.get(KEY_ACR_VALUES).toString(),
                routing?.data?.get(KEY_SECRET).toString()
            )
        } catch (e: Exception) {
            BBLogger.error("OOBAuthenticationViewStrategy", e)
        }
    }
}

/**
 * A [NotificationRoutingStrategy] for handling transaction signing notifications.
 *
 * This strategy extracts the necessary data from the [NotificationRoutingData] and initiates the
 * transaction signing flow using the [OutOfBandTransactionSigningHelper].
 *
 * The signing process is executed within a coroutine launched using the provided [CoroutineScope].
 *
 * @param coroutineScope The [CoroutineScope] used to launch the transaction signing operation.
 * Defaults to the common main coroutine scope provided by Koin.
 */
internal class TransactionSigningViewStrategy(
    private val coroutineScope: CoroutineScope = getKoin().get(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER),
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val routing = notificationRoutingData.routing

        coroutineScope.launch {
            try {
                OutOfBandTransactionSigningHelper.resolveOutOfBandTransaction(
                    routing?.data?.get(KEY_CONFIRMATION_ID).toString(),
                    routing?.data?.get(KEY_ACR_VALUES).toString()
                )
            } catch (e: Exception) {
                BBLogger.error("TransactionSigningViewStrategy", e)
            }
        }
    }
}
