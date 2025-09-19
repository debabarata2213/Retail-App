/*
 * Created by Backbase R&D B.V. on 12/07/2024.
 */
package com.backbase.modelbank.retailbankingapp.pushnotifications.routing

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
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.identity.journey.authentication.AuthenticationConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsInstanceId
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourney
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsJourneyLegalEntityArgs
import com.backbase.android.retail.journey.cardsmanagement.CardsManagementJourney
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreen
import com.backbase.android.retail.journey.cardsmanagement.details.CardDetailsScreenArgs
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsInstanceId
import com.backbase.android.retail.journey.financialinsights.FinancialInsightsJourney
import com.backbase.android.retail.journey.pockets.PocketsJourney
import com.backbase.android.retail.journey.pockets.PocketsJourneyArguments
import com.backbase.engagementchannels.messages.MessagesJourney
import com.backbase.engagementchannels.messages.conversation.ConversationScreenArgs
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.ACCOUNTS_AND_TRANSACTIONS_INSTANCE_ID
import com.backbase.modelbank.retailbankingapp.journey.banner.carousel.BannerPocketsQualifiers.POCKETS_BANNER_INSTANCE_ID
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.BANNERS_CAROUSEL_ACCOUNTS
import com.backbase.modelbank.retailbankingapp.journey.dashboard.DashboardAccountsAndTransactionsQualifiers.BANNERS_CAROUSEL_INSIGHTS
import com.backbase.modelbank.retailbankingapp.journey.households.targetLegalEntityIdentifier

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
internal class RetailPushNotificationRouter(
    private val appRouting: AppRouting,
    private val appStateProvider: PushNotificationsAppStateProvider,
    private val notificationStore: NotificationStore,
    private val authenticationConfiguration: AuthenticationConfiguration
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

    /**
     * Selects the appropriate routing strategy based on the notification's destination.
     *
     * This method inspects the `whereTo` field in the notification's routing data and returns
     * the corresponding strategy that handles navigation for that destination.
     *
     * @param notificationData The data associated with the incoming notification.
     * @return The selected [NotificationRoutingStrategy] based on the routing destination.
     */
    override fun selectRoutingStrategy(notificationData: NotificationRoutingData): NotificationRoutingStrategy {
        return when (notificationData.routing?.whereTo?.toRoutingDestination()) {
            RoutingDestination.ARRANGEMENT_VIEW, RoutingDestination.TRANSACTION_VIEW -> {
                AccountsAndTransactionsStrategy(appRouting)
            }

            RoutingDestination.CARDS_VIEW -> CardsViewStrategy(appRouting)

            RoutingDestination.INVESTMENT_VIEW -> InvestingTradingViewStrategy(appRouting)

            RoutingDestination.ACCOUNTS_VIEW -> AccountsViewStrategy(appRouting)

            RoutingDestination.CONVERSATION_VIEW -> ConversationViewStrategy(appRouting)

            RoutingDestination.FINANCIAL_INSIGHTS_VIEW -> FinancialInsightsViewStrategy(
                appRouting
            )

            RoutingDestination.IDENTITY_ACTION_OOB_AUTH_VIEW -> OOBAuthenticationViewStrategy(appRouting, authenticationConfiguration)

            RoutingDestination.IDENTITY_ACTION_OOB_TS_VIEW -> TransactionSigningViewStrategy(appRouting, authenticationConfiguration)

            RoutingDestination.POCKETS_VIEW -> PocketsViewStrategy(appRouting)

            else -> DefaultNotificationRoutingStrategy(appRouting)
        }
    }
}

internal class DefaultNotificationRoutingStrategy(
    private val appRouting: AppRouting
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        notificationRoutingData.routing?.url?.let { url ->
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }
            appRouting.getNavController().context.startActivity(intent)
        }
    }
}

internal class AccountsAndTransactionsStrategy(
    private val appRouting: AppRouting,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()
        val routing = notificationRoutingData.routing

        if (!checkIfTheDestinationAlreadyInBackStack(
                navController,
                R.id.accountsAndTransactionsJourney
            )
        ) {
            navController.navigate(
                R.id.action_to_accountsAndTransactionsJourney,
                bundleOf(
                    AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                        id = routing?.data?.get("id") as String
                        destination = routing.whereTo
                    },
                    AccountsAndTransactionsJourney.INSTANCE_ID to ACCOUNTS_AND_TRANSACTIONS_INSTANCE_ID
                )
            )
        } else
            BBLogger.warning(
                "AccountsAndTransactionsStrategy",
                "Accounts and Transactions journey is already in display to the user."
            )
    }
}

