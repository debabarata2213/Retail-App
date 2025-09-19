package com.backbase.android.uitest.screen.accounts_statements

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.backbase.android.retail.accountstatements.R
import com.backbase.android.uitest.screen.common.hasChipWithText
import com.backbase.android.uitest.screen.common.isDisplayed
import com.backbase.deferredresources.DeferredText
import io.github.kakaocup.kakao.chipgroup.KChipGroup
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.switch.SwitchableActions
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf

object AccountsStatementsFilterScreen : Screen<AccountsStatementsFilterScreen>() {

    private val applyFilterBtn =
        KButton { withId(R.id.accountStatementJourney_filterScreen_applyFiltersButton) }

    private val filterOptionsRecyclerView = KRecyclerView(
        builder = { withId(R.id.accountStatementJourney_filterScreen_options) },
        itemTypeBuilder = { itemType(AccountsStatementsFilterScreen::Item) }
    )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val statementName: KTextView =
            KTextView(parent) { withId(R.id.accountStatementJourney_filterScreen_statements_name) }
        val statementSwitch: KSwitch =
            KSwitch(parent) { withId(R.id.accountStatementJourney_filterScreen_statements_switch) }
    }

    fun filterByStatementType(statementType: String) {
        filterOptionsRecyclerView {
            isDisplayed()
            childWith<Item> { withDescendant { withText(statementType) } } perform {
                statementSwitch.swipeSwitchThumb(SwitchableActions.Direction.RIGHT)
            }
        }
        if (isApplyFilterButtonIsDisplayed()) {
            applyFilterBtn.click()
        } else {
            filterOptionsRecyclerView {
                childWith<Item> { withDescendant { withText(statementType) } } perform {
                    statementSwitch.swipeSwitchThumb(SwitchableActions.Direction.LEFT)
                }
            }
            applyFilterBtn.click()
        }
    }

    fun checkFilteredStatementIsDisplayed(statementType: String) {
        onView(
            allOf(
                withId(R.id.accountStatementJourney_listScreen_filterChips),
                withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE)
            )
        ).isDisplayed()
        hasChipWithText(DeferredText.Constant(statementType))
    }

    private fun isApplyFilterButtonIsDisplayed(): Boolean {
        return try {
            applyFilterBtn.isDisplayed()
            true
        } catch (exception: AssertionError) {
            false
        }
    }
}
