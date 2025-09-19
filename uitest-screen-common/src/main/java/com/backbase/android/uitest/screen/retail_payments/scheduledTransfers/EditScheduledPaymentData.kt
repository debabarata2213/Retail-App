package com.backbase.android.uitest.screen.retail_payments.scheduledTransfers

import java.text.DecimalFormat
import kotlin.random.Random

object ScheduledTransfersData {
    const val description = "test"
    const val amount = "1"
    const val now = "Now"
    const val later = "Later"
    const val recurring = "Recurring"
    const val laterDate = "Tomorrow"
    const val dateOfRecurring = "Today"
    const val frequencyOfRecurring = "Monthly"
    const val endOfRecurring = "Never"
    const val connectedAccountAmount= "1000000000"
    const val connectedValidAmount= "999999"
    const val A2AAlert="External Transfer Limit Exceeded"
    var editScheduledTransfer = false
    private val df = DecimalFormat("#.00")
    val scheduledAmount = df.format(Random.nextDouble(1.00, 100.00))
    val editedScheduledAmount = df.format(Random.nextDouble(1.00, 100.00))
}