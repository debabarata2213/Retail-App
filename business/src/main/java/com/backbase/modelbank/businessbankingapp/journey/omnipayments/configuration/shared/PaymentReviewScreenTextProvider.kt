package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared

import android.content.Context
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.components.TransferDetailsReviewViewV2
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.isToday
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.utils.CountryResolver.buildCountryNameResolverStr
import com.backbase.android.business.journey.omnipayments.model.OmniPayment
import com.backbase.android.business.journey.omnipayments.model.paymentoption.ExecutionTime
import com.backbase.android.business.journey.omnipayments.model.paymentoption.InstructionPriority
import com.backbase.android.business.journey.omnipayments.model.paymentoption.PostalAddress
import com.backbase.android.business.journey.omnipayments.model.paymentoption.PriorityOption
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Schedule
import com.backbase.android.business.journey.omnipayments.model.usecase.response.GetPaymentOrderResponse
import com.backbase.android.business.journey.omnipayments.view.util.DateFormatter
import com.backbase.deferredresources.DeferredFormattedString
import com.backbase.deferredresources.DeferredPlurals
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.formatAccountAmount
import java.lang.NumberFormatException
import java.math.BigDecimal
import java.time.format.FormatStyle
import com.backbase.android.business.journey.omnipayments.R as OmniPaymentsR

/**
 * Created by Backbase R&D B.V on 19/10/2022
 */
internal object PaymentReviewScreenTextProvider {

    /**
     * General description of the payment, for example:
     * "Standard - I pay all fees (OUR) - Delivery within 1 business day"
     */
    fun formatPaymentConditions(context: Context, omniPaymentModel: OmniPayment): String {
        val chargeBearer = when (omniPaymentModel.chargeBearer) {
            "OUR" -> context.getString(R.string.business_omnipayments_international_charge_bearer_our_title)
            "BEN" -> context.getString(R.string.business_omnipayments_international_charge_bearer_ben_title)
            "SHA" -> context.getString(R.string.business_omnipayments_international_charge_bearer_sha_title)
            else -> ""
        }

        val priorityTypeTitle =
            when (omniPaymentModel.priority?.instructionPriority) {
                InstructionPriority.NORM ->
                    context.getString(R.string.business_omnipayments_international_priority_title_norm)
                InstructionPriority.HIGH ->
                    context.getString(R.string.business_omnipayments_international_priority_title_high)
                else -> ""
            }

        val priorityTypeSubTitle = generatePrioritySubtitle(
            context,
            omniPaymentModel.priority
        )

        val priority = DeferredFormattedString
            .Resource(R.string.business_omnipayments_international_priority_title)
            .resolve(
                context,
                priorityTypeTitle,
                priorityTypeSubTitle,
                chargeBearer
            )

        return priority
    }

    /**
     * Payment delivery information, for example:
     * "Delivery within 1-2 business days"
     */
    fun generatePrioritySubtitle(context: Context, priority: PriorityOption?): String {
        priority?.executionTime?.let { executionTime ->
            val minDays = executionTime.min
            val maxDays = executionTime.max
            maxDays?.let {
                val unit = when (executionTime.unit) {
                    ExecutionTime.Unit.HOUR -> DeferredPlurals.Resource(R.plurals.business_omnipayments_international_priority_unit_hour)
                    ExecutionTime.Unit.BUSINESSDAY -> DeferredPlurals.Resource(R.plurals.business_omnipayments_international_priority_unit_business_days)
                    ExecutionTime.Unit.CALENDARDAY -> DeferredPlurals.Resource(R.plurals.business_omnipayments_international_priority_unit_calendar_days)
                    else -> null
                }?.resolve(context, maxDays) ?: ""
                val cutOffTime = priority.cutOffTime

                return when {
                    cutOffTime.isNullOrBlank() -> when (minDays) {
                        null -> DeferredFormattedString.Resource(R.string.business_omnipayments_international_priority_subtitle_max)
                            .resolve(context, maxDays, unit)
                        else -> DeferredFormattedString.Resource(R.string.business_omnipayments_international_priority_subtitle_min_max)
                            .resolve(context, minDays, maxDays, unit)
                    }
                    else -> when (minDays) {
                        null ->
                            DeferredFormattedString.Resource(R.string.business_omnipayments_international_priority_subtitle_max_cutoff)
                                .resolve(context, maxDays, unit, cutOffTime)
                        else -> DeferredFormattedString.Resource(R.string.business_omnipayments_international_priority_subtitle_min_max_cutoff)
                            .resolve(context, minDays, maxDays, unit, cutOffTime)
                    }
                }
            }
        }
        return ""
    }

    /**
     * Formatted payment execution date
     */
    fun formatExecutionDate(context: Context, omniPaymentModel: OmniPayment): String {
        val date = omniPaymentModel.schedule.startDate
        var dateString = date.let {
            DateFormatter.formatDateString(it, FormatStyle.MEDIUM)
        }

        if (date.isToday()) {
            val today = DeferredText.Resource(R.string.business_omnipayments_today_lowercase_label).resolve(context)
            dateString = "$dateString ($today)"
        }

        return dateString
    }

