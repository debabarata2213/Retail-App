package com.backbase.android.uitest.screen.contacts_retail

import android.view.View
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.hasMinimumChildCount
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import com.backbase.android.business.journey.contactsmanager.R
import io.github.kakaocup.kakao.swiperefresh.KSwipeRefreshLayout
import org.hamcrest.Matcher

object ContactsScreen : Screen<ContactsScreen>() {

    private val addBtn = KImageView { withId(R.id.fab) }
    private val searchBtn = KImageView { withId(R.id.searchIcon) }
    private val contactListRecyclerView =
        KRecyclerView(builder = {
            withId(R.id.listView)
            withDescendant {
                withId(R.id.primaryText)
            }
            isDescendantOfA {
                withId(R.id.rootContainer)
            }
        },
            itemTypeBuilder = { itemType(ContactsScreen::Item) }
        )

    private val swipeRefreshLayout = KSwipeRefreshLayout {
        withId(R.id.swipeRefreshLayout)
        isDescendantOfA {
            withId(R.id.rootContainer)
            withDescendant {
                withId(R.id.toolbar)
            }
        }
    }

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val accountName = KTextView(parent) { withId(R.id.primaryText) }
        val accountNumber = KTextView(parent) { withId(R.id.secondaryText) }
    }

    fun checkSearchButtonIsDisplayed() {
        searchBtn.isDisplayed()
    }

    fun checkCreateContactButtonIsDisplayed() {
        addBtn.isDisplayed()
    }

    fun checkContactsListHasAtLeastOneResult() {
        contactListRecyclerView.view.check(matches(hasMinimumChildCount(1)))
    }

    fun swipeToRefresh() {
        swipeRefreshLayout.perform { swipeDown() }
    }

    fun tapSearchButton() {
        searchBtn {
            isDisplayed()
            click()
        }
    }

    fun tapAddButton() {
        addBtn {
            isDisplayed()
            click()
        }
    }
}