package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab

import android.os.Bundle
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.AccountsAndTransactionsConfiguration
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.loans.ExtraLoanInfo
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.product_summary_dtos.credit_card.CreditCard
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.quick_actions.QuickActionButtonNavigationActionParams
import com.backbase.android.retail.journey.payments.PaymentJourneyArguments
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.TestObjects
import io.mockk.Runs
import io.mockk.confirmVerified
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import io.mockk.verify
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.koin.java.KoinJavaComponent

/**
 * Created by Backbase RnD BV on 21/11/2024.
 */
class PaymentNavigationActionTest {

    lateinit var navController: NavController
    private val paymentsJourneyArgs: PaymentJourneyArguments by lazy {
        PaymentJourneyArguments {}
    }
    private val paymentArgsProvider: PaymentArgProvider by lazy {
        PaymentArgProvider { _, _ -> paymentsJourneyArgs }
    }
    private val navResId: Int = 1
    private val configuration = AccountsAndTransactionsConfiguration { }
    private val appRouting: AppRouting by lazy {
        mockk {
            every { getNavController() } returns navController
        }
    }

    @Before
    fun beforeTests() {
        mockkStatic(KoinJavaComponent::class)
        every { KoinJavaComponent.getKoin() } returns mockk()
        every { KoinJavaComponent.getKoin().get<NavController>() } returns mockk()
        every {
            KoinJavaComponent.getKoin().get<NavController>().navigate(any<Int>(), any<Bundle>())
        } just Runs
        navController = KoinJavaComponent.getKoin().get<NavController>()
    }

    @After
    fun afterTests() {
        unmockkStatic(KoinJavaComponent::class)
    }

    @Test
    fun navigate_whenArgsHaveTheSupportedKindAndRequiredValues_thenNavToDestination() {

        val paymentNavigationAction = PaymentNavigationAction(
            appRouting, navResId, paymentArgsProvider
        )
        val navParams = QuickActionButtonNavigationActionParams {
            journeyConfiguration = configuration
            product = CreditCard {
                id = TestObjects.ID
                displayName = TestObjects.DISPLAY_NAME
            }
        }
        paymentNavigationAction.navigate(mockk<NavController>(), navParams)
        verify(exactly = 1) {
            navController.navigate(
                navResId,
                any() // cannot properly test android.os.Bundle
            )
        }
        confirmVerified(navController)
    }

    @Test
    fun navigate_whenArgsHaveTheSupportedKindButLackRequiredValues_thenDoNotNavToDestination() {
        val paymentNavigationAction = PaymentNavigationAction(
            appRouting, navResId, paymentArgsProvider
        )
        val navParams = QuickActionButtonNavigationActionParams {
            journeyConfiguration = configuration
            product = CreditCard {}
        }
        paymentNavigationAction.navigate(mockk<NavController>(), navParams)
        verify(exactly = 0) {
            navController.navigate(any<Int>(), any<Bundle>())
        }
        confirmVerified(navController)
    }

    @Test
    fun navigate_whenArgsHaveExtraLoanInfoWithLoanPaymentAction_thenNavToDestination() {
        val paymentNavigationAction = PaymentNavigationAction(
            appRouting, R.id.action_global_paymentJourney_payLoan, paymentArgsProvider
        )
        val navParams = QuickActionButtonNavigationActionParams {
            journeyConfiguration = configuration
            product = ExtraLoanInfo {
                id = TestObjects.ID
                loanType = "Some loan type"
                alias = TestObjects.DISPLAY_NAME
                accountNumber = "1234"
                currencyCode = TestObjects.CURRENCY
                outstandingAmount = TestObjects.AVAILABLE_BALANCE_STR
                inArrearsAmount = TestObjects.BOOKED_BALANCE_STR
                nextRepaymentAmount = TestObjects.AVAILABLE_BALANCE_STR
            }
        }
        paymentNavigationAction.navigate(mockk<NavController>(), navParams)
        verify(exactly = 1) {
            navController.navigate(
                R.id.action_global_paymentJourney_payLoan,
                any() // cannot properly test android.os.Bundle
            )
        }
        confirmVerified(navController)
    }

