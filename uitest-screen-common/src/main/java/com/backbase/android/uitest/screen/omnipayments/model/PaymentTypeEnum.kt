package com.backbase.android.uitest.screen.omnipayments.model

import android.annotation.SuppressLint
import com.backbase.android.uitest.screen.R

enum class PaymentTypeEnum(val type: Int) {
    DOMESTIC_WIRE(R.string.business_omnipayments_payment_menu_us_domestic_wire),
    FOREIGN_WIRE(R.string.business_omnipayments_payment_menu_international),
    PAYMENT_WIZARD(R.string.business_omnipayments_payment_menu_payment_wizard)
}