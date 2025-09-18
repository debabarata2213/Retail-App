/*
 * Created by Backbase R&D B.V. on 12/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab

import com.backbase.android.retail.journey.payments.PaymentJourneyArguments
import com.backbase.android.retail.journey.payments.model.Amount
import com.backbase.android.retail.journey.payments.model.PaymentParty

/**
 * Provider of [PaymentJourneyArguments].
 */
internal fun interface PaymentArgProvider {

    /**
     * Provides [PaymentJourneyArguments] based on the given [paymentParty].
     *
     * @param paymentParty the payment party.
     * @param minAmount the min amount to be made. Optional.
     *
     * @return the respective [PaymentJourneyArguments].
     */
    fun provide(paymentParty: PaymentParty, minAmount: Amount?): PaymentJourneyArguments
}