    @Test
    fun navigate_whenArgsHaveExtraLoanInfoWithLoanAdvancePaymentAction_thenNavToDestination() {
        val paymentNavigationAction = PaymentNavigationAction(
            appRouting, R.id.action_global_paymentJourney_payLoanAdvance, paymentArgsProvider
        )
        val navParams = QuickActionButtonNavigationActionParams {
            journeyConfiguration = configuration
            product = ExtraLoanInfo {
                id = TestObjects.ID
                loanType = "Some loan type"
                alias = TestObjects.DISPLAY_NAME
                accountNumber = "1234"
                currencyCode = TestObjects.CURRENCY
                outstandingAmount = TestObjects.AVAILABLE_BALANCE_STR
                inArrearsAmount = TestObjects.BOOKED_BALANCE_STR
                nextRepaymentAmount = TestObjects.AVAILABLE_BALANCE_STR
            }
        }
        paymentNavigationAction.navigate(mockk<NavController>(), navParams)
        verify(exactly = 1) {
            navController.navigate(
                R.id.action_global_paymentJourney_payLoanAdvance,
                any() // cannot properly test android.os.Bundle
            )
        }
        confirmVerified(navController)
    }

    @Test
    fun navigate_givenPayLoan_whenArgsHaveExtraLoanInfoWithoutAlias_thenDoNotNavToDestination() {
        val journeyNavController: NavController = mockk()
        val params = QuickActionButtonNavigationActionParams {
            this.product = ExtraLoanInfo {
                id = TestObjects.ID
                loanType = "Some loan type"
                alias = null
            }
            this.journeyConfiguration = AccountsAndTransactionsConfiguration {}
            this.legacyAction = null
        }
        val paymentNavigationAction = PaymentNavigationAction(
            appRouting, R.id.action_global_paymentJourney_payLoan, paymentArgsProvider
        )
        paymentNavigationAction.navigate(journeyNavController, params)
        verify(exactly = 0) {
            navController.navigate(
                any<Int>(), // no nav should take place at all, for any
                any() // cannot properly test android.os.Bundle
            )
        }
        confirmVerified(navController)
        confirmVerified(journeyNavController)
    }

    @Test
    fun navigate_givenLoanAdvance_whenArgsHaveExtraLoanInfoWithoutAlias_thenDoNotNavToDestination() {
        val journeyNavController: NavController = mockk()
        val params = QuickActionButtonNavigationActionParams {
            this.product = ExtraLoanInfo {
                id = TestObjects.ID
                loanType = "Some loan type"
                alias = null
            }
            this.journeyConfiguration = AccountsAndTransactionsConfiguration {}
            this.legacyAction = null
        }
        val paymentNavigationAction = PaymentNavigationAction(
            appRouting, R.id.action_global_paymentJourney_payLoanAdvance, paymentArgsProvider
        )
        paymentNavigationAction.navigate(journeyNavController, params)
        verify(exactly = 0) {
            navController.navigate(
                any<Int>(), // no nav should take place at all, for any
                any() // cannot properly test android.os.Bundle
            )
        }
        confirmVerified(navController)
        confirmVerified(journeyNavController)
    }

    @Test
    fun navigate_givenNondescriptAction_whenArgsHaveExtraLoanInfoWithoutAlias_thenDoNotNavToDestination() {
        val journeyNavController: NavController = mockk()
        val params = QuickActionButtonNavigationActionParams {
            this.product = ExtraLoanInfo {
                id = TestObjects.ID
                loanType = "Some loan type"
                alias = null
            }
            this.journeyConfiguration = AccountsAndTransactionsConfiguration {}
            this.legacyAction = null
        }
        val paymentNavigationAction = PaymentNavigationAction(
            appRouting,
            R.id.action_global_paymentJourney_transfer,
            paymentArgsProvider // transfer = nondescript in this case
        )
        paymentNavigationAction.navigate(journeyNavController, params)
        verify(exactly = 0) {
            navController.navigate(
                any<Int>(), // no nav should take place at all, for any
                any() // cannot properly test android.os.Bundle
            )
        }
        confirmVerified(navController)
        confirmVerified(journeyNavController)
    }
}