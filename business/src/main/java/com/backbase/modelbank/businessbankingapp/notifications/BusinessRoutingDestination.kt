/*
 * Created by Backbase R&D B.V. on 27/09/2024.
 */
package com.backbase.modelbank.businessbankingapp.notifications

internal const val WHERE_TO_IDENTITY_ACTION_OOB_TS_VIEW = "ts-view"
internal const val WHERE_TO_IDENTITY_ACTION_OOB_AUTH_VIEW = "oob-view"
internal const val WHERE_TO_UNKNOWN_VIEW = "unknown-view"

internal const val WHERE_TO_CARDS_VIEW = "cards-view"
internal const val WHERE_TO_CONVERSATION_VIEW = "conversation-view"
internal const val WHERE_TO_PAYMENT_APPROVE_VIEW = "payment-approve-view"
internal const val WHERE_TO_PAYMENT_VIEW = "payment-view"
internal const val WHERE_TO_BATCH_APPROVE_VIEW = "batch-approve-view"
internal const val WHERE_TO_BATCH_VIEW = "batch-view"

enum class RoutingDestination(val whereTo: String) {
    IDENTITY_ACTION_OOB_AUTH_VIEW(WHERE_TO_IDENTITY_ACTION_OOB_AUTH_VIEW),
    IDENTITY_ACTION_OOB_TS_VIEW(WHERE_TO_IDENTITY_ACTION_OOB_TS_VIEW),
    CARDS_VIEW(WHERE_TO_CARDS_VIEW),
    CONVERSATION_VIEW(WHERE_TO_CONVERSATION_VIEW),
    PAYMENT_APPROVE_VIEW(WHERE_TO_PAYMENT_APPROVE_VIEW),
    PAYMENT_VIEW(WHERE_TO_PAYMENT_VIEW),
    BATCH_APPROVE_VIEW(WHERE_TO_BATCH_APPROVE_VIEW),
    BATCH_VIEW(WHERE_TO_BATCH_VIEW),
    UNKNOWN_VIEW(WHERE_TO_UNKNOWN_VIEW),
}

fun String.toRoutingDestination(): RoutingDestination {
    return RoutingDestination.entries.find { it.whereTo == this }
        ?: RoutingDestination.UNKNOWN_VIEW
}

fun getRoutingDestinationsNotRequireLogin(): List<String> =
    listOf(
        RoutingDestination.IDENTITY_ACTION_OOB_AUTH_VIEW,
        RoutingDestination.IDENTITY_ACTION_OOB_TS_VIEW
    ).map { it.whereTo }
