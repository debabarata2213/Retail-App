/*
 * Created by Backbase R&D B.V. on 12/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import androidx.annotation.VisibleForTesting
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.common.ParcelableProduct
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.credit_card.CreditCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.current_accounts.CurrentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.custom_products.GeneralAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.debit_card.DebitCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.investment_accounts.InvestmentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.loan.Loan
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.savings_accounts.SavingsAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.term_deposits.TermDeposit
import com.backbase.android.retail.journey.payments.model.Amount
import java.math.BigDecimal

/**
 * Container of the minimum payment amount and currency code.
 *
 * @property minimumPayment the minimum amount of money that a given [ParcelableProduct] can pay.
 * @property currencyCode the ISO-4217 currency code of [minimumPayment].
 */
@VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
internal class OptionalAmount(
    val minimumPayment: BigDecimal?,
    val currencyCode: String?
) {

    /**
     * Converts the current container to an [Amount] if applicable.
     *
     * @return the respective [Amount] or `null` if any of [minimumPayment] or [currencyCode] is `null`.
     */
    fun asAmount() =
        if (minimumPayment == null || currencyCode == null)
            null
        else
            Amount(minimumPayment, currencyCode)
}

/**
 * Extracts the minimum payable [Amount] from the [ParcelableProduct].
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
 *
 * @return the min [Amount] to be payed. [Amount.value] and [Amount.currencyCode] is determined respectively by:
 * * [GeneralAccount.minimumPayment] and [GeneralAccount.currency] for [GeneralAccount] receivers. `null` if any of these fields is `null`.
 * * `null` for all other receivers (product kinds).
 */
fun ParcelableProduct.extractPaymentAmount(): Amount? = when (this) {
    is CurrentAccount -> null
    is SavingsAccount -> null
    is CreditCard -> null
    is DebitCard -> null
    is InvestmentAccount -> null
    is TermDeposit -> null
    is Loan -> null
    is GeneralAccount -> OptionalAmount(minimumPayment, currency).asAmount()
    else -> null
}
