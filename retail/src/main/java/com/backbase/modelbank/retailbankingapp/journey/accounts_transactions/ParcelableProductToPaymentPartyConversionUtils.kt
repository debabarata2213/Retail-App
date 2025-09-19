/*
 * Created by Backbase R&D B.V. on 12/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import androidx.annotation.VisibleForTesting
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.loans.ExtraLoanInfo
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.common.ParcelableProduct
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.credit_card.CreditCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.current_accounts.CurrentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.custom_products.GeneralAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.debit_card.DebitCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.investment_accounts.InvestmentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.loan.Loan
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.savings_accounts.SavingsAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.term_deposits.TermDeposit
import com.backbase.android.retail.journey.payments.model.AmountOption
import com.backbase.android.retail.journey.payments.model.Balance
import com.backbase.android.retail.journey.payments.model.IdentificationType
import com.backbase.android.retail.journey.payments.model.MinimumAmountOption
import com.backbase.android.retail.journey.payments.model.OutstandingAmountOption
import com.backbase.android.retail.journey.payments.model.PastDueAmountOption
import com.backbase.android.retail.journey.payments.model.PaymentDueAmountOption
import com.backbase.android.retail.journey.payments.model.PaymentParty
import com.backbase.android.retail.journey.payments.model.PaymentPartyType
import com.backbase.android.retail.journey.payments.model.PayoffAmountOption
import java.math.BigDecimal

/**
 * Container of payment party properties, where all properties but [identifications] are optional.
 *
 * @property id the id of the product.
 * @property name the name of the product.
 * @property identifications the identifications of the product. Any null element is excluded.
 * @property availableFunds the funds available to the product, if applicable to the product kind.
 * @property paymentPartyType the type that corresponds to the product kind.
 * @property currencyCode the currency of the product, if applicable to the product kind.
 */
@VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
internal data class OptionalPaymentParty(
    val id: String?,
    val name: String?,
    val identifications: List<IdentificationType?>,
    val availableFunds: Balance?,
    val paymentPartyType: PaymentPartyType?,
    val currencyCode: String?,
    val amountOptions: List<AmountOption>? = null
) {

    /**
     * Converts the product to a [PaymentParty].
     * [PaymentParty.identifications] is always [IdentificationType.AccountNumber] with [id].
     * Everything else mapped as-is.
     *
     * @return a [PaymentParty] iff [id], [name] and [paymentPartyType] provided, `null` otherwise.
     */
    fun asPaymentParty(): PaymentParty? =
        if (id == null || name == null || paymentPartyType == null)
            null
        else
            PaymentParty(
                id,
                name,
                identifications.filterNotNull(),
                availableFunds,
                paymentPartyType,
                currencyCode,
                amountOptions
            )
}

/**
 * Container of balances and limits in optional string format.
 *
 * @property availableBalance the available balance of the product, if applicable to the product kind.
 * @property bookedBalance the booked balance of the product, if applicable to the product kind.
 * @property creditLimit the credit limit or remaining credit of the product, if applicable to the product kind.
 */
@VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
internal data class SerializedFieldsBalance(
    val availableBalance: String? = null,
    val bookedBalance: String? = null,
    val creditLimit: String? = null,
    val outstandingAmount: String? = null
) {

    /**
     * Converts the current container to a [Balance].
     * `null` container fields map to `null` [numbers][java.math.BigDecimal].
     */
    fun asBalance(): Balance = Balance(
        availableBalance = availableBalance?.toBigDecimal(),
        bookedBalance = bookedBalance?.toBigDecimal(),
        remainingCredit = creditLimit?.toBigDecimal(),
        outstandingAmount = outstandingAmount?.toBigDecimal()
    )
}

internal fun <FieldType : Any> FieldType?.asOptionalIdentificationType(block: (FieldType) -> IdentificationType): IdentificationType? =
    if (this == null) null else block.invoke(this)

// Unknown could be just null, but null shouldn't have a meaning
internal enum class PaymentGoal { PayLoan, LoanAdvance, Unknown }

