package com.backbase.android.uitest.screen.batches.model

enum class BatchStatus(val value: String, val index: Int) {

    PROCESSED("Processed", 0),
    ENTERED("Entered", 1),
    REJECTED("Rejected", 2),
    CANCELLED("Cancelled", 3)
}
