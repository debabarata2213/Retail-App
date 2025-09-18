package com.backbase.android.uitest.screen.contacts_business

import android.view.View
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import com.backbase.android.business.journey.contactsmanager.R
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.scroll.KScrollView
import io.github.kakaocup.kakao.text.KButton

object ContactListScreen : Screen<ContactListScreen>() {

    private val searchField = KEditText { withId(R.id.searchLayout) }
    private val searchIcon = KButton { withId(R.id.searchIcon) }
    private val createContactButton = KView { withId(R.id.fab) }
    private val contactsList = KScrollView { withId(R.id.listView) }
    private val approvalsTile = KView { withId(R.id.approvalsLayout) }
    private val approvalsTileTitle = KTextView {
        withId(R.id.titleTextView)
        isDescendantOfA {
            withId(R.id.approvalsLayout)
        }
    }

    fun hasCreateNewContactButton() {
        createContactButton.isDisplayed()
    }

    fun hasContactsList() {
        contactsList.isDisplayed()
    }

    fun hasSearchField() {
        searchField.isDisplayed()
    }

    fun hasApprovalsTile() {
        approvalsTile.isDisplayed()
    }

    fun hasApprovalsTileTitle(expectedTitle: Int) {
        approvalsTileTitle.hasText(expectedTitle)
    }

    fun tapAddButton() {
        createContactButton {
            isDisplayed()
            click()
        }
    }

    fun clickSearchIcon() {
        searchIcon.isDisplayed()
        searchIcon.click()
    }

    fun clickContactWithIndex(contactIndex: Int) {
        contactRecyclerView.childAt<ContactItem>(contactIndex) {
            accountName.click()
        }
    }

    fun tapApprovalButton() {
        approvalsTileTitle.click()
    }

    fun validateContactNotInList(contactName: String) {
        contactRecyclerView.childWith<ContactItem> {
            withDescendant { withText(contactName) }
        }.doesNotExist()
    }

    private val contactRecyclerView: KRecyclerView = KRecyclerView({
        withId(R.id.listView)
        isDescendantOfA {
            withId(R.id.rootContainer)
            withDescendant {
                withId(R.id.toolbar)
            }
        }
    }, itemTypeBuilder = {
        itemType(::ContactItem)
    })

    private class ContactItem(matcher: Matcher<View>) : KRecyclerItem<ContactItem>(matcher) {
        val accountName = KTextView(matcher) { withId(R.id.primaryText) }
    }
}