package com.backbase.modelbank.retailbankingapp.journey.movemoney

import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentMode
import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentOrderViewData
import com.backbase.android.retail.journey.payments.upcoming.datasource.ScheduleViewData
import com.backbase.android.retail.journey.payments.upcoming.datasource.SchemeName
import com.backbase.android.retail.journey.payments.upcoming.model.ExternalA2ATransferData
import java.math.BigDecimal
import java.time.Instant
import java.time.ZoneId
import java.time.ZonedDateTime
import java.util.Calendar
import java.util.Date

val TODAY: Date = Date.from(Instant.now())
val FUTURE_DATE: Date =
    Date.from(ZonedDateTime.now(ZoneId.systemDefault()).plusDays(10).toInstant())
val TEST_DATE: Date = Calendar.getInstance().apply {
    set(Calendar.YEAR, 2021)
    set(Calendar.MONTH, 0)
    set(Calendar.DAY_OF_MONTH, 15)
}.time

val TEST_PAYMENT = testPaymentOrderViewData()

val EXTERNAL_TO_INTERNAL_TEST_PAYMENT = testPaymentOrderViewData(
    externalA2ATransferData = ExternalA2ATransferData.Builder().apply {
        isFromAccountExternal = true
    }.build()
)

val INTERNAL_TO_EXTERNAL_TEST_PAYMENT = testPaymentOrderViewData(
    externalA2ATransferData = ExternalA2ATransferData.Builder().apply {
        isFromAccountExternal = false
    }.build()
)

fun testPaymentOrderViewData(
    fromAccountId: String? = "f129",
    recipientAccountId: String? = "e009",
    mode: PaymentMode? = PaymentMode.RECURRING,
    requestedExecutionDate: Date? = TEST_DATE,
    schedule: ScheduleViewData? = ScheduleViewData(
        frequency = "Monthly",
        endDate = null,
        nextExecutionDate = null,
        startDate = TEST_DATE,
        numberOfPayments = 1
    ),
    externalA2ATransferData: ExternalA2ATransferData? = null,
    paymentType: String = "INTERNAL_TRANSFER",
) = PaymentOrderViewData(
    id = "007",
    fromAccountName = "Master Account 007",
    iconText = "Savings",
    requestedExecutionDate = requestedExecutionDate,
    amount = com.backbase.android.retail.journey.payments.upcoming.datasource.Amount(
        value = BigDecimal.valueOf(
            1200
        ),
        currency = "USD"
    ),
    recipientAccountName = "Mr Anderson",
    recipientAccountNumber = "NLABN0071881",
    recipientAccountSchemeName = SchemeName.BBAN,
    mode = mode,
    schedule = schedule,
    description = "This transfer will make your life",
    isAccepted = false,
    version = 1,
    paymentType = paymentType,
    fromAccountId = fromAccountId,
    fromAccountNumber = "NLABN0071991",
    fromAccountSchemeName = SchemeName.BBAN,
    recipientAccountId = recipientAccountId,
    originatorCurrency = "USD",
    externalA2ATransferData = externalA2ATransferData
)

fun testPaymentOrderViewDataWithIBANScheme(
    paymentType: String = "INTERNAL_TRANSFER",
) = PaymentOrderViewData(
    id = "007",
    fromAccountName = "Master Account 007",
    iconText = "Savings",
    requestedExecutionDate = TEST_DATE,
    amount = com.backbase.android.retail.journey.payments.upcoming.datasource.Amount(
        value = BigDecimal.valueOf(
            1200
        ),
        currency = "USD"
    ),
    recipientAccountName = "Mr Anderson",
    recipientAccountNumber = "NLABN0071881",
    recipientAccountSchemeName = SchemeName.IBAN,
    mode = PaymentMode.RECURRING,
    schedule = ScheduleViewData(
        frequency = "Monthly",
        endDate = null,
        nextExecutionDate = null,
        startDate = TEST_DATE,
        numberOfPayments = 1
    ),
    description = "This transfer will make your life",
    isAccepted = false,
    version = 1,
    paymentType = paymentType,
    fromAccountId = "f129",
    fromAccountNumber = "NLABN0071991",
    fromAccountSchemeName = SchemeName.IBAN,
    recipientAccountId = "e009",
    originatorCurrency = "USD",
    externalA2ATransferData = null
)
