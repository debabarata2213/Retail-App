package com.backbase.modelbank.businessbankingapp.journey.approvals_dashboard

import android.os.Bundle
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardItem.Contacts
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardItem.Transfers
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardSection.MyRequests
import com.backbase.android.business.journey.approvals_dashboard.config.model.ApprovalsDashboardSection.PendingApprovals
import com.backbase.android.business.journey.approvals_dashboard.navigation.ApprovalsDashboardRoutingDirections
import com.backbase.android.business.journey.common.extensions.setBottomNavigationBehaviour
import com.backbase.android.business.journey.common.navigation.BottomNavigationMode.HIDE
import com.backbase.modelbank.businessbankingapp.R
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Assert.assertEquals
import org.junit.Test

class ApprovalsDashboardRouterImplTest {

    private val bundleFactoryMock = mockk<() -> Bundle>()

    private val tested = ApprovalsDashboardRouterImpl(
        bundleFactoryMock
    )

    @Test
    fun `returns pending contacts approvals screen entry directions`() {
        val section = PendingApprovals
        val item = Contacts
        val args = mockk<Bundle>(relaxed = true)
        val expected = ApprovalsDashboardRoutingDirections(
            R.id.action_global_to_cmj_pending_approvals_container,
            args
        )

        every { bundleFactoryMock() } returns args

        val result = tested.approvalsScreenEnter(section, item)

        verify { args.setBottomNavigationBehaviour(HIDE) }
        assertEquals(expected, result)
    }

    @Test
    fun `returns pending transfer approvals screen entry directions`() {
        val section = PendingApprovals
        val item = Transfers
        val args = mockk<Bundle>(relaxed = true)
        val expected = ApprovalsDashboardRoutingDirections(
            R.id.action_global_to_approvals_journey,
            args
        )

        every { bundleFactoryMock() } returns args

        val result = tested.approvalsScreenEnter(section, item)

        verify { args.setBottomNavigationBehaviour(HIDE) }
        assertEquals(expected, result)
    }

    @Test
    fun `returns requested contacts approvals screen entry directions`() {
        val section = MyRequests
        val item = Contacts
        val args = mockk<Bundle>(relaxed = true)
        val expected = ApprovalsDashboardRoutingDirections(
            R.id.action_global_to_cmj_my_approvals_container,
            args
        )

        every { bundleFactoryMock() } returns args

        val result = tested.approvalsScreenEnter(section, item)

        verify { args.setBottomNavigationBehaviour(HIDE) }
        assertEquals(expected, result)
    }
}