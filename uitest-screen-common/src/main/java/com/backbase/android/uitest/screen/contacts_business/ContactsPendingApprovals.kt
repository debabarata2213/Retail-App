package com.backbase.android.uitest.screen.contacts_business

import android.view.View
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import com.backbase.android.business.journey.contactsmanager.R
import com.backbase.android.uitest.screen.common.getText
import io.github.kakaocup.kakao.tabs.KTabLayout

object ContactsPendingApprovals : Screen<ContactsPendingApprovals>() {

    private val tabs = KTabLayout { withId(R.id.contactsApprovalTab)}

    fun hasPendingApprovalsList() {
        pendingApprovalsList.isDisplayed()
    }

    fun hasTabs() {
        tabs.isDisplayed()
    }

    fun clickMyRequestsTab() {
        tabs.selectTabByText(R.string.bcm_pending_approvals_list_tab_my_requests)
    }

    fun clickOnContactWithAccountName(contactAccountName: String) {
        var position = 0
        var size = pendingApprovalsList.getSize()- 3
        var actualPosition = 0
        while (position <= size) {
            var accountNameValue = ""
            pendingApprovalsList.childAt<ContactItem>(position) {
                accountName.isDisplayed()
                accountNameValue = accountName.view.interaction.getText()
            }

            if (accountNameValue == contactAccountName) {
                actualPosition = position
                break
            }
            position++
            pendingApprovalsList.scrollTo(position)
            if (position >= size) {
                size = pendingApprovalsList.getSize()- 2
            }
        }
        pendingApprovalsList.childAt<ContactItem>(actualPosition) {
            accountName.click()
        }
    }

    fun clickContactWithUpdateRequest() {
        var position = 0
        var size = pendingApprovalsList.getSize()- 3
        var actualPosition = 0
        while (position <= size) {
            var approvalTypeValue = ""
            pendingApprovalsList.childAt<ContactItem>(position) {
                accountName.isDisplayed()
                approvalTypeValue = approvalType.view.interaction.getText()
            }

            if (approvalTypeValue == "Update contact") {
                actualPosition = position
                break
            }
            position++
            pendingApprovalsList.scrollTo(position)
            if (position >= size) {
                size = pendingApprovalsList.getSize()- 2
            }
        }
        pendingApprovalsList.childAt<ContactItem>(actualPosition) {
            accountName.click()
        }
    }

    fun contactWithNameDoesNotExist(contactAccountName: String) {
        pendingApprovalsList.childWith<ContactItem> {
            withDescendant { withText(contactAccountName) }
        }.doesNotExist()
    }

    private val pendingApprovalsList: KRecyclerView = KRecyclerView({
        withId(R.id.all_approvals_listView)
    }, itemTypeBuilder = {
        itemType(::ContactItem)
    })

    private class ContactItem(matcher: Matcher<View>) : KRecyclerItem<ContactItem>(matcher) {
        val accountName = KTextView(matcher) { withId(R.id.primaryText) }
        val approvalType = KTextView(matcher) { withId(R.id.secondaryText) }
    }
}