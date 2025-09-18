package com.backbase.android.uitest.screen.contacts_business

import android.view.View
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import com.backbase.android.business.journey.contactsmanager.R
import io.github.kakaocup.kakao.edit.KEditText

object ContactSearchScreen : Screen<ContactSearchScreen>() {

    private val searchField = KEditText { withId(R.id.search_src_text) }

    fun searchWithKeyword(keyword: String) {
        searchField.replaceText(keyword)
        closeSoftKeyboard()
    }

    fun clickContactWithIndex(contactIndex: Int) {
        contactRecyclerView.childAt<ContactItem>(contactIndex) {
            click()
        }
    }

    fun validateNoResults() {
        KTextView {
            withId(R.id.title)
            withParent { withId(R.id.errorStateView) }
            withText("No results to show")
        }.isDisplayed()
    }

    fun validateContactInSearchResult(contactName: String) {
        contactRecyclerView.childAt<ContactItem>(0) {
            isDisplayed()
            accountName.containsText(contactName)
        }
    }

    private val contactRecyclerView: KRecyclerView = KRecyclerView({
        withId(R.id.listView)
        withDescendant {
            withId(R.id.primaryText)
        }
        isDescendantOfA {
            withId(R.id.rootContainer)
        }
    }, itemTypeBuilder = {
        itemType(::ContactItem)
    })

    private class ContactItem(matcher: Matcher<View>) : KRecyclerItem<ContactItem>(matcher) {
        val accountName = KTextView(matcher) { withId(R.id.primaryText) }
    }
}