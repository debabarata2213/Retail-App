package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.qab

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.quick_actions.AccountsQuickNavAction
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.quick_actions.AccountsQuickNavActionParams
import com.backbase.modelbank.retailbankingapp.R

/**
 * An implementation of [AccountsQuickNavAction] that navigates to the direct deposit switch screen.
 *
 * @property appRouting The [AppRouting] instance used to navigate to the direct deposit switch screen.
 */
internal class DirectDepositSwitchQuickNavAction(
    private val appRouting: AppRouting,
) : AccountsQuickNavAction {

    override fun navigate(params: AccountsQuickNavActionParams) {
        appRouting.getNavController().navigate(R.id.action_to_direct_deposit_switch)
    }
}
