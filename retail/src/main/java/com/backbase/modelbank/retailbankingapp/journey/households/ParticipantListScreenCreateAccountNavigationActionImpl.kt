/**
 * Created by Backbase R&D B.V. on 18/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.households

import android.content.Intent
import android.net.Uri
import com.backbase.android.app.AppRouting
import com.backbase.android.flow.selector.ui.FlowSelectorActivity
import com.backbase.android.retail.journey.households.participant.ParticipantListScreenCreateAccountNavigationAction

/**
 * Navigate [navigate] action when user click on New child’s account button
 */
class ParticipantListScreenCreateAccountNavigationActionImpl(
    private val appRouting: AppRouting
) : ParticipantListScreenCreateAccountNavigationAction {

    override fun navigate(startActivityForResultCallback: (Intent) -> Unit) {
        val intent =
            Intent(appRouting.getNavController().context, FlowSelectorActivity::class.java).apply {
                this.data = Uri.parse("flow://family-banking-onboarding")
            }
        startActivityForResultCallback(intent)
    }
}