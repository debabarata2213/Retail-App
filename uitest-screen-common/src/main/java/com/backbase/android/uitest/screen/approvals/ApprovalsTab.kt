package com.backbase.android.uitest.screen.approvals

import android.view.View
import com.backbase.android.business.journey.approvals_dashboard.R
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object ApprovalsTab : Screen<ApprovalsTab>() {
    fun hasPendingApprovalsForTransfers() {
        pendingApprovalTypeWithIdIsDisplayed(TRANSFERS_POSITION)
    }

    fun hasPendingApprovalsForContacts() {
        pendingApprovalTypeWithIdIsDisplayed(CONTACTS_IN_PENDING_APPROVALS_POSITION)
    }

    fun hasMyRequestsForContacts() {
        myRequestsApprovalTypeWithIdIsDisplayed(CONTACTS_IN_MY_REQUESTS_POSITION)
    }

    fun tapOnPendingApprovalsTransfers() {
        clickOnPendingApprovalTypeWithPosition(TRANSFERS_POSITION)
    }

    fun tapOnPendingApprovalsContacts() {
        clickOnPendingApprovalTypeWithPosition(CONTACTS_IN_PENDING_APPROVALS_POSITION)
    }

    private val pendingApprovalsRecycler: KRecyclerView = KRecyclerView(
        builder = {
            withId(R.id.list_view)
            withSibling {
                withId(R.id.title_view)
                withText(R.string.adj_dashboard_label_pending_approvals)
            }
            isDisplayed()
        },
        itemTypeBuilder = {
            itemType(ApprovalsTab::ApprovalType)
        }
    )

    private val myRequestsApprovalsRecycler: KRecyclerView = KRecyclerView(
        builder = {
            withId(R.id.list_view)
            withSibling {
                withId(R.id.title_view)
                withText(R.string.adj_dashboard_label_my_requests)
            }
            isDisplayed()
        },
        itemTypeBuilder = {
            itemType(ApprovalsTab::ApprovalType)
        }
    )

    private class ApprovalType(matcher: Matcher<View>) : KRecyclerItem<ApprovalType>(matcher) {
        val typeName = KTextView(matcher) {
            withId(R.id.title_view)
            withSibling { withId(R.id.icon_view) }
            isDisplayed()
        }
    }

    private fun clickOnPendingApprovalTypeWithPosition(position: Int) {
        pendingApprovalsRecycler.childAt<ApprovalType>(position) {
            typeName.click()
        }
    }

    private fun pendingApprovalTypeWithIdIsDisplayed(position: Int) {
        pendingApprovalsRecycler.childAt<ApprovalType>(position) {
            typeName.isDisplayed()
        }
    }

    private fun myRequestsApprovalTypeWithIdIsDisplayed(position: Int) {
        myRequestsApprovalsRecycler.childAt<ApprovalType>(position) {
            typeName.isDisplayed()
        }
    }

    private const val TRANSFERS_POSITION = 0
    private const val CONTACTS_IN_PENDING_APPROVALS_POSITION = 1
    private const val CONTACTS_IN_MY_REQUESTS_POSITION = 0
}