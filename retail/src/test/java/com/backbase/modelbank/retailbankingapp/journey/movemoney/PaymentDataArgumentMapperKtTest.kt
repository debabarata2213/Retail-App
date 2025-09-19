package com.backbase.modelbank.retailbankingapp.journey.movemoney

import com.backbase.android.app.ext.toLocalDate
import com.backbase.android.retail.journey.payments.model.Amount
import com.backbase.android.retail.journey.payments.model.IdentificationType
import com.backbase.android.retail.journey.payments.model.PaymentPartyType
import com.backbase.android.retail.journey.payments.model.PaymentSchedule
import com.backbase.android.retail.journey.payments.model.PaymentSchedule.Recurring
import com.backbase.android.retail.journey.payments.model.PaymentSchedule.Recurring.Ending.After
import com.backbase.android.retail.journey.payments.model.PaymentSchedule.Recurring.Ending.Never
import com.backbase.android.retail.journey.payments.model.PaymentSchedule.Recurring.Ending.On
import com.backbase.android.retail.journey.payments.upcoming.datasource.PaymentMode
import com.backbase.android.retail.journey.payments.upcoming.datasource.ScheduleViewData
import com.backbase.modelbank.retailbankingapp.journey.movemoney.OOTBPaymentTypes.INTRABANK_TRANSFER
import com.google.common.truth.Truth.assertThat
import org.junit.Assert.assertThrows
import org.junit.Test
import java.math.BigDecimal
import java.time.LocalDate
import java.util.Calendar
import java.util.Date

class PaymentDataArgumentMapperKtTest {

    @Test
    fun `given payment order view data with required fields when mapped then return corresponding PaymentData`() {
        val paymentData = TEST_PAYMENT.asPaymentData()
        assertThat(paymentData.paymentOrderId).isEqualTo("007")

        assertThat(paymentData.fromParty?.id).isEqualTo("f129")
        assertThat(paymentData.fromParty?.name).isEqualTo("Master Account 007")
        assertThat(paymentData.fromParty?.identifications).isEqualTo(
            listOf(
                IdentificationType.BBAN(
                    "NLABN0071991"
                )
            )
        )
        assertThat(paymentData.fromParty?.availableFunds).isNull()
        assertThat(paymentData.fromParty?.paymentPartyType).isEqualTo(
            PaymentPartyType.GeneralAccount(
                "Unknown"
            )
        )
        assertThat(paymentData.fromParty?.currencyCode).isEqualTo("USD")

        assertThat(paymentData.toParty?.id).isEqualTo("e009")
        assertThat(paymentData.toParty?.name).isEqualTo("Mr Anderson")
        assertThat(paymentData.toParty?.identifications).isEqualTo(listOf(IdentificationType.BBAN("NLABN0071881")))
        assertThat(paymentData.toParty?.availableFunds).isNull()
        assertThat(paymentData.toParty?.paymentPartyType).isEqualTo(
            PaymentPartyType.GeneralAccount(
                "Unknown"
            )
        )
        assertThat(paymentData.toParty?.currencyCode).isNull()

        assertThat(paymentData.amount).isEqualTo(
            Amount(
                BigDecimal.valueOf(1200),
                "USD"
            )
        )

        assertThat(paymentData.paymentSchedule).isEqualTo(
            Recurring(
                transferFrequency = Recurring.TransferFrequency.Monthly,
                startDate = LocalDate.of(2021, 1, 15),
                end = After(1)
            )
        )

        assertThat(paymentData.memo).isEqualTo("This transfer will make your life")
        assertThat(paymentData.paymentType).isEqualTo("INTERNAL_TRANSFER")
        assertThat(paymentData.additions).isEmpty()
    }


