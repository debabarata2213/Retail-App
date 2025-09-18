package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import com.backbase.android.retail.journey.payments.model.Amount
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import java.math.BigDecimal

internal class OptionalAmountTest {

    private val currency = "USD"

    @Test
    fun `asAmount when minimumPayment is null then returns null`() {
        assertNull(OptionalAmount(minimumPayment = null, currencyCode = currency).asAmount())
    }

    @Test
    fun `asAmount when currencyCode is null then returns null`() {
        assertNull(OptionalAmount(minimumPayment = BigDecimal.ONE, currencyCode = null).asAmount())
    }

    @Test
    fun `asAmount when minimumPayment and currencyCode are null then returns null`() {
        assertNull(OptionalAmount(minimumPayment = null, currencyCode = null).asAmount())
    }

    @Test
    fun `asAmount when minimumPayment and currencyCode both available then returns amount`() {
        val optionalAmount =
            OptionalAmount(minimumPayment = BigDecimal.ONE, currencyCode = currency)
        val amount = optionalAmount.asAmount()
        assertNotNull(amount)
        amount as Amount
        assertEquals(optionalAmount.minimumPayment, amount.value)
        assertEquals(optionalAmount.currencyCode, amount.currencyCode)
    }
}
