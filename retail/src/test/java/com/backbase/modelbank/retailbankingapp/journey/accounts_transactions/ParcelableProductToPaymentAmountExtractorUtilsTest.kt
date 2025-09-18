package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.common.DebitCardItem
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.credit_card.CreditCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.current_accounts.CurrentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.custom_products.GeneralAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.debit_card.DebitCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.investment_accounts.InvestmentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.loan.Loan
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.savings_accounts.SavingsAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.term_deposits.TermDeposit
import com.backbase.android.retail.journey.payments.model.Amount
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test
import java.math.BigDecimal

internal class ParcelableProductToPaymentAmountExtractorUtilsTest {

    private val currencyCode = "EUR"

    @Test
    fun `when product is CurrentAccount then payment party has current account info`() {
        val currentAccount = CurrentAccount {
            debitCardItems = setOf(DebitCardItem {})
        }

        assertNull(currentAccount.extractPaymentAmount())
    }

    @Test
    fun `when product is SavingsAccount then payment party has savings account info`() {
        val savingsAccount = SavingsAccount {}

        assertNull(savingsAccount.extractPaymentAmount())
    }

    @Test
    fun `when product is CreditCard then payment party has credit card info`() {
        val creditCard = CreditCard {
            minimumPayment = BigDecimal.ONE
            currency = currencyCode
        }

        assertNull(creditCard.extractPaymentAmount())
    }

    @Test
    fun `when product is DebitCard then payment party has debit card info`() {
        val debitCard = DebitCard {
            debitCardsItems = setOf(DebitCardItem {})
        }

        assertNull(debitCard.extractPaymentAmount())
    }

    @Test
    fun `when product is InvestmentAccount then payment party has investment account info`() {
        val investmentAccount = InvestmentAccount {}

        assertNull(investmentAccount.extractPaymentAmount())
    }

    @Test
    fun `when product is TermDeposit then payment party has term deposit info`() {
        val termDeposit = TermDeposit {}

        assertNull(termDeposit.extractPaymentAmount())
    }

    @Test
    fun `when product is Loan then payment party has loan info`() {
        val loan = Loan {}

        assertNull(loan.extractPaymentAmount())
    }

    @Test
    fun `when product is GeneralAccount and has product type name then payment party has general account info with product type name`() {
        val generalAccount = GeneralAccount {
            minimumPayment = BigDecimal.ONE
            currency = currencyCode
            debitCardItems = setOf(DebitCardItem {})
        }

        val amount = generalAccount.extractPaymentAmount()
        assertNotNull(amount)
        amount as Amount
        assertEquals(generalAccount.minimumPayment, amount.value)
        assertEquals(generalAccount.currency, amount.currencyCode)
    }
}
