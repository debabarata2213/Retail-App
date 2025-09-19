package com.backbase.android.uitest.screen.contacts_business

import android.view.View
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import com.backbase.android.business.journey.contactsmanager.R
import io.github.kakaocup.kakao.tabs.KTabLayout

object ContactsMyRequests : Screen<ContactsMyRequests>() {

    private val tabs = KTabLayout { withId(R.id.contactsApprovalTab)}

    fun hasMyApprovalsList() {
        myApprovalsList.isDisplayed()
    }

    fun hasTabs() {
        tabs.isDisplayed()
    }

    private val myApprovalsList: KRecyclerView = KRecyclerView({
        withId(R.id.my_approvals_listView)
    }, itemTypeBuilder = {
        itemType(::ContactItem)
    })

    private class ContactItem(matcher: Matcher<View>) : KRecyclerItem<ContactItem>(matcher) {
        val accountName = KTextView(matcher) { withId(R.id.primaryText) }
    }
}