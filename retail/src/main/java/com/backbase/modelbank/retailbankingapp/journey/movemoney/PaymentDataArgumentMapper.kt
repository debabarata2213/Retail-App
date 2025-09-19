/*
 * Created by Backbase R&D B.V. on 11/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.movemoney

import androidx.annotation.VisibleForTesting
import com.backbase.android.app.ext.isToday
import com.backbase.android.retail.journey.payments.PaymentJourneyType
import com.backbase.android.retail.journey.payments.form.model.PaymentData
import com.backbase.android.retail.journey.payments.model.Amount
import com.backbase.android.retail.journey.payments.model.IdentificationType
import com.backbase.android.retail.journey.payments.model.PaymentParty
import com.backbase.android.retail.journey.payments.model.PaymentPartyType
import com.backbase.android.retail.journey.payments.model.PaymentSchedule
import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentMode
import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentOrderViewData
import com.backbase.android.retail.journey.payments.upcoming.datasource.ScheduleViewData
import com.backbase.android.retail.journey.payments.upcoming.datasource.SchemeName
import com.backbase.modelbank.retailbankingapp.journey.movemoney.OOTBPaymentTypes.INTRABANK_TRANSFER
import java.math.BigDecimal
import java.time.LocalDate
import java.time.ZoneId
import java.util.Date

/**
 * Maps upcoming payment [PaymentOrderViewData] to payments journey [PaymentData].
 *
 * @return [PaymentData] if required fields are present.
 */
internal fun PaymentOrderViewData.asPaymentData(): PaymentData =
    PaymentData(
        fromParty = PaymentParty(
            id = checkNotNull(this.fromAccountId) { "Originator payment party arrangement id is required for editing." },
            name = this.fromAccountName,
            identifications = this.fromAccountNumber?.let {
                getIdentificationTypesFromSchemeName(
                    fromAccountSchemeName,
                    accountNumber = it,
                    isExternal = externalA2ATransferData?.let { true } ?: false
                )
            } ?: emptyList(),
            availableFunds = null,
            paymentPartyType = this.fromPaymentPartyType(),
            currencyCode = this.originatorCurrency
        ),
        toParty = PaymentParty(
            id = checkNotNull(this.recipientAccountId) { "Recipient payment party arrangement id is required for editing." },
            name = this.recipientAccountName,
            identifications = this.recipientAccountNumber?.let {
                getIdentificationTypesFromSchemeName(
                    recipientAccountSchemeName,
                    accountNumber = it,
                    isExternal = externalA2ATransferData?.let { true } ?: false
                )
            } ?: emptyList(),
            availableFunds = null,
            paymentPartyType = this.toPaymentPartyType(),
            currencyCode = null
        ),
        amount = Amount(BigDecimal(this.amount.value.toString()), this.amount.currency),
        paymentSchedule = mapToPaymentSchedule(),
        memo = this.description,
        paymentOrderId = this.id,
        paymentType = this.paymentType,
        additions = this.additions?.toMutableMap() ?: emptyMap<String, String>().toMutableMap()
    )

internal object OOTBPaymentTypes {
    const val INTRABANK_TRANSFER = "INTRABANK_TRANSFER"
    const val INTERNAL_TRANSFER = "INTERNAL_TRANSFER"
    const val P2P_TRANSFER = "P2P_TRANSFER"
    const val EXTERNAL_A2A = "EXTERNAL_A2A"
    const val LOAN_PAYMENT = "LOAN_PAYMENT"
    const val LOAN_ADVANCE = "LOAN_ADVANCE"
    const val FAMILY_TRANSFER = "FAMILY_TRANSFER"
    const val FAMILY_ALLOWANCE = "FAMILY_ALLOWANCE"

    fun PaymentOrderViewData.mapPaymentType(): PaymentJourneyType = when (paymentType) {
        INTRABANK_TRANSFER -> PaymentJourneyType.M2M
        P2P_TRANSFER -> PaymentJourneyType.P2P
        LOAN_PAYMENT -> PaymentJourneyType.Loan
        LOAN_ADVANCE -> PaymentJourneyType.LoanAdvance
        /*
            Note:- This condition is not accurate because transferType is not being checked.
            If in future, it becomes mandatory to differentiate between ADD_MONEY and WITHDRAW_MONEY,
            then this condition will fail and needs to be updated.
        */
        FAMILY_TRANSFER -> PaymentJourneyType.FamilyTransfer(PaymentJourneyType.FamilyTransfer.TransferType.ADD_MONEY)
        FAMILY_ALLOWANCE -> PaymentJourneyType.FamilyAllowance
        INTERNAL_TRANSFER, EXTERNAL_A2A -> PaymentJourneyType.A2A
        else -> PaymentJourneyType.A2A
    }
}

