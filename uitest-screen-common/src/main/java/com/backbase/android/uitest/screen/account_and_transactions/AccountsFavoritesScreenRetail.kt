package com.backbase.android.uitest.screen.account_and_transactions

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.NoMatchingViewException
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.uitest.screen.common.doesViewExist
import com.backbase.android.uitest.screen.common.getText
import com.backbase.android.uitest.screen.common.textIsDisplayed
import com.backbase.android.uitest.screen.common.textIsNotDisplayed
import com.backbase.android.retail.journey.accounts_and_transactions.R as accountsR
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object AccountsFavoritesScreenRetail : Screen<AccountsFavoritesScreenRetail>() {

    private val favoriteLoadedText =
        KTextView { withId(accountsR.id.accountsAndTransactionsJourney_favouriteScreen_listFooter_descriptionView) }

    private val emptyFavoriteText = KTextView { withText(accountsR.string.accountsAndTransactions_favorite_empty_message) }

    private val favoriteAccountsRecycler = KRecyclerView(
        builder = { withId(accountsR.id.accountsAndTransactionsJourney_favoriteListScreen_recyclerView) },
        itemTypeBuilder = { itemType(AccountsFavoritesScreenRetail::Item) }
    )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val accountName: KTextView =
            KTextView(parent) { withId(accountsR.id.accountsAndTransactionsJourney_favoriteScreen_title) }
        val accountNumber: KView =
            KView(parent) { withId(accountsR.id.accountsAndTransactionsJourney_favoriteScreen_subtitle) }
    }

    fun getFirstAccountName(): String {
        return onView(
            withIndex(
                withId(accountsR.id.accountsAndTransactionsJourney_favoriteScreen_title),
                index = 0
            )
        ).getText()
    }

    fun tapOnFirstAccount() {
        favoriteAccountsRecycler {
            childAt<Item>(position = 0) {
                isDisplayed()
                click()
            }
        }
    }

    fun validateAccountWithNameIsMarkedAsFavorite(text: String) {
        idle()
        textIsDisplayed(text)
    }

    fun validateAccountWithNameIsNotMarkedAsFavorite(text: String) {
        idle()

        if(doesViewExist(withText(text))) {
            textIsNotDisplayed(text)
        }
    }

    fun validateFavoriteListLoadedCompletely() {
        try {
            emptyFavoriteText.isDisplayed()
        } catch (exception: NoMatchingViewException) {
            favoriteLoadedText.isDisplayed()
        }
    }
}