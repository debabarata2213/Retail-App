package com.backbase.android.uitest.screen.retail_payments.scheduledTransfers

/**
 * Data class used for verification of edited scheduled payment in [TestUpcomingPaymentsUseCase] during
 * Edit Mode local UI tests
 *
 * @param isEdited Used for changing the payment state.
 * @param initialAmount Used for creating initial scheduled payment.
 * @param editedAmount Used for editing scheduled payment.
 */

data class TestPaymentState(
    var isEdited: Boolean = false,
    val initialAmount: Double = 1.73,
    val editedAmount: Double = 2.34
)
