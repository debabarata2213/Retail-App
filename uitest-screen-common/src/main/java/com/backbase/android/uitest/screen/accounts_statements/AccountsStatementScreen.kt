package com.backbase.android.uitest.screen.accounts_statements

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.retail.accountstatements.R
import com.backbase.android.retail.journey.test.view.withIndex
import com.backbase.android.uitest.screen.common.isDisplayed
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import java.util.concurrent.TimeUnit

object AccountsStatementScreen : Screen<AccountsStatementScreen>() {

    private val pdfImageView = KImageView { withId(R.id.pdfImageView) }
    private val filterBtnRefreshLayout = KButton { withId(R.id.accountStatementJourney_listScreen_filter_icon_button) }
    private val shareButton = KButton { withId(R.id.sharePDF) }
    private val statementCategory = KView { withIndex(0) { withId(R.id.textViewCategory) }}
    private val statementCategoryImage = KView { withIndex(0) { withId(R.id.categoryImageView) }}
    private val statementDate = KView { withIndex(0) { withId(R.id.textViewDate) }}
    private val statementDescription = KView { withIndex(0) { withId(R.id.textViewDescription) }}

    private val accountsStatementRecyclerView = KRecyclerView(
        builder = { withId(R.id.accountStatementJourney_listScreen_recyclerView) },
        itemTypeBuilder = {itemType(AccountsStatementScreen::Item)}
    )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val statementCategory: KTextView = KTextView(parent) {withId(R.id.textViewCategory) }
    }

    fun assertAccountsStatementsIsDisplayed() {
        waitForView(R.id.accountStatementJourney_listScreen_recyclerView, 5, TimeUnit.SECONDS)
        onView(withIndex(withId(R.id.accountStatementJourney_listScreen_recyclerView), 0)).isDisplayed()
    }

    fun assertAccountStatementElementsDisplayed() {
        statementCategory.isDisplayed()
        statementCategoryImage.isDisplayed()
        statementDate.isDisplayed()
        statementDescription.isDisplayed()
    }

    fun tapFirstStatement() {
        onView(allOf(withId(R.id.accountStatementJourney_listScreen_recyclerView),
            withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)))
            .perform(actionOnItemAtPosition<RecyclerView.ViewHolder>(0, click()))
    }

    fun checkPdfImageIsDisplayed() {
        pdfImageView.isDisplayed()
    }

    fun tapOnShareButton() {
        shareButton.isDisplayed()
        shareButton.click()
    }

    fun tapFilterButton() {
        onView(allOf(withId(R.id.accountStatementJourney_listScreen_filterMenuButton),
            withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)))
            .perform(click())
    }

    fun tapFilterButtonOnRefreshLayout() {
        filterBtnRefreshLayout.isDisplayed()
        filterBtnRefreshLayout.click()
    }

}