package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import com.backbase.android.retail.journey.accounts_and_transactions.accounts.loans.ExtraLoanInfo
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.credit_card.CreditCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.current_accounts.CurrentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.custom_products.GeneralAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.debit_card.DebitCard
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.investment_accounts.InvestmentAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.loan.Loan
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.savings_accounts.SavingsAccount
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.term_deposits.TermDeposit
import com.backbase.android.retail.journey.payments.model.Balance
import com.backbase.android.retail.journey.payments.model.MinimumAmountOption
import com.backbase.android.retail.journey.payments.model.OutstandingAmountOption
import com.backbase.android.retail.journey.payments.model.PaymentParty
import com.backbase.android.retail.journey.payments.model.PaymentPartyType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.math.BigDecimal

internal class ParcelableProductToPaymentPartyConverterTest {

    @Test
    fun `when product is CurrentAccount then payment party has current account info`() {

        val currentAccount = CurrentAccount {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            creditLimit = TestObjects.CREDIT_LIMIT_STR
            currency = TestObjects.CURRENCY
            debitCardItems = TestObjects.DEBIT_CARD_ITEMS
        }

        val paymentParty = currentAccount.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(currentAccount.id, paymentParty.id)
        assertEquals(currentAccount.displayName, paymentParty.name)
        assertEquals(
            currentAccount.availableBalance!!.toBigDecimal(),
            availableFunds.availableBalance
        )
        assertEquals(currentAccount.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertNull(availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.CurrentAccount, paymentParty.paymentPartyType)
        assertEquals(currentAccount.currency, paymentParty.currencyCode)
    }

    @Test
    fun `when product is SavingsAccount then payment party has savings account info`() {

        val savingsAccount = SavingsAccount {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            currency = TestObjects.CURRENCY
        }

        val paymentParty = savingsAccount.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(savingsAccount.id, paymentParty.id)
        assertEquals(savingsAccount.displayName, paymentParty.name)
        assertEquals(
            savingsAccount.availableBalance!!.toBigDecimal(),
            availableFunds.availableBalance
        )
        assertEquals(savingsAccount.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertNull(availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.SavingsAccount, paymentParty.paymentPartyType)
        assertEquals(savingsAccount.currency, paymentParty.currencyCode)
    }

    @Test
    fun `when product is CreditCard then payment party has credit card info`() {

        val creditCard = CreditCard {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            remainingCredit = TestObjects.CREDIT_LIMIT_STR.toBigDecimal()
            currency = TestObjects.CURRENCY
        }

        val paymentParty = creditCard.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(creditCard.id, paymentParty.id)
        assertEquals(creditCard.displayName, paymentParty.name)
        assertEquals(creditCard.availableBalance!!.toBigDecimal(), availableFunds.availableBalance)
        assertEquals(creditCard.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertEquals(creditCard.remainingCredit, availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.CreditCard, paymentParty.paymentPartyType)
        assertEquals(creditCard.currency, paymentParty.currencyCode)
    }

    @Test
    fun `when product is CreditCard without amount options then payment party has credit card info without amount options`() {

        val creditCard = CreditCard {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            remainingCredit = TestObjects.CREDIT_LIMIT_STR.toBigDecimal()
            currency = TestObjects.CURRENCY
        }

        val paymentParty = creditCard.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(creditCard.id, paymentParty.id)
        assertEquals(creditCard.displayName, paymentParty.name)
        assertEquals(creditCard.availableBalance!!.toBigDecimal(), availableFunds.availableBalance)
        assertEquals(creditCard.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertEquals(creditCard.remainingCredit, availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.CreditCard, paymentParty.paymentPartyType)
        assertEquals(creditCard.currency, paymentParty.currencyCode)
        assertTrue(paymentParty.amountOptions?.isEmpty() ?: false)
    }

    @Test
    fun `when product is CreditCard with minimum amount option then payment party has credit card info with minimum amount options`() {

        val creditCard = CreditCard {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            remainingCredit = TestObjects.CREDIT_LIMIT_STR.toBigDecimal()
            currency = TestObjects.CURRENCY
            minimumPayment = BigDecimal.TEN
        }

        val paymentParty = creditCard.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(creditCard.id, paymentParty.id)
        assertEquals(creditCard.displayName, paymentParty.name)
        assertEquals(creditCard.availableBalance!!.toBigDecimal(), availableFunds.availableBalance)
        assertEquals(creditCard.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertEquals(creditCard.remainingCredit, availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.CreditCard, paymentParty.paymentPartyType)
        assertEquals(creditCard.currency, paymentParty.currencyCode)
        assertTrue(paymentParty.amountOptions?.isNotEmpty() ?: false)
        assertEquals(paymentParty.amountOptions?.first(), MinimumAmountOption(BigDecimal.TEN, null))
    }

    @Test
    fun `when product is CreditCard with outstanding amount option then payment party has credit card info with outstanding amount options`() {

        val creditCard = CreditCard {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            remainingCredit = TestObjects.CREDIT_LIMIT_STR.toBigDecimal()
            currency = TestObjects.CURRENCY
            outstandingPayment = BigDecimal.TEN
        }

        val paymentParty = creditCard.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(creditCard.id, paymentParty.id)
        assertEquals(creditCard.displayName, paymentParty.name)
        assertEquals(creditCard.availableBalance!!.toBigDecimal(), availableFunds.availableBalance)
        assertEquals(creditCard.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertEquals(creditCard.remainingCredit, availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.CreditCard, paymentParty.paymentPartyType)
        assertEquals(creditCard.currency, paymentParty.currencyCode)
        assertTrue(paymentParty.amountOptions?.isNotEmpty() ?: false)
        assertEquals(
            paymentParty.amountOptions?.first(),
            OutstandingAmountOption(BigDecimal.TEN, null)
        )
    }

    @Test
    fun `when product is CreditCard without remainingCredit then payment party has credit card info without remaining credit`() {

        val creditCard = CreditCard {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            remainingCredit = null
            currency = TestObjects.CURRENCY
        }

        val paymentParty = creditCard.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(creditCard.id, paymentParty.id)
        assertEquals(creditCard.displayName, paymentParty.name)
        assertEquals(creditCard.availableBalance!!.toBigDecimal(), availableFunds.availableBalance)
        assertEquals(creditCard.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertNull(availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.CreditCard, paymentParty.paymentPartyType)
        assertEquals(creditCard.currency, paymentParty.currencyCode)
    }

    @Test
    fun `when product is DebitCard then payment party has debit card info`() {

        val debitCard = DebitCard {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            debitCardsItems = TestObjects.DEBIT_CARD_ITEMS
        }

        val paymentParty = debitCard.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(debitCard.id, paymentParty.id)
        assertEquals(debitCard.displayName, paymentParty.name)
        assertNull(availableFunds.availableBalance)
        assertNull(availableFunds.bookedBalance)
        assertNull(availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.DebitCard, paymentParty.paymentPartyType)
        assertNull(paymentParty.currencyCode)
    }

    @Test
    fun `when product is InvestmentAccount then payment party has investment account info`() {

        val investmentAccount = InvestmentAccount {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            currency = TestObjects.CURRENCY
        }

        val paymentParty = investmentAccount.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(investmentAccount.id, paymentParty.id)
        assertEquals(investmentAccount.displayName, paymentParty.name)
        assertNull(availableFunds.availableBalance)
        assertNull(availableFunds.bookedBalance)
        assertNull(availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.InvestmentAccount, paymentParty.paymentPartyType)
        assertEquals(investmentAccount.currency, paymentParty.currencyCode)
    }

    @Test
    fun `when product is TermDeposit then payment party has term deposit info`() {

        val termDeposit = TermDeposit {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            currency = TestObjects.CURRENCY
        }

        val paymentParty = termDeposit.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(termDeposit.id, paymentParty.id)
        assertEquals(termDeposit.displayName, paymentParty.name)
        assertNull(availableFunds.availableBalance)
        assertEquals(termDeposit.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertNull(availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.TermDeposit, paymentParty.paymentPartyType)
        assertEquals(termDeposit.currency, paymentParty.currencyCode)
    }

    @Test
    fun `when product is Loan then payment party has loan info`() {

        val loan = Loan {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            currency = TestObjects.CURRENCY
        }

        val paymentParty = loan.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(loan.id, paymentParty.id)
        assertEquals(loan.displayName, paymentParty.name)
        assertNull(availableFunds.availableBalance)
        assertEquals(loan.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertNull(availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.Loan, paymentParty.paymentPartyType)
        assertEquals(loan.currency, paymentParty.currencyCode)
    }

    @Test
    fun `when product is ExtraLoanInfo and goal is Unknown then payment party has extra loan info with outstandingAmount`() {

        val loan = ExtraLoanInfo {
            id = TestObjects.ID
            loanType = "LineOfCredit"
            alias = TestObjects.DISPLAY_NAME
            accountNumber = "12345"
            currencyCode = TestObjects.CURRENCY
            outstandingAmount = "120"
            inArrearsAmount = "20"
        }

        val paymentParty = loan.asPaymentParty(goal = PaymentGoal.Unknown)
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(loan.id, paymentParty.id)
        assertEquals(loan.alias, paymentParty.name)
        assertNull(availableFunds.availableBalance)
        assertNotNull(availableFunds.outstandingAmount)
        assertEquals(loan.outstandingAmount!!.toBigDecimal(), availableFunds.outstandingAmount)
        assertNull(availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.Loan, paymentParty.paymentPartyType)
        assertEquals(loan.currencyCode, paymentParty.currencyCode)
    }

    @Test
    fun `when product is ExtraLoanInfo and goal is LoanAdvance then payment party has extra loan info with availableBalance`() {

        val loan = ExtraLoanInfo {
            id = TestObjects.ID
            loanType = "LineOfCredit"
            alias = TestObjects.DISPLAY_NAME
            accountNumber = "12345"
            currencyCode = TestObjects.CURRENCY
            availableBalance = "120"
            inArrearsAmount = "20"
        }

        val paymentParty = loan.asPaymentParty(goal = PaymentGoal.LoanAdvance)
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(loan.id, paymentParty.id)
        assertEquals(loan.alias, paymentParty.name)
        assertNull(availableFunds.outstandingAmount)
        assertNotNull(availableFunds.availableBalance)
        assertEquals(loan.availableBalance!!.toBigDecimal(), availableFunds.availableBalance)
        assertNull(availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.Loan, paymentParty.paymentPartyType)
        assertEquals(loan.currencyCode, paymentParty.currencyCode)
    }

    @Test
    fun `when product is ExtraLoanInfo without alias then it cannot be mapped to payment party`() {

        val loan = ExtraLoanInfo {
            id = TestObjects.ID
            loanType = "LineOfCredit"
            alias = null
        }

        val paymentParty = loan.asPaymentParty(goal = PaymentGoal.PayLoan)
        assertNull(paymentParty)
    }

    @Test
    fun `when product is ExtraLoanInfo and goal is PayLoan then payment party has extra loan info with outstandingAmount`() {

        val loan = ExtraLoanInfo {
            id = TestObjects.ID
            loanType = "LineOfCredit"
            alias = TestObjects.DISPLAY_NAME
            accountNumber = "12345"
            currencyCode = TestObjects.CURRENCY
            outstandingAmount = "110"
            inArrearsAmount = "15"
        }

        val paymentParty = loan.asPaymentParty(goal = PaymentGoal.PayLoan)
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(loan.id, paymentParty.id)
        assertEquals(loan.alias, paymentParty.name)
        assertNull(availableFunds.availableBalance)
        assertNotNull(availableFunds.outstandingAmount)
        assertEquals(loan.outstandingAmount!!.toBigDecimal(), availableFunds.outstandingAmount)
        assertNull(availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.Loan, paymentParty.paymentPartyType)
        assertEquals(loan.currencyCode, paymentParty.currencyCode)
    }

    @Test
    fun `when product is GeneralAccount and has product type name then payment party has general account info with product type name`() {

        val generalAccount = GeneralAccount {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            remainingCredit = TestObjects.CREDIT_LIMIT_STR.toBigDecimal()
            currency = TestObjects.CURRENCY
            productTypeName = TestObjects.PRODUCT_TYPE_NAME
            debitCardItems = TestObjects.DEBIT_CARD_ITEMS
        }

        val paymentParty = generalAccount.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(generalAccount.id, paymentParty.id)
        assertEquals(generalAccount.displayName, paymentParty.name)
        assertEquals(
            generalAccount.availableBalance!!.toBigDecimal(),
            availableFunds.availableBalance
        )
        assertEquals(generalAccount.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertEquals(generalAccount.remainingCredit, availableFunds.remainingCredit)
        assertEquals(
            PaymentPartyType.GeneralAccount(generalAccount.productTypeName!!),
            paymentParty.paymentPartyType
        )
        assertEquals(generalAccount.currency, paymentParty.currencyCode)
    }

    @Test
    fun `when product is GeneralAccount without remainingCredit then payment party has general account info without remaining credit`() {

        val generalAccount = GeneralAccount {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            remainingCredit = null
            currency = TestObjects.CURRENCY
            productTypeName = TestObjects.PRODUCT_TYPE_NAME
            debitCardItems = TestObjects.DEBIT_CARD_ITEMS
        }

        val paymentParty = generalAccount.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(generalAccount.id, paymentParty.id)
        assertEquals(generalAccount.displayName, paymentParty.name)
        assertEquals(
            generalAccount.availableBalance!!.toBigDecimal(),
            availableFunds.availableBalance
        )
        assertEquals(generalAccount.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertNull(availableFunds.remainingCredit)
        assertEquals(
            PaymentPartyType.GeneralAccount(generalAccount.productTypeName!!),
            paymentParty.paymentPartyType
        )
        assertEquals(generalAccount.currency, paymentParty.currencyCode)
    }

    @Test
    fun `when product is GeneralAccount and has no product type name then payment party has general account info without product type name`() {

        val generalAccount = GeneralAccount {
            id = TestObjects.ID
            displayName = TestObjects.DISPLAY_NAME
            availableBalance = TestObjects.AVAILABLE_BALANCE_STR
            bookedBalance = TestObjects.BOOKED_BALANCE_STR
            remainingCredit = TestObjects.CREDIT_LIMIT_STR.toBigDecimal()
            currency = TestObjects.CURRENCY
            productTypeName = null
            debitCardItems = TestObjects.DEBIT_CARD_ITEMS
        }

        val paymentParty = generalAccount.asPaymentParty()
        assertNotNull(paymentParty)
        paymentParty as PaymentParty
        val availableFunds = paymentParty.availableFunds
        assertNotNull(availableFunds)
        availableFunds as Balance

        assertEquals(generalAccount.id, paymentParty.id)
        assertEquals(generalAccount.displayName, paymentParty.name)
        assertEquals(
            generalAccount.availableBalance!!.toBigDecimal(),
            availableFunds.availableBalance
        )
        assertEquals(generalAccount.bookedBalance!!.toBigDecimal(), availableFunds.bookedBalance)
        assertEquals(generalAccount.remainingCredit, availableFunds.remainingCredit)
        assertEquals(PaymentPartyType.GeneralAccount(""), paymentParty.paymentPartyType)
        assertEquals(generalAccount.currency, paymentParty.currencyCode)
    }
}