package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab

import com.backbase.android.retail.journey.payments.PaymentJourneyArguments
import com.backbase.android.retail.journey.payments.form.model.PaymentData
import com.backbase.android.retail.journey.payments.model.Amount
import com.backbase.android.retail.journey.payments.model.PaymentParty
import com.backbase.android.retail.journey.payments.model.PaymentPartyType
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.TestObjects
import com.google.common.truth.Truth.assertThat
import org.junit.Test
import java.math.BigDecimal

class PaymentArgsProvidersTest {

    @Test
    fun `given PaymentArgsProvider loan recipient payment party provider when party is retrieved return expected PaymentJourneyArguments`() {
        val expectedPaymentParty = PaymentParty(
            id = TestObjects.ID,
            name = TestObjects.NAME,
            identifications = emptyList(),
            availableFunds = TestObjects.AVAILABLE_FUNDS,
            paymentPartyType = PaymentPartyType.Loan,
            currencyCode = TestObjects.CURRENCY,
        )

        val expectedMinAmount = Amount(BigDecimal.TEN, "USD")

        with(
            ToLoanPaymentPartyProvider.provide(
                expectedPaymentParty, expectedMinAmount
            )
        ) {
            assertThat(this).isEqualTo(PaymentJourneyArguments {
                toPartyIsSelectable = false
                paymentData =
                    PaymentData(toParty = expectedPaymentParty, amount = expectedMinAmount)
            })
        }
    }

    @Test
    fun `given PaymentArgsProvider loan counterparty payment party provider when party is retrieved return expected PaymentJourneyArguments`() {
        val expectedPaymentParty = PaymentParty(
            id = TestObjects.ID,
            name = TestObjects.NAME,
            identifications = emptyList(),
            availableFunds = TestObjects.AVAILABLE_FUNDS,
            paymentPartyType = PaymentPartyType.Loan,
            currencyCode = TestObjects.CURRENCY,
        )

        val expectedMinAmount = Amount(BigDecimal.TEN, "USD")

        with(
            FromLoanPaymentPartyProvider.provide(
                expectedPaymentParty, expectedMinAmount
            )
        ) {
            assertThat(this).isEqualTo(PaymentJourneyArguments {
                fromPartyIsSelectable = false
                paymentData =
                    PaymentData(fromParty = expectedPaymentParty, amount = expectedMinAmount)
            })
        }
    }

    @Test
    fun `given PaymentArgsProvider payments counterparty payment party provider when party is retrieved return expected PaymentJourneyArguments`() {
        val expectedPaymentParty = PaymentParty(
            id = TestObjects.ID,
            name = TestObjects.NAME,
            identifications = emptyList(),
            availableFunds = TestObjects.AVAILABLE_FUNDS,
            paymentPartyType = PaymentPartyType.Loan,
            currencyCode = TestObjects.CURRENCY,
        )

        val expectedMinAmount = null

        with(
            FromPaymentPartyProvider.provide(
                expectedPaymentParty, expectedMinAmount
            )
        ) {
            assertThat(this).isEqualTo(PaymentJourneyArguments {
                fromPartyIsSelectable = false
                paymentData =
                    PaymentData(fromParty = expectedPaymentParty, amount = expectedMinAmount)
            })
        }
    }

    @Test
    fun `given PaymentArgsProvider payments recipient payment party provider when party is retrieved return expected PaymentJourneyArguments`() {
        val expectedPaymentParty = PaymentParty(
            id = TestObjects.ID,
            name = TestObjects.NAME,
            identifications = emptyList(),
            availableFunds = TestObjects.AVAILABLE_FUNDS,
            paymentPartyType = PaymentPartyType.Loan,
            currencyCode = TestObjects.CURRENCY,
        )

        val expectedMinAmount = null

        with(
            ToPaymentPartyProvider.provide(
                expectedPaymentParty, expectedMinAmount
            )
        ) {
            assertThat(this).isEqualTo(PaymentJourneyArguments {
                toPartyIsSelectable = false
                paymentData =
                    PaymentData(toParty = expectedPaymentParty, amount = expectedMinAmount)
            })
        }
    }
}