    /**
     * Description of transfer frequency, for example "Once" or "Weekly"
     */
    fun formatTransferFrequency(context: Context, omniPaymentModel: OmniPayment): CharSequence {
        val schedule = omniPaymentModel.schedule
        val frequencyText = when (schedule.transferFrequency) {
            Schedule.TransferFrequency.ONCE -> DeferredText.Resource(R.string.business_omnipayments_once)
            Schedule.TransferFrequency.DAILY -> DeferredText.Resource(R.string.business_omnipayments_daily)
            Schedule.TransferFrequency.WEEKLY -> DeferredText.Resource(R.string.business_omnipayments_weekly)
            Schedule.TransferFrequency.BIWEEKLY -> DeferredText.Resource(R.string.business_omnipayments_biweekly)
            Schedule.TransferFrequency.MONTHLY -> DeferredText.Resource(R.string.business_omnipayments_monthly)
            Schedule.TransferFrequency.QUARTERLY -> DeferredText.Resource(R.string.business_omnipayments_quarterly)
            Schedule.TransferFrequency.YEARLY -> DeferredText.Resource(R.string.business_omnipayments_yearly)
            else -> DeferredText.Constant("")
        }.resolve(context)

        if (schedule.transferFrequency == Schedule.TransferFrequency.ONCE) {
            return frequencyText
        }

        val untilDateString = schedule.endDate?.let {
            DateFormatter.formatDateString(it, FormatStyle.MEDIUM)
        }

        return if (untilDateString == null) {
            frequencyText
        } else {
            val untilText = DeferredText.Resource(R.string.business_omnipayments_until).resolve(context)
            DeferredFormattedString.Resource(R.string.business_omnipayments_frequency_desc)
                .resolve(context, frequencyText, untilText, untilDateString)
        }
    }

    /**
     * Formatted value for the "you pay" section
     */
    fun formatYouPay(context: Context, omniPaymentModel: OmniPayment): String {
        val from = omniPaymentModel.fromAccount.currencyCode
        val to = omniPaymentModel.toAccount.currencyCode
        val exchangeRate = omniPaymentModel.exchangeRate

        if (from != to && exchangeRate != BigDecimal.ZERO) {
            val amount = PaymentTypesUtils.getAmountInOwnCurrency(
                omniPaymentModel.amount,
                exchangeRate, false)
            val currency = omniPaymentModel.fromAccount.currencyCode

            val formattedValue = currency?.let { safeCurrency ->
                PaymentTypesUtils.formatAccountAmount(context, amount, currency)
            } ?: amount

            return "≈ $formattedValue"
        } else {
            return ""
        }
    }

    /**
     * Exchange rate, including both label and value. Example: "Exchange rate: 1 CNY ≈ 0.88 USD"
     */
    fun formatExchangeRate(context: Context, omniPaymentModel: OmniPayment): String {
        val from = omniPaymentModel.fromAccount.currencyCode
        val to = omniPaymentModel.toAccount.currencyCode
        val exchangeRate = omniPaymentModel.exchangeRate

        return when {
            exchangeRate == BigDecimal.ZERO -> {
                context.getString(OmniPaymentsR.string.business_omnipayments_currency_exchange_unavailable_error)
            }
            from != to -> {
                val rate = omniPaymentModel.exchangeRate.toString()
                val label =
                    context.getString(R.string.business_omnipayments_international_exchange_rate_label)
                "$label 1 $from ≈ $rate $to"
            }
            else -> {
                ""
            }
        }
    }

    fun PostalAddress?.toAddressString() : String = this.let { address ->
        listOfNotNull(
            address?.streetName.takeIf { it?.isNotBlank() == true },
            address?.addressLine1.takeIf { it?.isNotBlank() == true },
            address?.addressLine2.takeIf { it?.isNotBlank() == true },
            address?.postCode.takeIf { it?.isNotBlank() == true },
            address?.town.takeIf { it?.isNotBlank() == true },
            address?.countrySubDivision.takeIf { it?.isNotBlank() == true },
            address?.country.takeIf { it?.isNotBlank() == true }?.let {countryIso ->
                buildCountryNameResolverStr().invoke(countryIso)
            }
        ).joinToString().trim()
    }

    fun amountDuplicatePaymentDetails(context: Context, response: GetPaymentOrderResponse) : Pair<CharSequence, CharSequence>? {
        return response.transferTransactionInformation?.instructedAmount?.let { currency ->
            val amount = try {
                BigDecimal(currency.amount)
            } catch (e : NumberFormatException) {
                null
            }

            amount?.let {
                Pair(
                    context.getString(R.string.business_omnipayments_amount),
                    formatAccountAmount(context, it, currency.currencyCode)
                )
            }
        }
    }

    fun listDuplicatePaymentReviewSections(context: Context, response: GetPaymentOrderResponse): List<TransferDetailsReviewViewV2.ReviewSection> {
        val sections: MutableList<TransferDetailsReviewViewV2.ReviewSection> = mutableListOf(
            TransferDetailsReviewViewV2.ReviewSection(
                label = DeferredText.Resource(R.string.business_omnipayments_execution_date).resolve(context),
                value = response.requestedExecutionDate?.let {
                    DateFormatter.formatDateString(it, FormatStyle.MEDIUM)
                } ?: ""
            )
        )

        response.transferTransactionInformation?.remittanceInformation?.content?.let { description ->
            if (description.isNotEmpty()) {
                sections.add(
                    TransferDetailsReviewViewV2.ReviewSection(
                        label = DeferredText.Resource(R.string.business_omnipayments_transfer_desc).resolve(context),
                        value = description
                    ))
            }
        }

        response.transferTransactionInformation?.messageToBank?.let { messageToBank ->
            if (messageToBank.isNotEmpty()) {
                sections.add(
                    TransferDetailsReviewViewV2.ReviewSection(
                        label = DeferredText.Resource(R.string.business_omnipayments_us_wire_message_to_payee_bank).resolve(context),
                        value = messageToBank
                    ))
            }
        }
        return sections
    }

}

