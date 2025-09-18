package com.backbase.android.uitest.screen.omnipayments.model

import android.annotation.SuppressLint
import com.backbase.android.business.journey.omnipayments.R

enum class BeneficiaryDetailsField(val fieldName: Int) {

    @SuppressLint("PrivateResource")
    NAME(R.string.business_omnipayments_beneficiary_account_name),
    ACCOUNT_NUMBER(R.string.business_omnipayments_beneficiary_account_number_BBAN),
    ROUTING_NUMBER(R.string.business_omnipayments_beneficiary_bank_code_routing_number_US),
    SWIFT(R.string.business_omnipayments_beneficiary_bank_code_swiftBicCode),
    IBAN(R.string.business_omnipayments_beneficiary_account_number_IBAN)
}