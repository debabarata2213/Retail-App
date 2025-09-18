/*
 * Created by Backbase R&D B.V. on 12/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab

import androidx.annotation.IdRes
import androidx.core.os.bundleOf
import androidx.navigation.NavController
import com.backbase.android.app.AppRouting
import com.backbase.modelbank.retailbankingapp.journey.movemoney.family.showFamilyTransferPaymentOptions
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.quick_actions.QuickActionButtonNavigationAction
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.quick_actions.QuickActionButtonNavigationActionParams
import com.backbase.android.retail.journey.payments.PaymentJourney
import com.backbase.android.retail.journey.payments.PaymentJourneyType
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.PaymentGoal
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.asPaymentParty
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.extractPaymentAmount
import com.backbase.android.retail.journey.payments.model.Amount
import com.backbase.android.retail.journey.payments.model.PaymentParty
import com.backbase.modelbank.retailbankingapp.journey.households.isAdultInHouseholdContext

/**
 * A [QuickActionButtonNavigationAction] that navigates to the destination of [paymentAction] using [NavController].
 * Passes the args provided by [paymentArgsProvider] to the destination of [paymentAction].
 * Important: expects the destination to be [PaymentJourney].
 *
 * @property appRouter The [AppRouting] instance used to navigate within the application.
 * @property paymentAction the id of the action that takes the user to the destination.
 * @property paymentArgsProvider the provider of nav args.
 */
internal class PaymentNavigationAction(
    private val appRouter: AppRouting,
    @IdRes private val paymentAction: Int,
    private val paymentArgsProvider: PaymentArgProvider
) : QuickActionButtonNavigationAction {

    override fun navigate(
        navController: NavController,
        params: QuickActionButtonNavigationActionParams,
    ) {
        val amount = params.product.extractPaymentAmount()
        params.product.asPaymentParty()?.let { paymentParty ->
            when (paymentAction) {
                R.id.action_global_paymentJourney_payLoan -> {
                    val paymentParty =
                        params.product.asPaymentParty(goal = PaymentGoal.PayLoan) ?: return
                    appRouter.getNavController().navigate(
                        paymentAction,
                        bundleOf(
                            PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.Loan,
                            PaymentJourney.PAYMENT_JOURNEY_ARGS to paymentArgsProvider.provide(
                                paymentParty,
                                amount
                            )
                        )
                    )
                }

                R.id.action_global_paymentJourney_payLoanAdvance -> {
                    val paymentParty =
                        params.product.asPaymentParty(goal = PaymentGoal.LoanAdvance) ?: return
                    appRouter.getNavController().navigate(
                        paymentAction,
                        bundleOf(
                            PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.LoanAdvance,
                            PaymentJourney.PAYMENT_JOURNEY_ARGS to paymentArgsProvider.provide(
                                paymentParty,
                                amount
                            )
                        )
                    )
                }
                R.id.action_global_paymentJourney_transfer -> {
                    performActionBasedOnUserEntitlements(
                        appRouter.getNavController(),
                        paymentParty,
                        amount
                    )
                }
                else -> {
                    val paymentParty =
                        params.product.asPaymentParty(goal = PaymentGoal.Unknown) ?: return
                    appRouter.getNavController().navigate(
                        paymentAction,
                        bundleOf(
                            PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.A2A,
                            PaymentJourney.PAYMENT_JOURNEY_ARGS to paymentArgsProvider.provide(
                                paymentParty,
                                amount
                            )
                        )
                    )
                }
            }
        }
    }

    private fun performActionBasedOnUserEntitlements(
        navController: NavController,
        paymentParty: PaymentParty,
        amount: Amount?
    ) {
        when {
            isAdultInHouseholdContext() -> {
                navController.showFamilyTransferPaymentOptions(
                    R.id.action_global_familyTransferOptionsDialog,
                    paymentParty
                )
            }
            else -> {
                navController.navigate(
                    paymentAction,
                    bundleOf(
                        PaymentJourney.PAYMENT_JOURNEY_TYPE to PaymentJourneyType.A2A,
                        PaymentJourney.PAYMENT_JOURNEY_ARGS to paymentArgsProvider.provide(
                            paymentParty,
                            amount
                        )
                    )
                )
            }
        }
    }
}
