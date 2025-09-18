/*
 * Created by Backbase R&D B.V. on 12/09/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.accounts_transactions

import com.backbase.android.app.AppRouting
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.manage_accounts.edit_accounts.EditAccountsNavigationUp

/**
 * Transaction screen navigation up from edit accounts screen in accounts bottom navigation tab.
 *
 * @property appRouting instance of [AppRouting].
 */
internal class EditAccountsNavigationUpImpl(
    private val appRouting: AppRouting,
) : EditAccountsNavigationUp {

    override fun navigate() {
        appRouting.getNavController().popBackStack()
    }
}
