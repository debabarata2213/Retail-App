package com.backbase.modelbank.businessbankingapp.journey.approvals_dashboard

import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import org.junit.runners.Parameterized.Parameters
import kotlin.test.assertEquals

@RunWith(Parameterized::class)
class ApprovalDashboardFilterTest(
    private val resourceName: String,
    private val functionName: String,
    private val expected: Boolean
) {

    private val tested = ApprovalDashboardFilter

    @Test
    fun `filters counter function`() {
        val result = tested.filter(resourceName, functionName)

        assertEquals(expected, result)
    }

    companion object {

        @Parameters
        @JvmStatic
        fun data(): Collection<Array<Any>> = listOf(
            arrayOf(RESOURCE_CONTACTS, FUNCTION_ADD_CONTACT, true),
            arrayOf(RESOURCE_CONTACTS, FUNCTION_REMOVE_CONTACT, true),
            arrayOf(RESOURCE_CONTACTS, "other", true),
            arrayOf(RESOURCE_CONTACTS, "", true),
            arrayOf(RESOURCE_PAYMENTS, FUNCTION_SEPA_CT, true),
            arrayOf(RESOURCE_PAYMENTS, FUNCTION_SEPA_CT_CLOSED, true),
            arrayOf(RESOURCE_PAYMENTS, FUNCTION_SEPA_CT_INTRA_COMPANY, true),
            arrayOf(RESOURCE_PAYMENTS, "SEPA - other", false),
            arrayOf(RESOURCE_PAYMENTS, FUNCTION_US_FOREIGN_WIRE, true),
            arrayOf(RESOURCE_PAYMENTS, FUNCTION_DOMESTIC_WIRE, true),
            arrayOf(RESOURCE_PAYMENTS, "US other", false),
            arrayOf(RESOURCE_PAYMENTS, "other", false),
            arrayOf(RESOURCE_PAYMENTS, "", false)
        )

        private const val RESOURCE_CONTACTS = "Contacts"
        private const val RESOURCE_PAYMENTS = "Payments"

        private const val FUNCTION_ADD_CONTACT = "Add contact"
        private const val FUNCTION_REMOVE_CONTACT = "Remove contact"
        private const val FUNCTION_SEPA_CT = "SEPA CT"
        private const val FUNCTION_SEPA_CT_CLOSED = "SEPA CT - closed"
        private const val FUNCTION_SEPA_CT_INTRA_COMPANY = "SEPA CT - Intracompany"
        private const val FUNCTION_US_FOREIGN_WIRE = "US Foreign Wire"
        private const val FUNCTION_DOMESTIC_WIRE = "US Domestic Wire"
    }
}