/*
 * Created by Backbase R&D B.V. on 11/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.pockets

import androidx.annotation.VisibleForTesting
import com.backbase.android.app.ext.isToday
import com.backbase.android.app.ext.toLocalDate
import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentMode
import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentOrderViewData
import com.backbase.android.retail.journey.payments.upcoming.datasource.ScheduleViewData
import com.backbase.android.retail.journey.pockets.Currency
import com.backbase.android.retail.journey.pockets.Pocket
import com.backbase.android.retail.journey.pockets.common.Amount
import com.backbase.android.retail.journey.pockets.payment.PaymentOriginatorAccount
import com.backbase.android.retail.journey.pockets.payment.PocketPaymentData
import com.backbase.android.retail.journey.pockets.schedule.PocketsPaymentSchedule
import java.math.BigDecimal
import java.time.LocalDate

fun PaymentOrderViewData.asPocketPaymentData(): PocketPaymentData = PocketPaymentData {

    this.involvedPocket = Pocket {
        this.id = this@asPocketPaymentData.recipientAccountId
        this.arrangementId =
            checkNotNull(this@asPocketPaymentData.recipientAccountId) { "Recipient payment party arrangement id is required for editing." }
        this.name = this@asPocketPaymentData.recipientAccountName
        this.icon = "edit-icon"
        this.balance = Currency {
            amount = BigDecimal(0)
            currencyCode = this@asPocketPaymentData.amount.currency
        }
    }
    this.originatorAccount = PaymentOriginatorAccount {
        this.id =
            checkNotNull(this@asPocketPaymentData.fromAccountId) { "Originator payment party arrangement id is required for editing." }
        this.name = this@asPocketPaymentData.fromAccountName
        this.isReceiver = false

    }

    amount = Amount {
        this.amount = BigDecimal(this@asPocketPaymentData.amount.value.toString())
        this.currencyCode = this@asPocketPaymentData.amount.currency
    }
    this.paymentOrderId =
        checkNotNull(this@asPocketPaymentData.id) { "PaymentOrderId cannot be null" }
    this.paymentSchedule = mapToPaymentSchedule()
    this.additions = this@asPocketPaymentData.additions
}

private fun PaymentOrderViewData.mapToPaymentSchedule(): PocketsPaymentSchedule {
    checkNotNull(this.mode) { "Payment mode is required for editing." }
    return when (mode!!) {
        PaymentMode.SINGLE -> {
            val executionDate: LocalDate =
                checkNotNull(requestedExecutionDate) { "Single payment requires requested execution date to be editable." }.toLocalDate()
            if (executionDate.isToday()) {
                PocketsPaymentSchedule.Immediate
            } else {
                PocketsPaymentSchedule.Later(executionDate)
            }
        }

        PaymentMode.RECURRING -> {
            checkNotNull(this.schedule) {
                "Recurring payment requires schedule info to be editable."
            }
            this.schedule!!.asPaymentSchedule()
        }
    }
}

private fun ScheduleViewData.asPaymentSchedule(): PocketsPaymentSchedule =
    PocketsPaymentSchedule.Recurring(
        transferFrequency = this.frequency.uppercase().asPocketPaymentTransferFrequency(),
        startDate = this.nextExecutionDate?.toLocalDate() ?: this.startDate.toLocalDate(),
        end = this.asRecurringPaymentScheduleEnding()
    )

private fun ScheduleViewData.asRecurringPaymentScheduleEnding(): PocketsPaymentSchedule.Recurring.Ending =
    when {
        this.endDate != null -> PocketsPaymentSchedule.Recurring.Ending.On(endDate!!.toLocalDate())
        this.remainingNumberOfPayments != null -> PocketsPaymentSchedule.Recurring.Ending.After(
            remainingNumberOfPayments!!
        )

        this.numberOfPayments != null -> PocketsPaymentSchedule.Recurring.Ending.After(
            numberOfPayments!!
        )

        else -> PocketsPaymentSchedule.Recurring.Ending.Never
    }

@VisibleForTesting
internal fun String.asPocketPaymentTransferFrequency(): PocketsPaymentSchedule.Recurring.TransferFrequency =
    when (this.uppercase()) {
        "DAILY" -> PocketsPaymentSchedule.Recurring.TransferFrequency.Daily
        "WEEKLY" -> PocketsPaymentSchedule.Recurring.TransferFrequency.Weekly
        "BIWEEKLY" -> PocketsPaymentSchedule.Recurring.TransferFrequency.Biweekly
        "MONTHLY" -> PocketsPaymentSchedule.Recurring.TransferFrequency.Monthly
        "QUARTERLY" -> PocketsPaymentSchedule.Recurring.TransferFrequency.Quarterly
        "YEARLY" -> PocketsPaymentSchedule.Recurring.TransferFrequency.Yearly
        else -> throw IllegalStateException("Invalid payment transfer frequency.")
    }