/**
 * Converts the parcelable product to a [PaymentParty] if the product is of a known kind and has the necessary field values.
 *
 * @param goal if available, whether to or from. Applies only to [ExtraLoanInfo].
 *
 * @receiver a parcelable product. Can only be one of:
 * * [CurrentAccount]
 * * [SavingsAccount]
 * * [CreditCard]
 * * [DebitCard]
 * * [InvestmentAccount]
 * * [TermDeposit]
 * * [Loan]
 * * [GeneralAccount]
 * * [ExtraLoanInfo]
 * @return the respective [PaymentParty] with the corresponding [PaymentPartyType]. `null` if any applies:
 * * `id` is null
 * * `name` is null
 * * The receiver [ParcelableProduct] is of an unsupported subtype.
 */
internal fun ParcelableProduct.asPaymentParty(
    goal: PaymentGoal = PaymentGoal.Unknown,
): PaymentParty? = when (this) {
    is CurrentAccount -> OptionalPaymentParty(
        id = this.id,
        name = this.displayName,
        identifications = listOf(
            this.IBAN.asOptionalIdentificationType { IdentificationType.IBAN(it) },
            this.BBAN.asOptionalIdentificationType { IdentificationType.BBAN(it) }
        ),
        availableFunds = SerializedFieldsBalance(
            availableBalance = availableBalance,
            bookedBalance = bookedBalance,
            creditLimit = null
        ).asBalance(),
        paymentPartyType = PaymentPartyType.CurrentAccount,
        currencyCode = currency
    ).asPaymentParty()

    is SavingsAccount -> OptionalPaymentParty(
        id = this.id,
        name = this.displayName,
        identifications = listOf(
            this.IBAN.asOptionalIdentificationType { IdentificationType.IBAN(it) },
            this.BBAN.asOptionalIdentificationType { IdentificationType.BBAN(it) }
        ),
        availableFunds = SerializedFieldsBalance(
            availableBalance = availableBalance,
            bookedBalance = bookedBalance,
            creditLimit = null
        ).asBalance(),
        paymentPartyType = PaymentPartyType.SavingsAccount,
        currencyCode = currency
    ).asPaymentParty()

    is CreditCard -> OptionalPaymentParty(
        id = this.id,
        name = this.displayName,
        identifications = listOf(
            this.number.asOptionalIdentificationType { IdentificationType.MaskedAccountNumber(it) }
        ),
        availableFunds = SerializedFieldsBalance(
            availableBalance = availableBalance,
            bookedBalance = bookedBalance,
            creditLimit = remainingCredit?.toString()
        ).asBalance(),
        paymentPartyType = PaymentPartyType.CreditCard,
        currencyCode = currency,
        amountOptions = mutableListOf<AmountOption>().apply {
            minimumPayment?.let { add(MinimumAmountOption(it, minimumPaymentDueDate)) }
            outstandingPayment?.let { add(OutstandingAmountOption(it, null)) }
        }
    ).asPaymentParty()

    is DebitCard -> OptionalPaymentParty(
        id = this.id,
        name = this.displayName,
        identifications = listOf(
            this.number.asOptionalIdentificationType { IdentificationType.MaskedAccountNumber(it) }
        ),
        availableFunds = SerializedFieldsBalance(
            availableBalance = null,
            bookedBalance = null,
            creditLimit = null
        ).asBalance(),
        paymentPartyType = PaymentPartyType.DebitCard,
        currencyCode = null
    ).asPaymentParty()

    is InvestmentAccount -> OptionalPaymentParty(
        id = this.id,
        name = this.displayName,
        identifications = listOf(
            this.IBAN.asOptionalIdentificationType { IdentificationType.IBAN(it) },
            this.BBAN.asOptionalIdentificationType { IdentificationType.BBAN(it) },
            this.productNumber.asOptionalIdentificationType { IdentificationType.ProductNumber(it) }
        ),
        availableFunds = SerializedFieldsBalance(
            availableBalance = null,
            bookedBalance = null,
            creditLimit = null
        ).asBalance(),
        paymentPartyType = PaymentPartyType.InvestmentAccount,
        currencyCode = currency
    ).asPaymentParty()

    is TermDeposit -> OptionalPaymentParty(
        id = this.id,
        name = this.displayName,
        identifications = listOf(
            this.IBAN.asOptionalIdentificationType { IdentificationType.IBAN(it) },
            this.BBAN.asOptionalIdentificationType { IdentificationType.BBAN(it) },
            this.productNumber.asOptionalIdentificationType { IdentificationType.ProductNumber(it) }
        ),
        availableFunds = SerializedFieldsBalance(
            availableBalance = null,
            bookedBalance = bookedBalance,
            creditLimit = null
        ).asBalance(),
        paymentPartyType = PaymentPartyType.TermDeposit,
        currencyCode = currency
    ).asPaymentParty()

    is Loan -> OptionalPaymentParty(
        id = this.id,
        name = this.displayName,
        identifications = listOf(
            this.IBAN.asOptionalIdentificationType { IdentificationType.IBAN(it) },
            this.BBAN.asOptionalIdentificationType { IdentificationType.BBAN(it) },
            this.productNumber.asOptionalIdentificationType { IdentificationType.ProductNumber(it) }
        ),
        availableFunds = SerializedFieldsBalance(
            availableBalance = null,
            bookedBalance = bookedBalance,
            creditLimit = null
        ).asBalance(),
        paymentPartyType = PaymentPartyType.Loan,
        currencyCode = currency
    ).asPaymentParty()

    is GeneralAccount -> OptionalPaymentParty(
        id = this.id,
        name = this.displayName,
        identifications = listOf(
            this.IBAN.asOptionalIdentificationType { IdentificationType.IBAN(it) },
            this.BBAN.asOptionalIdentificationType { IdentificationType.BBAN(it) },
            this.productNumber.asOptionalIdentificationType { IdentificationType.ProductNumber(it) }
        ),
        availableFunds = SerializedFieldsBalance(
            availableBalance = availableBalance,
            bookedBalance = bookedBalance,
            creditLimit = remainingCredit?.toString()
        ).asBalance(),
        paymentPartyType = productTypeName?.let { typeName ->
            PaymentPartyType.GeneralAccount(typeName)
        } ?: PaymentPartyType.GeneralAccount(""),
        currencyCode = currency
    ).asPaymentParty()

    is ExtraLoanInfo -> OptionalPaymentParty(
        id = this.id,
        name = this.alias,
        identifications = listOf(
            this.accountNumber.asOptionalIdentificationType { IdentificationType.AccountNumber(it) }
        ),
        paymentPartyType = PaymentPartyType.Loan,
        currencyCode = this.currencyCode,
        // loan advance means withdrawal from an "ongoing" loan, such as line-of-credit loans.
        // what the end user needs to know is how much money can be withdrawn,
        // which is determined by what amount is available, aka the available balance
        // Total outstanding amount is useful for all other cases,
        // because it tells the end user how much is owned to the bank through the given loan.
        availableFunds = if (goal == PaymentGoal.LoanAdvance) {
            SerializedFieldsBalance(availableBalance = this.availableBalance).asBalance()
        } else {
            SerializedFieldsBalance(outstandingAmount = this.outstandingAmount).asBalance()
        },
        amountOptions = mutableListOf<AmountOption>().apply {
            this@asPaymentParty.inArrearsAmount?.let { inArrearsAmount ->
                add(
                    PastDueAmountOption(
                        amount = BigDecimal(inArrearsAmount),
                        date = this@asPaymentParty.inArrearsDate
                    )
                )
            }
            this@asPaymentParty.nextRepaymentAmount?.let { nextRepaymentAmount ->
                add(
                    PaymentDueAmountOption(
                        amount = BigDecimal(nextRepaymentAmount),
                        date = this@asPaymentParty.nextRepaymentDate
                    )
                )
            }
            this@asPaymentParty.outstandingAmount?.let { outstandingAmount ->
                add(
                    PayoffAmountOption(
                        amount = BigDecimal(outstandingAmount),
                        date = null
                    )
                )
            }
        }
    ).asPaymentParty()

    else -> null
}