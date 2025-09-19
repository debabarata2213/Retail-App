/*
* Created by Backbase R&D B.V. on 12/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.notifications

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.core.os.bundleOf
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationRoutingData
import com.backbase.android.app.notifications.NotificationRoutingStrategy
import com.backbase.android.app.notifications.NotificationStore
import com.backbase.android.app.notifications.PushNotificationsAppStateProvider
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreen
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenArgs
import com.backbase.engagementchannels.messages.MessagesJourney
import com.backbase.engagementchannels.messages.conversation.ConversationScreenArgs
import com.backbase.mobilenotifications.core.model.Routing
import com.backbase.modelbank.businessbankingapp.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * A router responsible for handling push notifications and navigating to the appropriate screen
 * based on the notification data and the user's login status.
 *
 * This class routes notifications using specific strategies that define how each type of notification
 * should be handled. If a notification requires login but the user is not logged in, it stores the
 * notification for later processing.
 *
 * @property appRouting The application's routing mechanism responsible for handling navigation.
 * @property appStateProvider Provides the login status.
 * @property notificationStore A store that holds notifications that require login until the user logs in.
 */
internal class BusinessPushNotificationRouter(
    private val appRouting: AppRouting,
    private val appStateProvider: PushNotificationsAppStateProvider,
    private val notificationStore: NotificationStore,
    private val coroutineScope: CoroutineScope = CoroutineScope(Dispatchers.Main)
) : NotificationRouter {

    /**
     * Routes the incoming notification based on the selected strategy.
     *
     * This method determines the appropriate strategy for handling the notification. If the selected
     * strategy requires the user to be logged in and the user is not logged in, the notification is stored
     * for later processing. Otherwise, it immediately routes the notification.
     *
     * @param notificationData The data associated with the incoming notification.
     */
    override fun routeNotification(notificationData: NotificationRoutingData) {
        val strategy = selectRoutingStrategy(notificationData)

        if (strategy.isLoginRequired && !appStateProvider.canDisplayInApp()) {
            notificationStore.storeNotification(notificationData) // Store for later when user logs in
        } else {
            strategy.route(notificationData) // Route immediately if no login is needed
        }
    }

    override fun selectRoutingStrategy(notificationData: NotificationRoutingData): NotificationRoutingStrategy {
        return when (notificationData.routing?.whereTo?.toRoutingDestination()) {
            RoutingDestination.IDENTITY_ACTION_OOB_AUTH_VIEW -> OOBAuthenticationViewStrategy()
            RoutingDestination.IDENTITY_ACTION_OOB_TS_VIEW -> TransactionSigningViewStrategy()
            RoutingDestination.BATCH_APPROVE_VIEW, RoutingDestination.BATCH_VIEW -> BatchDetailsViewStrategyBusiness(appRouting, coroutineScope)
            RoutingDestination.PAYMENT_APPROVE_VIEW,RoutingDestination.PAYMENT_VIEW -> PaymentDetailsViewStrategyBusiness(appRouting, coroutineScope)
            RoutingDestination.CARDS_VIEW -> CardsViewStrategyBusiness(appRouting, coroutineScope)
            RoutingDestination.CONVERSATION_VIEW -> ConversationViewStrategyBusiness(appRouting, coroutineScope)

            else -> DefaultNotificationRoutingStrategy(
                notificationData.routing,
                appRouting.getNavController()
            )
        }
    }
}

// Concrete strategy for navigating to the default home screen
internal class DefaultNotificationRoutingStrategy(
    private val routing: Routing?,
    private val navController: NavController
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        routing?.url?.takeIf { it.isNotEmpty() }?.let { url ->
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            navController.context.startActivity(intent)
        }
    }
}

internal class ConversationViewStrategyBusiness(
    private val appRouting: AppRouting,
    private val coroutineScope: CoroutineScope,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()
        val routing = notificationRoutingData.routing

        if (!checkIfTheDestinationAlreadyInBackStack(navController, R.id.messagesJourney)) {
            coroutineScope.launch {
                navController.navigate(
                    R.id.action_to_messagesJourney,
                    bundleOf(
                        MessagesJourney.CONVERSATION_SCREEN_ARGS to ConversationScreenArgs {
                            id = routing?.data?.get("id") as String
                        }
                    )
                )
            }
        }
    }
}

internal class CardsViewStrategyBusiness(
    private val appRouting: AppRouting,
    private val coroutineScope: CoroutineScope,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()

        if (!checkIfTheDestinationAlreadyInBackStack(navController, R.id.cards)) {
            coroutineScope.launch {
                navController.navigate(
                    R.id.action_to_cardsJourney,
                    Bundle().apply {
                        putBundle(
                            CardsManagementJourney.START_DESTINATION_ARGS,
                            CardDetailsScreen.getArgs(CardDetailsScreenArgs {
                                isHeaderExpandable = false
                                isAppBarForcedVisible = true
                            })
                        )
                        putParcelable(
                            CardsManagementJourney.INNER_DESTINATION_ARGS,
                            CardsJourneyArgs {
                                destinationScreen =
                                    com.backbase.android.retail.journey.cardsmanagement.R.id.cardsManagementJourney_destination_cardDetails
                            }
                        )
                    }
                )
            }
        }
    }
}

internal class BatchDetailsViewStrategyBusiness(
    private val appRouting: AppRouting,
    private val coroutineScope: CoroutineScope,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()
        val routing = notificationRoutingData.routing
        val batchId = routing?.data?.get("id") as String
        coroutineScope.launch {
            navController.navigate(
                R.id.action_global_batchDetailsFlow, bundleOf("batch_order_id" to batchId)
            )
        }
    }
}

internal class PaymentDetailsViewStrategyBusiness(
    private val appRouting: AppRouting,
    private val coroutineScope: CoroutineScope,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()
        val routing = notificationRoutingData.routing
        val orderId = routing?.data?.get("id") as String
        coroutineScope.launch {
            navController.navigate(
                R.id.action_global_paymentDetailsJourney,
                bundleOf("payment_order_id" to orderId)
            )
        }
    }
}

private fun checkIfTheDestinationAlreadyInBackStack(
    navController: NavController,
    destinationId: Int
): Boolean {
    val currentDestinationId = navController.currentDestination?.id ?: 0
    return currentDestinationId == destinationId
}