    @Test
    fun `given payment order view data without required fields when mapped then return corresponding exceptions are thrown`() {
        assertThrows(IllegalStateException::class.java) {
            testPaymentOrderViewData(fromAccountId = null).asPaymentData()
        }.also { error ->
            assertThat(error.message).isEqualTo("Originator payment party arrangement id is required for editing.")
        }

        assertThrows(IllegalStateException::class.java) {
            testPaymentOrderViewData(recipientAccountId = null).asPaymentData()
        }.also { error ->
            assertThat(error.message).isEqualTo("Recipient payment party arrangement id is required for editing.")
        }

        assertThrows(IllegalStateException::class.java) {
            testPaymentOrderViewData(mode = null).asPaymentData()
        }.also { error ->
            assertThat(error.message).isEqualTo("Payment mode is required for editing.")
        }

        assertThrows(IllegalStateException::class.java) {
            testPaymentOrderViewData(
                mode = PaymentMode.SINGLE,
                requestedExecutionDate = null
            ).asPaymentData()
        }.also { error ->
            assertThat(error.message).isEqualTo("Single payment requires requested execution date to be editable.")
        }

        assertThrows(IllegalStateException::class.java) {
            testPaymentOrderViewData(
                mode = PaymentMode.RECURRING,
                schedule = null
            ).asPaymentData()
        }.also { error ->
            assertThat(error.message).isEqualTo("Recurring payment requires schedule info to be editable.")
        }

        assertThrows(IllegalStateException::class.java) {
            testPaymentOrderViewData(
                mode = PaymentMode.RECURRING,
                schedule = ScheduleViewData(
                    startDate = TEST_DATE,
                    frequency = "Invalid-Frequency",
                    endDate = null,
                    nextExecutionDate = null,
                    numberOfPayments = 1
                )
            ).asPaymentData()
        }.also { error ->
            assertThat(error.message).isEqualTo("Invalid payment transfer frequency.")
        }
    }

    @Test
    fun `given payment order view data with single payment with today date when mapped then return corresponding Immediate PaymentSchedule`() {
        testPaymentOrderViewData(
            mode = PaymentMode.SINGLE,
            requestedExecutionDate = TODAY,
            schedule = null
        ).asPaymentData().also {
            assertThat(it.paymentSchedule).isEqualTo(PaymentSchedule.Immediate)
        }
    }

    @Test
    fun `given payment order view data with single payment with future date when mapped then return corresponding Later PaymentSchedule`() {
        testPaymentOrderViewData(
            mode = PaymentMode.SINGLE,
            requestedExecutionDate = FUTURE_DATE,
            schedule = null
        ).asPaymentData().also {
            assertThat(it.paymentSchedule).isEqualTo(PaymentSchedule.Later(FUTURE_DATE.toLocalDate()))
        }
    }

    @Test
    fun `given payment order view data with recurring payment when mapped then return corresponding PaymentSchedule`() {
        //assert Ending On is mapped.
        testPaymentOrderViewData(
            mode = PaymentMode.RECURRING,
            requestedExecutionDate = TEST_DATE,
            schedule = ScheduleViewData(
                startDate = TEST_DATE,
                frequency = "weekly",
                endDate = Calendar.getInstance().apply {
                    set(Calendar.YEAR, 2022)
                    set(Calendar.MONTH, 3)
                    set(Calendar.DAY_OF_MONTH, 16)
                }.time,
                nextExecutionDate = null,
                numberOfPayments = null
            )
        ).asPaymentData().also {
            assertThat(it.paymentSchedule).isEqualTo(
                Recurring(
                    transferFrequency = Recurring.TransferFrequency.Weekly,
                    startDate = LocalDate.of(2021, 1, 15),
                    end = On(LocalDate.of(2022, 4, 16))
                )
            )
        }

        //assert Ending After is mapped.
        testPaymentOrderViewData(
            mode = PaymentMode.RECURRING,
            requestedExecutionDate = TEST_DATE,
            schedule = ScheduleViewData(
                startDate = TEST_DATE,
                frequency = "daily",
                endDate = null,
                nextExecutionDate = null,
                numberOfPayments = 4
            )
        ).asPaymentData().also {
            assertThat(it.paymentSchedule).isEqualTo(
                Recurring(
                    transferFrequency = Recurring.TransferFrequency.Daily,
                    startDate = LocalDate.of(2021, 1, 15),
                    end = After(4)
                )
            )
        }

        //assert Ending Never is mapped.
        testPaymentOrderViewData(
            mode = PaymentMode.RECURRING,
            requestedExecutionDate = TEST_DATE,
            schedule = ScheduleViewData(
                startDate = TEST_DATE,
                frequency = "biweekly",
                endDate = null,
                nextExecutionDate = null,
                numberOfPayments = null
            )
        ).asPaymentData().also {
            assertThat(it.paymentSchedule).isEqualTo(
                Recurring(
                    transferFrequency = Recurring.TransferFrequency.Biweekly,
                    startDate = LocalDate.of(2021, 1, 15),
                    end = Never
                )
            )
        }
    }

