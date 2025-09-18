package com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared

import com.backbase.android.business.journey.omnipayments.model.OmniPayment
import com.backbase.android.business.journey.omnipayments.model.OmniPaymentResultV2
import com.backbase.android.business.journey.omnipayments.model.PaymentAccount
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Bank
import com.backbase.android.business.journey.omnipayments.model.paymentoption.ChargeBearer
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Currency
import com.backbase.android.business.journey.omnipayments.model.paymentoption.Schedule
import com.backbase.android.business.journey.omnipayments.model.usecase.AccountIdentification
import com.backbase.android.business.journey.omnipayments.model.usecase.Identification
import com.backbase.android.business.journey.omnipayments.model.usecase.InitiateCounterPartyAccount
import com.backbase.android.business.journey.omnipayments.model.usecase.InitiateTransaction
import com.backbase.android.business.journey.omnipayments.model.usecase.InvolvedParty
import com.backbase.android.business.journey.omnipayments.model.usecase.PaymentMode
import com.backbase.android.business.journey.omnipayments.model.usecase.PaymentOrderPost
import com.backbase.android.business.journey.omnipayments.model.usecase.PaymentOrderValidatePost
import com.backbase.android.business.journey.omnipayments.model.usecase.PurposeOfPayment
import com.backbase.android.business.journey.omnipayments.model.usecase.SchemeNames
import com.backbase.android.business.journey.omnipayments.model.usecase.response.PostValidatePaymentOrdersResponse
import com.backbase.modelbank.businessbankingapp.journey.omnipayments.configuration.shared.PaymentTypesUtils.isOwnAccount

class PayloadBuilder(
    private val omniPayment : OmniPayment,
    private val paymentTypeCustom : String? = null,
    private val amountCurrencyCodeCustom : String? = null) {

    fun validatePayment(onComplete: (OmniPaymentResultV2<PostValidatePaymentOrdersResponse>) -> Unit) {
        @Suppress("UNCHECKED_CAST")
        val validatePayment = omniPayment.anyAdditions["validatePaymentV2"]
                as (PaymentOrderValidatePost, onResult: (OmniPaymentResultV2<PostValidatePaymentOrdersResponse>) -> Unit) -> Unit
        validatePayment(buildPaymentOrdersValidatePost()) { omniPaymentResult ->
            onComplete(omniPaymentResult)
        }
    }

    fun buildPaymentOrdersValidatePost(): PaymentOrderValidatePost =
        PaymentOrderValidatePost {
            paymentType = paymentTypeCustom ?: omniPayment.paymentType

            paymentMode = buildPaymentMode()
            schedule = buildPaymentSchedule()
            requestedExecutionDate = omniPayment.schedule.startDate

            instructionPriority = omniPayment.priority?.instructionPriority

            originatorAccount = buildOriginator()
            transferTransactionInformation = buildDestination()
        }

    fun buildPaymentOrderPost(): PaymentOrderPost {
        return PaymentOrderPost {
            id = omniPayment.id ?: ""

            paymentType = paymentTypeCustom ?: omniPayment.paymentType

            paymentMode = buildPaymentMode()
            schedule = buildPaymentSchedule()
            requestedExecutionDate = omniPayment.schedule.startDate

            instructionPriority = omniPayment.priority?.instructionPriority

            originatorAccount = buildOriginator()
            transferTransactionInformation = buildDestination()
        }
    }

    private fun buildPaymentMode(): PaymentMode {
        return when (omniPayment.schedule.transferFrequency) {
            Schedule.TransferFrequency.ONCE -> PaymentMode.SINGLE
            else -> PaymentMode.RECURRING
        }
    }

    private fun buildPaymentSchedule(): Schedule? {
        return when (omniPayment.schedule.transferFrequency) {
            Schedule.TransferFrequency.ONCE -> null
            else -> omniPayment.schedule
        }
    }

    private fun buildOriginator(): AccountIdentification {
        return AccountIdentification {
            name = omniPayment.fromAccount.accountName
            identification = getIdentification(omniPayment.fromAccount)
        }
    }

    private fun buildDestination(): InitiateTransaction {
        return InitiateTransaction {
            //Amount
            instructedAmount = Currency {
                amount = omniPayment.amount.toString()
                currencyCode = amountCurrencyCodeCustom ?: omniPayment.toAccount.currencyCode
            }
            transferFee = omniPayment.transferFeeCurrencyCode?.let {
                Currency {
                    amount = omniPayment.transferFee.toString()
                    currencyCode = omniPayment.transferFeeCurrencyCode
                }
            }

            //Counterparty
            counterpartyAccount = InitiateCounterPartyAccount {
                name = omniPayment.toAccount.accountName
                identification = getIdentification(omniPayment.toAccount)
            }
            counterpartyBank = Bank {
                bic =
                    omniPayment.toAccount.bankSwift.takeUnless { it.isBlank() }
                bankBranchCode =
                    omniPayment.toAccount.bankCode.takeUnless { it.isBlank() }
                name =
                    omniPayment.toAccount.bankName.takeUnless { it.isBlank() }
                bankAddress = omniPayment.toAccount.bankPostalAddress
            }
            counterparty = InvolvedParty {
                name = if (omniPayment.toAccount.isOwnAccount) {
                    omniPayment.toAccount.displayName
                } else {
                    omniPayment.toAccount.contactName
                }
                postalAddress = omniPayment.toAccount.accountPostalAddress
            }


            //Info
            remittanceInformation = omniPayment.description
            messageToBank = omniPayment.messageToBank
            purposeOfPayment = omniPayment.purposeOfPaymentOmniPaymentStructured?.let {
                PurposeOfPayment {
                    code = it.code
                    freeText = it.freeText
                    additions = it.additions
                }
            }

            chargeBearer = when (omniPayment.chargeBearer) {
                "OUR" -> ChargeBearer.OUR
                "BEN" -> ChargeBearer.BEN
                "SHA" -> ChargeBearer.SHA
                else -> null
            }

            correspondentBank = omniPayment.correspondentBank
            intermediaryBank = omniPayment.intermediaryBank
        }
    }

    private fun getIdentification(account: PaymentAccount): Identification {
        val scheme: SchemeNames
        val id: String

        if (account.isOwnAccount) {
            scheme = SchemeNames.ID
            id = account.accountId
        } else if (account.iban.isBlank()) {
            scheme = SchemeNames.BBAN
            id = account.bban
        } else {
            scheme = SchemeNames.IBAN
            id = account.iban
        }

        return Identification {
            identification = id
            schemeName = scheme
            additions = account.additions
        }
    }

}