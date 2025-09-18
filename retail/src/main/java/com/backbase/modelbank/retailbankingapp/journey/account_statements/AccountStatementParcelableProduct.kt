package com.backbase.modelbank.retailbankingapp.journey.account_statements

import com.backbase.android.retail.journey.accounts_and_transactions.AccountModel
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.common.ParcelableProduct
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.credit_card.CreditCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.current_accounts.CurrentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.custom_products.GeneralAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.debit_card.DebitCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.investment_accounts.InvestmentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.loan.Loan
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.savings_accounts.SavingsAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.term_deposits.TermDeposit
import com.backbase.android.retail.journey.accounts_and_transactions.interop_account_statements.toAccountStatementsCreditCard
import com.backbase.android.retail.journey.accounts_and_transactions.interop_account_statements.toAccountStatementsCurrentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.interop_account_statements.toAccountStatementsDebitCard
import com.backbase.android.retail.journey.accounts_and_transactions.interop_account_statements.toAccountStatementsGeneralAccount
import com.backbase.android.retail.journey.accounts_and_transactions.interop_account_statements.toAccountStatementsInvestmentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.interop_account_statements.toAccountStatementsLoan
import com.backbase.android.retail.journey.accounts_and_transactions.interop_account_statements.toAccountStatementsSavingAccount
import com.backbase.android.retail.journey.accounts_and_transactions.interop_account_statements.toAccountStatementsTermDeposit
import com.backbase.android.retail.journey.accountstatements.list.AccountStatementListScreen.Companion.getArgs
import com.backbase.android.retail.journey.accountstatements.models.AccountStatementListArgs
import com.backbase.android.retail.journey.accountstatements.models.products.InsuredStatus
import com.backbase.android.retail.journey.accountstatements.models.AccountModel as StatementsAccount
import com.backbase.android.retail.journey.accountstatements.models.products.ParcelableProduct as StatementParcelableProduct

fun ParcelableProduct?.transformToStatementProduct(): StatementParcelableProduct? {
    return when (this) {
        is CreditCard -> toAccountStatementsCreditCard()
        is CurrentAccount -> toAccountStatementsCurrentAccount()
        is DebitCard -> toAccountStatementsDebitCard()
        is GeneralAccount -> toAccountStatementsGeneralAccount()
        is Loan -> toAccountStatementsLoan()
        is InvestmentAccount -> toAccountStatementsInvestmentAccount()
        is SavingsAccount -> toAccountStatementsSavingAccount()
        is TermDeposit -> toAccountStatementsTermDeposit()
        else -> null
    }
}

fun getStatementListScreenArgs(
    accountModelTransactions: AccountModel,
    product: StatementParcelableProduct?
) = getArgs(
    AccountStatementListArgs {
        accountModel = StatementsAccount {
            id = accountModelTransactions.id
            name = accountModelTransactions.name
            number = accountModelTransactions.number
            amount = accountModelTransactions.amount?.toDouble()
            currencyCode = accountModelTransactions.currencyCode
            insuredStatus = from(accountModelTransactions.insuredStatus.status)
        }
        parcelableProduct = product
    }
)

fun from(insuredStatus: String): InsuredStatus =
    InsuredStatus.entries.firstOrNull { it.status == insuredStatus } ?: InsuredStatus.NOT_APPLICABLE
