/*
 * Created by Backbase R&D B.V. on 28/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.pushnotifications.routing

import androidx.core.os.bundleOf
import com.backbase.android.app.AppRouting
import com.backbase.android.app.COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.android.app.notifications.NotificationRoutingStrategy
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.AuthenticationConfiguration
import com.backbase.android.identity.journey.authentication.AuthenticationJourney
import com.backbase.android.identity.journey.oob_authentication.OutOfBandAuthenticationHelper
import com.backbase.android.identity.journey.oob_authentication.OutOfBandAuthenticationUserData
import com.backbase.android.identity.journey.oob_transaction.OutOfBandTransactionSigningHelper
import com.backbase.android.identity.journey.oob_transaction.OutOfBandTransactionSigningUserData
import com.backbase.modelbank.retailbankingapp.R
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
internal class OOBAuthenticationViewStrategy(
    private val appRouting: AppRouting,
    private val authenticationConfiguration: AuthenticationConfiguration,
) : NotificationRoutingStrategy {

    override val isLoginRequired: Boolean
        get() = false

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val routing = notificationRoutingData.routing
        val confirmationId = routing?.data?.get(KEY_CONFIRMATION_ID).toString()
        val acrValues = routing?.data?.get(KEY_ACR_VALUES).toString()
        val secret = routing?.data?.get(KEY_SECRET).toString()

        val context = appRouting.getNavController().context
        if (authenticationConfiguration.useSingleActivityApproach.resolve(context)) {
            val bundle = bundleOf(
                AuthenticationJourney.LAUNCH_ACTION_OOB_AUTH to OutOfBandAuthenticationUserData(
                    confirmationId,
                    acrValues,
                    secret
                )
            )
            appRouting.getNavController().navigate(R.id.action_global_authenticationJourney_withPopBack, bundle)
        } else {
            try {
                OutOfBandAuthenticationHelper.startOutOfBandAuthentication(
                    confirmationId, acrValues, secret
                )
            } catch (e: Exception) {
                BBLogger.error("OOBAuthenticationViewStrategy", e)
            }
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
    private val appRouting: AppRouting,
    private val authenticationConfiguration: AuthenticationConfiguration,
    private val coroutineScope: CoroutineScope = getKoin().get(qualifier = COMMON_MAIN_COROUTINE_SCOPE_QUALIFIER),
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val routing = notificationRoutingData.routing
        val confirmationId = routing?.data?.get(KEY_CONFIRMATION_ID).toString()
        val acrValues = routing?.data?.get(KEY_ACR_VALUES).toString()

        val context = appRouting.getNavController().context
        if (authenticationConfiguration.useSingleActivityApproach.resolve(context)) {
            val bundle = bundleOf(
                AuthenticationJourney.LAUNCH_ACTION_OOB_TS to OutOfBandTransactionSigningUserData(
                    confirmationId,
                    acrValues,
                    true
                )
            )
            appRouting.getNavController()
                .navigate(R.id.action_global_authenticationJourney_withPopBack, bundle)
        } else {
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
}
