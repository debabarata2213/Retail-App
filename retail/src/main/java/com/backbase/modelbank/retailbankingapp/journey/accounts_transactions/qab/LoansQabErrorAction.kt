/*
 * Created by Backbase R&D B.V. on 12/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab

import android.view.View
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.quick_actions.QuickActionButtonErrorAction
import com.backbase.android.retail.journey.payments.PaymentJourney
import com.google.android.material.snackbar.Snackbar

/**
 * An action to display a SnackBar whenever a Loans QAB doesn't have enough information to
 * meet the necessary criteria of launching [PaymentJourney] form screen.
 */
internal object LoansQabErrorAction : QuickActionButtonErrorAction {

    override fun onError(
        view: View,
        errorMessage: CharSequence?,
        actionTitle: CharSequence?,
        onUserAction: () -> Unit
    ) {
        errorMessage?.let { message ->
            Snackbar.make(view, message, Snackbar.LENGTH_INDEFINITE)
                .setAction(actionTitle) { onUserAction() }
                .show()
        }
    }
}