    @Test
    fun `given payment order view data with remaining number of payments when mapped then return corresponding PaymentSchedule`() {
        val nextExecutionDate: Date = Calendar.getInstance().apply {
            set(Calendar.YEAR, 2021)
            set(Calendar.MONTH, 0)
            set(Calendar.DAY_OF_MONTH, 22)
        }.time

        testPaymentOrderViewData(
            mode = PaymentMode.RECURRING,
            requestedExecutionDate = TEST_DATE,
            schedule = ScheduleViewData(
                startDate = TEST_DATE,
                frequency = "daily",
                endDate = null,
                nextExecutionDate = nextExecutionDate,
                numberOfPayments = 4,
                remainingNumberOfPayments = 2
            )
        ).asPaymentData().also {
            assertThat(it.paymentSchedule).isEqualTo(
                Recurring(
                    transferFrequency = Recurring.TransferFrequency.Daily,
                    startDate = nextExecutionDate.toLocalDate(),
                    end = After(2)
                )
            )
        }
    }

    @Test
    fun `given frequency string when mapped then return corresponding TransferFrequency`() {
        assertThat("daily".asPaymentTransferFrequency()).isEqualTo(Recurring.TransferFrequency.Daily)
        assertThat("weekly".asPaymentTransferFrequency()).isEqualTo(Recurring.TransferFrequency.Weekly)
        assertThat("biweekly".asPaymentTransferFrequency()).isEqualTo(Recurring.TransferFrequency.Biweekly)
        assertThat("monthly".asPaymentTransferFrequency()).isEqualTo(Recurring.TransferFrequency.Monthly)
        assertThat("quarterly".asPaymentTransferFrequency()).isEqualTo(Recurring.TransferFrequency.Quarterly)
        assertThat("yearly".asPaymentTransferFrequency()).isEqualTo(Recurring.TransferFrequency.Yearly)
    }

    @Test
    fun `given external to internal payment order view data with required fields when mapped then return corresponding PaymentData`() {
        val paymentData = EXTERNAL_TO_INTERNAL_TEST_PAYMENT.asPaymentData()
        assertThat(paymentData.fromParty?.paymentPartyType).isEqualTo(PaymentPartyType.ExternalCheckingAccount)
        assertThat(paymentData.fromParty?.identifications).isEqualTo(
            listOf(
                IdentificationType.BBAN("NLABN0071991"),
                IdentificationType.AccountNumber("NLABN0071991")
            )
        )
        assertThat(paymentData.toParty?.paymentPartyType).isEqualTo(
            PaymentPartyType.GeneralAccount(
                "Unknown"
            )
        )
    }

    @Test
    fun `given internal to external payment order view data with required fields when mapped then return corresponding PaymentData`() {
        val paymentData = INTERNAL_TO_EXTERNAL_TEST_PAYMENT.asPaymentData()
        assertThat(paymentData.fromParty?.paymentPartyType).isEqualTo(
            PaymentPartyType.GeneralAccount(
                "Unknown"
            )
        )
        assertThat(paymentData.toParty?.paymentPartyType).isEqualTo(PaymentPartyType.ExternalCheckingAccount)
        assertThat(paymentData.toParty?.identifications).isEqualTo(
            listOf(
                IdentificationType.BBAN("NLABN0071881"),
                IdentificationType.AccountNumber("NLABN0071881")
            )
        )
    }

    @Test
    fun `given payment order view data with payment type M2M when mapped then return corresponding PaymentData`() {
        val paymentData = testPaymentOrderViewDataWithIBANScheme(
            paymentType = INTRABANK_TRANSFER
        ).asPaymentData()
        assertThat(paymentData.fromParty?.identifications).isEqualTo(
            listOf(
                IdentificationType.IBAN(
                    "NLABN0071991"
                )
            )
        )
        assertThat(paymentData.fromParty?.paymentPartyType).isEqualTo(
            PaymentPartyType.GeneralAccount(
                "Unknown"
            )
        )
        assertThat(paymentData.toParty?.identifications).isEqualTo(listOf(IdentificationType.IBAN("NLABN0071881")))
        assertThat(paymentData.toParty?.paymentPartyType).isEqualTo(PaymentPartyType.Contact)
        assertThat(paymentData.paymentType).isEqualTo(INTRABANK_TRANSFER)
    }
}
