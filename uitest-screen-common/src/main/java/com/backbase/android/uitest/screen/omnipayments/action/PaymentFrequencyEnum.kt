package com.backbase.android.uitest.screen.omnipayments.action

import android.annotation.SuppressLint
import com.backbase.android.uitest.screen.R

enum class PaymentFrequencyEnum(val frequency: Int, val reviewFrequency: String) {
    @SuppressLint("PrivateResource")
    MONTHLY(R.string.business_omnipayments_monthly, "Monthly")
}