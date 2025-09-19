/*
 * Created by Backbase R&D B.V. on 27/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.pushnotifications.routing

internal const val WHERE_TO_CONVERSATION_VIEW = "conversation-view"
internal const val WHERE_TO_IDENTITY_ACTION_OOB_TS_VIEW = "ts-view"
internal const val WHERE_TO_IDENTITY_ACTION_OOB_AUTH_VIEW = "oob-view"
internal const val WHERE_TO_TRANSACTION_VIEW = "transaction-view"
internal const val WHERE_TO_ARRANGEMENT_VIEW = "arrangement-view"
internal const val WHERE_TO_UNKNOWN_VIEW = "unknown-view"

internal const val WHERE_TO_CARDS_VIEW = "cards-view"
internal const val WHERE_TO_POCKETS_VIEW = "pockets-view"
internal const val WHERE_TO_FINANCIAL_INSIGHTS_VIEW = "financial-insights-view"
internal const val WHERE_TO_PAYMENT_VIEW = "payment-view"
internal const val WHERE_TO_INVESTMENT_VIEW = "investment-view"
internal const val WHERE_TO_ACCOUNTS_VIEW = "accounts-view"

enum class RoutingDestination(val whereTo: String) {
    ARRANGEMENT_VIEW(WHERE_TO_ARRANGEMENT_VIEW),
    CARDS_VIEW(WHERE_TO_CARDS_VIEW),
    CONVERSATION_VIEW(WHERE_TO_CONVERSATION_VIEW),
    FINANCIAL_INSIGHTS_VIEW(WHERE_TO_FINANCIAL_INSIGHTS_VIEW),
    IDENTITY_ACTION_OOB_AUTH_VIEW(WHERE_TO_IDENTITY_ACTION_OOB_AUTH_VIEW),
    IDENTITY_ACTION_OOB_TS_VIEW(WHERE_TO_IDENTITY_ACTION_OOB_TS_VIEW),
    POCKETS_VIEW(WHERE_TO_POCKETS_VIEW),
    TRANSACTION_VIEW(WHERE_TO_TRANSACTION_VIEW),
    PAYMENT_VIEW(WHERE_TO_PAYMENT_VIEW),
    INVESTMENT_VIEW(WHERE_TO_INVESTMENT_VIEW),
    ACCOUNTS_VIEW(WHERE_TO_ACCOUNTS_VIEW),
    UNKNOWN_VIEW(WHERE_TO_UNKNOWN_VIEW),
}

fun String.toRoutingDestination(): RoutingDestination {
    return RoutingDestination.entries.find { it.whereTo == this }
        ?: throw IllegalArgumentException("Unknown routing destination: $this")
}

fun getRoutingDestinationsNotRequireLogin(): List<String> =
    listOf(
        RoutingDestination.IDENTITY_ACTION_OOB_AUTH_VIEW,
        RoutingDestination.IDENTITY_ACTION_OOB_TS_VIEW
    ).map { it.whereTo }
