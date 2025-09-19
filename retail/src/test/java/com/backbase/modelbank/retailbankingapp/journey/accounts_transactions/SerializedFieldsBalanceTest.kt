package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

internal class SerializedFieldsBalanceTest {

    @Test
    fun `asBalance when fields provided then all copied`() {
        val serializedFieldsBalance = SerializedFieldsBalance(
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR,
            bookedBalance = TestObjects.BOOKED_BALANCE_STR,
            creditLimit = TestObjects.CREDIT_LIMIT_STR,
        )
        val balance = serializedFieldsBalance.asBalance()
        assertEquals(
            serializedFieldsBalance.availableBalance!!.toBigDecimal(),
            balance.availableBalance
        )
        assertEquals(serializedFieldsBalance.bookedBalance!!.toBigDecimal(), balance.bookedBalance)
        assertEquals(serializedFieldsBalance.creditLimit!!.toBigDecimal(), balance.remainingCredit)
    }

    @Test
    fun `asBalance when fields not provided then all null`() {
        val serializedFieldsBalance = SerializedFieldsBalance(
            availableBalance = null,
            bookedBalance = null,
            creditLimit = null,
        )
        val balance = serializedFieldsBalance.asBalance()
        assertNull(balance.availableBalance)
        assertNull(balance.bookedBalance)
        assertNull(balance.remainingCredit)
    }
}
