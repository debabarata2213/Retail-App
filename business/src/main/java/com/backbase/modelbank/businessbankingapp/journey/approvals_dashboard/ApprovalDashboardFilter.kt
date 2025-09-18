package com.backbase.modelbank.businessbankingapp.journey.approvals_dashboard

internal object ApprovalDashboardFilter {

    fun filter(resourceName: String, functionName: String): Boolean =
        when (resourceName) {
            RESOURCE_CONTACTS -> true
            RESOURCE_PAYMENTS -> when (functionName) {
                FUNCTION_SEPA_CT,
                FUNCTION_SEPA_CT_CLOSED,
                FUNCTION_SEPA_CT_INTRA_COMPANY,
                FUNCTION_US_FOREIGN_WIRE,
                FUNCTION_DOMESTIC_WIRE -> true
                else -> false
            }
            else -> false
        }

    private const val RESOURCE_CONTACTS = "Contacts"
    private const val RESOURCE_PAYMENTS = "Payments"

    private const val FUNCTION_SEPA_CT = "SEPA CT"
    private const val FUNCTION_SEPA_CT_CLOSED = "SEPA CT - closed"
    private const val FUNCTION_SEPA_CT_INTRA_COMPANY = "SEPA CT - Intracompany"
    private const val FUNCTION_US_FOREIGN_WIRE = "US Foreign Wire"
    private const val FUNCTION_DOMESTIC_WIRE = "US Domestic Wire"
}