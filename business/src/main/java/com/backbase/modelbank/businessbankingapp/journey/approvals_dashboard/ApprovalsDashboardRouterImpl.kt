package com.backbase.modelbank.businessbankingapp.journey.approvals_dashboard

import android.os.Bundle
import androidx.navigation.NavDirections
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardItem
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardItem.Contacts
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardItem.Transfers
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardSection
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardSection.Exceptions
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardSection.MyRequests
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardSection.PendingApprovals
import com.backbase.android.business.journey.approvals_dashboard.navigation.ApprovalsDashboardRoutingDirections
import com.backbase.android.business.journey.approvals_dashboard.router.ApprovalsDashboardRouter
import com.backbase.android.business.journey.common.extensions.setBottomNavigationBehaviour
import com.backbase.android.business.journey.common.navigation.BottomNavigationMode.HIDE
import com.backbase.modelbank.businessbankingapp.R

internal class ApprovalsDashboardRouterImpl(
    private val bundleFactory: () -> Bundle = ::Bundle
) : ApprovalsDashboardRouter() {

    override fun approvalsScreenEnter(
        section: ApprovalsDashboardSection,
        item: ApprovalsDashboardItem
    ): NavDirections? = when (section) {
        is PendingApprovals -> when (item) {
            is Contacts -> contactApprovalsScreenEnter()
            is Transfers -> paymentApprovalsScreenEnter()
            else -> null
        }
        is Exceptions -> null
        is MyRequests -> when (item) {
            is Contacts -> contactRequestedApprovalsScreenEnter()
            else -> null
        }
    }

    private fun contactApprovalsScreenEnter(): NavDirections =
        ApprovalsDashboardRoutingDirections(
            R.id.action_global_to_cmj_pending_approvals_container,
            bundleFactory().apply {
                setBottomNavigationBehaviour(HIDE)
            }
        )

    private fun contactRequestedApprovalsScreenEnter(): NavDirections =
        ApprovalsDashboardRoutingDirections(
            R.id.action_global_to_cmj_my_approvals_container,
            bundleFactory().apply {
                setBottomNavigationBehaviour(HIDE)
            }
        )

    private fun paymentApprovalsScreenEnter(): NavDirections =
        ApprovalsDashboardRoutingDirections(
            R.id.action_global_to_approvals_journey,
            bundleFactory().apply {
                setBottomNavigationBehaviour(HIDE)
            }
        )
}