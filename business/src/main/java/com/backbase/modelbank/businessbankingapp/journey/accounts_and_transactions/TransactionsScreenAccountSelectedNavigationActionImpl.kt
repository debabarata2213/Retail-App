package com.backbase.modelbank.businessbankingapp.journey.accounts_and_transactions

import androidx.core.os.bundleOf
import androidx.navigation.NavController
import com.backbase.modelbank.businessbankingapp.R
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
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenAccountSelectedExitNavigationParams
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.TransactionsScreenAccountSelectedNavigationAction
import com.backbase.android.retail.journey.accountstatements.AccountStatementsJourney
import com.backbase.android.retail.journey.accountstatements.list.AccountStatementListScreen
import com.backbase.android.retail.journey.accountstatements.models.AccountStatementListArgs

class TransactionsScreenAccountSelectedNavigationActionImpl(private val navController: NavController) :
    TransactionsScreenAccountSelectedNavigationAction {

    override fun navigate(transactionsScreenParams: TransactionsScreenAccountSelectedExitNavigationParams) {
        val accountModelTransactions = transactionsScreenParams.accountModel
        val product = getParcelableProduct(transactionsScreenParams.parcelableProduct)
        val listScreenArgs = AccountStatementListScreen.getArgs(
            AccountStatementListArgs {
                accountModel =
                    com.backbase.android.retail.journey.accountstatements.models.AccountModel {
                        id = accountModelTransactions.id
                        name = accountModelTransactions.name
                        number = accountModelTransactions.number
                        amount = accountModelTransactions.amount?.toDouble()
                        currencyCode = accountModelTransactions.currencyCode
                    }
                parcelableProduct = product
            }
        )

        navController.navigate(
            R.id.action_accountTransactions_to_accountStatementsJourney,
            bundleOf(AccountStatementsJourney.START_DESTINATION_ARGS to listScreenArgs)
        )
    }

    private fun getParcelableProduct(parcelableProduct: ParcelableProduct?): com.backbase.android.retail.journey.accountstatements.models.products.ParcelableProduct? {
        return when (parcelableProduct) {
            is CreditCard -> {
                parcelableProduct.toAccountStatementsCreditCard()
            }

            is CurrentAccount -> {
                parcelableProduct.toAccountStatementsCurrentAccount()
            }

            is DebitCard -> {
                parcelableProduct.toAccountStatementsDebitCard()
            }

            is GeneralAccount -> {
                parcelableProduct.toAccountStatementsGeneralAccount()
            }

            is Loan -> {
                parcelableProduct.toAccountStatementsLoan()
            }

            is InvestmentAccount -> {
                parcelableProduct.toAccountStatementsInvestmentAccount()
            }

            is SavingsAccount -> {
                parcelableProduct.toAccountStatementsSavingAccount()
            }

            is TermDeposit -> {
                parcelableProduct.toAccountStatementsTermDeposit()
            }

            else -> null
        }
    }
}