/*
 * Created by Backbase R&D B.V. on 12/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab

import com.backbase.android.retail.journey.payments.PaymentJourneyArguments
import com.backbase.android.retail.journey.payments.form.model.PaymentData
import com.backbase.android.retail.journey.payments.model.Amount
import com.backbase.android.retail.journey.payments.model.PaymentParty

/**
 * Provides [PaymentJourneyArguments] with [PaymentJourneyArguments.fromPartyIsSelectable] set to `true`
 * and [PaymentJourneyArguments.paymentData] [PaymentData.toParty] set to the provided [PaymentParty].
 */
internal object ToPaymentPartyProvider : PaymentArgProvider {

    override fun provide(paymentParty: PaymentParty, minAmount: Amount?): PaymentJourneyArguments =
        PaymentJourneyArguments {
            toPartyIsSelectable = false
            paymentData = PaymentData(toParty = paymentParty, amount = minAmount)
        }
}

/**
 * Provides [PaymentJourneyArguments] with [PaymentJourneyArguments.fromPartyIsSelectable] set to `false`
 * and [PaymentJourneyArguments.paymentData] [PaymentData.fromParty] set to the provided [PaymentParty].
 */
internal object FromPaymentPartyProvider : PaymentArgProvider {

    override fun provide(paymentParty: PaymentParty, minAmount: Amount?): PaymentJourneyArguments =
        PaymentJourneyArguments {
            fromPartyIsSelectable = false
            paymentData = PaymentData(fromParty = paymentParty, amount = null)
        }
}

/**
 * Provides [PaymentJourneyArguments] for loan Payments with [PaymentJourneyArguments.fromPartyIsSelectable] set to `true`
 * and [PaymentJourneyArguments.paymentData] [PaymentData.toParty] set to the provided [PaymentParty].
 */
internal object ToLoanPaymentPartyProvider : PaymentArgProvider {

    override fun provide(paymentParty: PaymentParty, minAmount: Amount?): PaymentJourneyArguments =
        PaymentJourneyArguments {
            toPartyIsSelectable = false
            paymentData = PaymentData(toParty = paymentParty, amount = minAmount)
        }
}

/**
 * Provides [PaymentJourneyArguments] for loan Payments with [PaymentJourneyArguments.fromPartyIsSelectable] set to `false`
 * and [PaymentJourneyArguments.paymentData] [PaymentData.fromParty] set to the provided [PaymentParty].
 */
internal object FromLoanPaymentPartyProvider : PaymentArgProvider {

    override fun provide(paymentParty: PaymentParty, minAmount: Amount?): PaymentJourneyArguments =
        PaymentJourneyArguments {
            fromPartyIsSelectable = false
            paymentData = PaymentData(fromParty = paymentParty, amount = minAmount)
        }
}
