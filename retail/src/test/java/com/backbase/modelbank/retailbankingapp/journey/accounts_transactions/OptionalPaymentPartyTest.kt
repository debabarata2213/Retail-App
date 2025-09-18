package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import com.backbase.android.retail.journey.payments.model.IdentificationType
import com.backbase.android.retail.journey.payments.model.PaymentParty
import com.backbase.android.retail.journey.payments.model.PaymentPartyType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

internal class OptionalPaymentPartyTest {

    @Test
    fun `asPaymentParty when id is null then returns null`() {
        val optionalPaymentParty = OptionalPaymentParty(
            id = null,
            name = TestObjects.NAME,
            identifications = emptyList(),
            availableFunds = TestObjects.AVAILABLE_FUNDS,
            paymentPartyType = PaymentPartyType.CurrentAccount,
            currencyCode = TestObjects.CURRENCY,
        )
        assertNull(optionalPaymentParty.asPaymentParty())
    }

    @Test
    fun `asPaymentParty when name is null then returns null`() {
        val optionalPaymentParty = OptionalPaymentParty(
            id = TestObjects.ID,
            name = null,
            identifications = emptyList(),
            availableFunds = TestObjects.AVAILABLE_FUNDS,
            paymentPartyType = PaymentPartyType.CurrentAccount,
            currencyCode = TestObjects.CURRENCY,
        )
        assertNull(optionalPaymentParty.asPaymentParty())
    }

    @Test
    fun `asPaymentParty when paymentPartyType is null then returns null`() {
        val optionalPaymentParty = OptionalPaymentParty(
            id = TestObjects.ID,
            name = TestObjects.NAME,
            identifications = emptyList(),
            availableFunds = TestObjects.AVAILABLE_FUNDS,
            paymentPartyType = null,
            currencyCode = TestObjects.CURRENCY,
        )
        assertNull(optionalPaymentParty.asPaymentParty())
    }

    @Test
    fun `asPaymentParty when currencyCode is null then returns payment party`() {

        val optionalPaymentParty = OptionalPaymentParty(
            id = TestObjects.ID,
            name = TestObjects.NAME,
            identifications = emptyList(),
            availableFunds = TestObjects.AVAILABLE_FUNDS,
            paymentPartyType = PaymentPartyType.CurrentAccount,
            currencyCode = null,
        )

        val paymentParty = optionalPaymentParty.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty

        assertEquals(optionalPaymentParty.id, paymentParty.id)
        assertEquals(optionalPaymentParty.name, paymentParty.name)
        assertEquals(emptyList<IdentificationType>(), paymentParty.identifications)
        assertEquals(optionalPaymentParty.availableFunds, paymentParty.availableFunds)
        assertEquals(optionalPaymentParty.paymentPartyType, paymentParty.paymentPartyType)
        assertNull(optionalPaymentParty.currencyCode)
    }

    @Test
    fun `asPaymentParty when availableFunds is null then returns payment party`() {

        val optionalPaymentParty = OptionalPaymentParty(
            id = TestObjects.ID,
            name = TestObjects.NAME,
            identifications = emptyList(),
            availableFunds = null,
            paymentPartyType = PaymentPartyType.CurrentAccount,
            currencyCode = TestObjects.CURRENCY,
        )

        val paymentParty = optionalPaymentParty.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty

        assertEquals(optionalPaymentParty.id, paymentParty.id)
        assertEquals(optionalPaymentParty.name, paymentParty.name)
        assertNull(paymentParty.availableFunds)
        assertEquals(emptyList<IdentificationType>(), paymentParty.identifications)
        assertEquals(optionalPaymentParty.paymentPartyType, paymentParty.paymentPartyType)
        assertEquals(optionalPaymentParty.currencyCode, paymentParty.currencyCode)
    }
}