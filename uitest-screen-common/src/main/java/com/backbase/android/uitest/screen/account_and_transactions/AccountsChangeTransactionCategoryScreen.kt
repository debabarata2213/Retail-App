package com.backbase.android.uitest.screen.account_and_transactions

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.retail.journey.accounts_and_transactions.R
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.uitest.screen.common.getText
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit

object AccountsChangeTransactionCategoryScreen : Screen<AccountsChangeTransactionCategoryScreen>() {

    private val transactionCategoryRootView =
        KView { withId(R.id.accounts_transactions_change_category_root_view) }

    private val searchBtn =
        KImageView { withId(R.id.accountsAndTransactionsJourney_changeTransactionCategoryScreen_searchView) }

    private val searchField = KEditText { withId(androidx.appcompat.R.id.search_src_text) }

    private val categoryRecyclerView = KRecyclerView(
        builder = { withId(R.id.accounts_transactions_change_category_recycler_view) },
        itemTypeBuilder = { itemType(::CategoryItem) }
    )

    private val confirmButton =
        KButton { withId(R.id.accounts_transactions_change_category_confirm_button) }


    internal class CategoryItem(parent: Matcher<View>) : KRecyclerItem<CategoryItem>(parent) {
        val categoryName =
            KTextView(parent) { withId(R.id.accounts_and_transactions_change_category_name) }

        val subCategoryRecyclerView = KRecyclerView(
            builder = { withId(R.id.accounts_and_transactions_change_transaction_sub_category_items) },
            itemTypeBuilder = { itemType(::SubCategoryItem) }
        )
    }

    internal class SubCategoryItem(parent: Matcher<View>) : KRecyclerItem<SubCategoryItem>(parent) {
        val subCategoryName =
            KTextView(parent) { withId(R.id.accounts_and_transactions_change_sub_category_name) }

        val selectedIcon =
            KImageView { withId(R.id.accounts_and_transactions_journey_change_sub_category_select_icon) }
    }


    fun assertChangeTransactionCategoryScreenDisplayed() {
        transactionCategoryRootView.isDisplayed()
        waitForView(R.id.accounts_transactions_change_category_root_view, 5, TimeUnit.SECONDS)
        categoryRecyclerView.isDisplayed()
    }

    fun scrollToTop() {
        categoryRecyclerView.scrollToStart()
    }

    fun tapOnCategory(subCategory: String) {
        waitForView(R.id.accounts_and_transactions_change_sub_category_name, 5, TimeUnit.SECONDS)
        onView(
            allOf(
                withId(R.id.accounts_and_transactions_change_sub_category_name),
                ViewMatchers.withText(subCategory),
                isDisplayed()
            )
        ).perform(click())
    }

    fun assertCategoryIsDisplayed(subCategory: String) {
        waitForView(R.id.accounts_and_transactions_change_sub_category_name, 5, TimeUnit.SECONDS)
        onView(
            allOf(
                withId(R.id.accounts_and_transactions_change_sub_category_name),
                ViewMatchers.withText(subCategory)
            )
        ).check(matches(isDisplayed()))
    }



    fun assertCategoryIsSelected(subCategory: String) {
        waitForView(R.id.accounts_and_transactions_journey_change_sub_category_select_icon, 5, TimeUnit.SECONDS)
        onView(
            allOf(
                withId(R.id.accounts_and_transactions_journey_change_sub_category_select_icon),
                // Ensure this icon is a descendant of a view that also has the subCategory text
                // and that this icon itself is displayed.
                ViewMatchers.isDescendantOfA(
                    ViewMatchers.hasDescendant(
                        allOf(
                            withId(R.id.accounts_and_transactions_change_sub_category_name),
                            ViewMatchers.withText(subCategory)
                        )
                    )
                ),
                isDisplayed()
            )
        ).check(matches(isDisplayed()))
    }


    fun tapOnSearchButton() {
        searchBtn.click()
    }

    fun searchWithText(text: String) {
        searchField.replaceText(text)
        closeSoftKeyboard()
    }

    fun searchWithKeyword(keyword: String) {
        searchField.replaceText(keyword)
        closeSoftKeyboard()
    }


    fun clickConfirmButton() {
        confirmButton.click()
    }

    fun getFirstTransactionCategoryName(): String {
        return onView(
            withIndex(
                withId(R.id.accounts_and_transactions_change_sub_category_name),
                index = 0
            )
        ).getText()
    }
}