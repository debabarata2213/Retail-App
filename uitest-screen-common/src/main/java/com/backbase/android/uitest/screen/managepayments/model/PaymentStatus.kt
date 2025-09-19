package com.backbase.android.uitest.screen.managepayments.model

enum class PaymentStatus(val value: String) {

    ACCEPTED("Accepted"),
    ENTERED("Entered"),
    PROCESSED("Processed"),
    REJECTED("Rejected"),
    CANCELLED("Cancelled")
}