internal class CardsViewStrategy(
    private val appRouting: AppRouting,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()

        if (!checkIfTheDestinationAlreadyInBackStack(navController, R.id.cardsJourney)) {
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
                    putParcelable(CardsManagementJourney.LEGAL_ENTITY_ARGS, CardsJourneyLegalEntityArgs {
                        this.cardHolderLegalEntityId = targetLegalEntityIdentifier()
                    })
                }
            )
        } else
            BBLogger.warning(
                "CardsViewStrategy",
                "Cards journey is already in display to the user."
            )
    }
}

internal class InvestingTradingViewStrategy(
    private val appRouting: AppRouting,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()
        val routing = notificationRoutingData.routing

        if (!checkIfTheDestinationAlreadyInBackStack(navController, R.id.digitalInvestingTradingJourney)) {
            navController.navigate(
                R.id.action_to_digitalInvestingTradingJourney
            )

        } else
            BBLogger.warning(
                "InvestingTradingViewStrategy",
                "DigitalInvestingTrading journey is already in display to the user."
            )
    }
}

internal class AccountsViewStrategy(
    private val appRouting: AppRouting,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()
        val routing = notificationRoutingData.routing

        if (!checkIfTheDestinationAlreadyInBackStack(
                navController,
                R.id.accountsAndTransactionsJourney
            )
        ) {
            val instanceId = AccountsAndTransactionsInstanceId.Custom(BANNERS_CAROUSEL_ACCOUNTS)
            val detailsArgs = routing?.data?.get("id") as? String
            val bundle = if (detailsArgs != null) {
                bundleOf(
                    AccountsAndTransactionsJourney.DETAILS_SCREEN_ARGS to AccountsAndTransactionsJourneyArgs {
                        id = detailsArgs
                        destination = routing.whereTo
                    },
                    AccountsAndTransactionsJourney.INSTANCE_ID to instanceId
                )
            } else {
                bundleOf(
                    AccountsAndTransactionsJourney.INSTANCE_ID to instanceId
                )
            }
            navController.navigate(
                R.id.action_to_accountsAndTransactionsJourney,
                bundle
            )
        } else
            BBLogger.warning(
                "AccountsAndTransactionsStrategy",
                "Accounts and Transactions journey is already in display to the user."
            )
    }
}

internal class ConversationViewStrategy(
    private val appRouting: AppRouting,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()
        val routing = notificationRoutingData.routing

        if (!checkIfTheDestinationAlreadyInBackStack(navController, R.id.messagesJourney)) {
            navController.navigate(
                R.id.action_to_messagesJourney,
                bundleOf(
                    MessagesJourney.CONVERSATION_SCREEN_ARGS to ConversationScreenArgs {
                        id = routing?.data?.get("id") as String
                    }
                )
            )
        } else
            BBLogger.warning(
                "ConversationViewStrategy",
                "Messages journey is already in display to the user."
            )
    }
}

internal class FinancialInsightsViewStrategy(
    private val appRouting: AppRouting,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()

        if (!checkIfTheDestinationAlreadyInBackStack(
                navController,
                R.id.financialInsightsJourney
            )
        ) {
            navController.navigate(
                R.id.action_to_financialInsightsJourney,
                bundleOf(
                    FinancialInsightsJourney.INSTANCE_ID to FinancialInsightsInstanceId.Custom(
                        BANNERS_CAROUSEL_INSIGHTS
                    )
                )
            )
        } else {
            BBLogger.warning(
                "FinancialInsightsViewStrategy",
                "Financial Insights journey is already in display to the user."
            )
        }
    }
}

internal class PocketsViewStrategy(
    private val appRouting: AppRouting,
) : NotificationRoutingStrategy {

    override fun route(notificationRoutingData: NotificationRoutingData) {
        val navController = appRouting.getNavController()

        if (!checkIfTheDestinationAlreadyInBackStack(
                navController,
                R.id.pocketsJourney
            )
        ) {
            navController.navigate(
                R.id.action_to_pocketsJourney,
                bundleOf(
                    PocketsJourney.INSTANCE_ID to POCKETS_BANNER_INSTANCE_ID,
                    PocketsJourney.START_DESTINATION_ARGS to PocketsJourneyArguments {
                    }
                )
            )
        } else {
            BBLogger.warning(
                "PocketsViewStrategy",
                "Pockets journey is already in display to the user."
            )
        }
    }
}

internal fun checkIfTheDestinationAlreadyInBackStack(
    navController: NavController,
    destinationId: Int
): Boolean {
    val currentDestinationId = navController.currentDestination?.id ?: 0
    return currentDestinationId == destinationId
}
