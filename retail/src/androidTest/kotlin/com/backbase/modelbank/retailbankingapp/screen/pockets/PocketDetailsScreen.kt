package com.backbase.modelbank.retailbankingapp.screen.pockets

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import com.backbase.android.retail.journey.pockets.R
import com.backbase.android.retail.journey.accounts_and_transactions.R as accountsR
import com.backbase.android.uitest.screen.common.clickBypassConstraint
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object PocketDetailsScreen : Screen<PocketDetailsScreen>(){

    private val continueBtn = KButton { withId(R.id.pocketsJourney_tutorialScreen_nextAction) }
    private val withdrawBtn = KTextView {
        withId(accountsR.id.text_bellow)
        withText(R.string.pockets_details_action_withdraw)
    }
    private val moreBtn = KButton { withId(R.id.pocketsJourney_pocketDetailsScreen_moreAction) }
    private val deleteBtn = KButton { withId(R.id.pocketsJourney_pocketDetailsScreen_deletePocket) }
    private val confirmTxt = KTextView { withText(R.string.pockets_details_action_delete_warning_withdraw_positiveButtonText) }
    private val confirmDeleteBtn = KButton { withText(R.string.pockets_details_action_delete_warning_positiveButtonText) }
    private val pocketsTransactionListRecyclerView = KRecyclerView(
        builder = { withId(R.id.pocketsJourney_pocketDetailsScreen_transactionsList) },
        itemTypeBuilder = { itemType(::TransactionItem) }
    )
    private val addMoneyBtn = KTextView {
        withId(accountsR.id.text_bellow)
        withText(R.string.pockets_details_action_addMoney)
    }

    class TransactionItem(parent: Matcher<View>) : KRecyclerItem<TransactionItem>(parent) {
        val transactionName = KTextView(parent) { withId(R.id.backbaseRetail_transactionView_name) }
        val transactionSubtitle = KTextView(parent) { withId(R.id.backbaseRetail_transactionView_subtitle) }
        val transactionAmount = KTextView(parent) { withId(R.id.backbaseRetail_transactionView_amount) }
        val transactionIcon = KImageView(parent) { withId(R.id.backbaseRetail_transactionView_icon) }
    }

    fun assertAddMoneyButtonIsDisplayed(){
        addMoneyBtn.isDisplayed()
    }

    fun assertWithdrawMoneyButtonIsDisplayed() {
        withdrawBtn.isDisplayed()
    }

    fun tapAddMoney() {
        onView(withContentDescription(R.string.pockets_details_action_addMoney)).perform(
            clickBypassConstraint()
        )
    }

    fun tapOnMore() {
        moreBtn.click()
    }

    fun tapOnDelete() {
        deleteBtn.click()
    }

    fun tapConfirmDelete() {
        confirmDeleteBtn.click()
    }

    fun assertPocketListDoesNotContainPocket(pocketName: String) {
        KTextView {
            withId(R.id.pocket_journey_overview_item_title)
            withText(pocketName)
        }.assert { doesNotExist() }
    }

    fun tapConfirmWithdraw() {
        confirmTxt.click()
    }

    fun assertTransactionListDisplayed() {
        pocketsTransactionListRecyclerView {
            childAt<TransactionItem>(1) {
                transactionIcon.isDisplayed()
                transactionName.isDisplayed()
                transactionAmount.isDisplayed()
                transactionSubtitle.isDisplayed()
            }
        }
    }

    fun navigateBack() {
        KButton { withContentDescription(R.string.pockets_create_goal_labels_navigate_contentDescription)}.click()
    }
}