private fun getIdentificationTypesFromSchemeName(
    schemeName: SchemeName?,
    accountNumber: String,
    isExternal: Boolean
): List<IdentificationType> {
    val result = mutableListOf<IdentificationType>().apply {
        // TODO:Can - This implement is buggy in the first place, the BE can decide to send any other
        //  SchemeName(ID, EXTERNAL_ID, MOBILE or EMAIL), all of which will result in IdentificationType.AccountNumber(accountNumber)
        //  An improvement would also be to map this correctly and enforce the identification rules for External accounts.
        add(
            when (schemeName) {
                SchemeName.IBAN -> IdentificationType.IBAN(accountNumber)
                SchemeName.BBAN -> IdentificationType.BBAN(accountNumber)
                else -> IdentificationType.AccountNumber(accountNumber)
            }
        )
    }

    // External transfers must additionally have AccountNumber identification type even if the SchemeName is BBAN.
    if (isExternal) {
        result.add(IdentificationType.AccountNumber(accountNumber))
    }

    return result
}

private fun PaymentOrderViewData.fromPaymentPartyType(): PaymentPartyType =
    externalA2ATransferData?.let {
        if (it.isFromAccountExternal)
            PaymentPartyType.ExternalCheckingAccount
        else
            PaymentPartyType.GeneralAccount("Unknown")
    } ?: PaymentPartyType.GeneralAccount("Unknown")

private fun PaymentOrderViewData.toPaymentPartyType(): PaymentPartyType =
    externalA2ATransferData?.let {
        if (!it.isFromAccountExternal)
            PaymentPartyType.ExternalCheckingAccount
        else
            PaymentPartyType.GeneralAccount("Unknown")
    } ?: if (paymentType == INTRABANK_TRANSFER) {
        PaymentPartyType.Contact
    } else {
        PaymentPartyType.GeneralAccount("Unknown")
    }

private fun PaymentOrderViewData.mapToPaymentSchedule(): PaymentSchedule {
    checkNotNull(this.mode) { "Payment mode is required for editing." }
    return when (mode!!) {
        PaymentMode.SINGLE -> {
            val executionDate: LocalDate =
                checkNotNull(requestedExecutionDate) { "Single payment requires requested execution date to be editable." }.toLocalDate()
            if (executionDate.isToday()) {
                PaymentSchedule.Immediate
            } else {
                PaymentSchedule.Later(executionDate)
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

private fun ScheduleViewData.asPaymentSchedule(): PaymentSchedule =
    PaymentSchedule.Recurring(
        transferFrequency = this.frequency.uppercase().asPaymentTransferFrequency(),
        startDate = this.nextExecutionDate?.toLocalDate() ?: this.startDate.toLocalDate(),
        end = this.asRecurringPaymentScheduleEnding()
    )

private fun ScheduleViewData.asRecurringPaymentScheduleEnding(): PaymentSchedule.Recurring.Ending =
    when {
        this.endDate != null -> PaymentSchedule.Recurring.Ending.On(endDate!!.toLocalDate())
        this.remainingNumberOfPayments != null -> PaymentSchedule.Recurring.Ending.After(
            remainingNumberOfPayments!!
        )

        this.numberOfPayments != null -> PaymentSchedule.Recurring.Ending.After(numberOfPayments!!)
        else -> PaymentSchedule.Recurring.Ending.Never
    }

private fun Date.toLocalDate(): LocalDate = this.toInstant()
    .atZone(ZoneId.systemDefault())
    .toLocalDate()

@VisibleForTesting
internal fun String.asPaymentTransferFrequency(): PaymentSchedule.Recurring.TransferFrequency =
    when (this.uppercase()) {
        "DAILY" -> PaymentSchedule.Recurring.TransferFrequency.Daily
        "WEEKLY" -> PaymentSchedule.Recurring.TransferFrequency.Weekly
        "BIWEEKLY" -> PaymentSchedule.Recurring.TransferFrequency.Biweekly
        "MONTHLY" -> PaymentSchedule.Recurring.TransferFrequency.Monthly
        "QUARTERLY" -> PaymentSchedule.Recurring.TransferFrequency.Quarterly
        "YEARLY" -> PaymentSchedule.Recurring.TransferFrequency.Yearly
        else -> throw IllegalStateException("Invalid payment transfer frequency.")
    }
