package com.backbase.modelbank.retailbankingapp.screen.pockets

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.NoMatchingViewException
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.retail.journey.pockets.R
import com.backbase.android.retail.journey.test.waitForUiThread
import com.backbase.android.uitest.screen.common.clickBypassConstraint
import com.backbase.android.uitest.screen.common.isDisplayedWithId
import com.backbase.android.uitest.screen.common.isDisplayedWithText
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.progress.KProgressBar
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.CoreMatchers.endsWith
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit

object PocketsScreen : Screen<PocketsScreen>(){

    private val amountInput = KEditText { withClassName(endsWith("EditText")) }
    private val continueBtn = KButton { withId(R.id.pocketsJourney_tutorialScreen_nextAction) }
    private val nameInput = KEditText { withId(R.id.pocketsJourney_createPocketImageAndNameScreen_textNameInput) }
    private val createBtn = KButton { withId(R.id.pocketsJourney_createPocketGoalScreen_nextAction) }
    private val confirmBtn = KButton { withId(R.id.pocketsJourney_pocketCreationReviewScreen_confirmAction) }
    private val confirmActionBtn = KButton { withId(R.id.pocketsJourney_paymentCommonScreen_confirmAction) }
    private val successBtn = KButton { withId(R.id.pocketsJourney_successScreen_button) }
    private val addMoneyBtn = KTextView {
        withId(com.backbase.android.retail.journey.accounts_and_transactions.R.id.text_bellow)
        withText(R.string.pockets_details_action_addMoney)
    }
    private val withdrawBtn = KTextView {
        withId(com.backbase.android.retail.journey.accounts_and_transactions.R.id.text_bellow)
        withText(R.string.pockets_details_action_withdraw)
    }
    private val accountSelectorImageView = KImageView { withId(R.id.pocketsJourney_paymentCommonScreen_accountSelectorIndicatorIcon) }
    private val inSuccessScreenBtn = KButton { withId(R.id.pocketsJourney_successScreen_button) }
    private val moreBtn = KButton { withId(R.id.pocketsJourney_pocketDetailsScreen_moreAction) }
    private val deleteBtn = KButton { withId(R.id.pocketsJourney_pocketDetailsScreen_deletePocket) }
    private val confirmTxt = KTextView { withText(R.string.pockets_details_action_delete_warning_withdraw_positiveButtonText) }
    private val confirmDeleteBtn = KButton { withText(R.string.pockets_details_action_delete_warning_positiveButtonText) }
    private val successfulDeleteNotification = KEditText { withText(R.string.pockets_details_action_delete_labels_success) }
    private val transactionsContainer = KView { withId(R.id.pocketsJourney_pocketDetailsScreen_transactions_container) }
    private val newPocketBtn = KButton { withText(R.string.pockets_overview_buttons_createPocket) }
    private val createNewPocketBtn = KButton { withId(R.id.pocketsJourney_overviewScreen_fab) }
    private val nowTab = KTextView { withText(R.string.pockets_schedule_labels_immediate_header) }
    private val laterTab = KTextView { withText(R.string.pockets_schedule_labels_later_header) }
    private val recurringTab = KTextView { withText(R.string.pockets_schedule_labels_recurring_header) }
    private val confirmAndTransfer = KTextView { withText(R.string.pockets_reviewScreen_labels_bottomActionText_immediate) }
    private val viewAllPockets = KButton { withId(R.id.pocketsJourney_pocketsOverviewTile_ViewAll) }
    private val pocketsRecyclerView = KRecyclerView(
        builder = { withId(R.id.pocketsJourney_overviewScreen_pocketList) },
        itemTypeBuilder = { itemType(::PocketItem) }
    )
    private val pocketsTransactionListRecyclerView = KRecyclerView(
        builder = { withId(R.id.pocketsJourney_pocketDetailsScreen_transactionsList) },
        itemTypeBuilder = { itemType(::TransactionItem) }
    )

    private val accountSelectorRecyclerView: KRecyclerView = KRecyclerView({
        withId(R.id.pocketsJourney_accountSelectorScreen_recyclerView)
    }, itemTypeBuilder = {
        itemType(PocketsScreen::Item)
    })

    private class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val item = KTextView(parent) { withId(R.id.pocket_journey_overview_item_title) }
        val pocketItem = KView(parent) { withId(R.id.constraintLayout_item_container) }
    }

    class TransactionItem(parent: Matcher<View>) : KRecyclerItem<TransactionItem>(parent) {
        val transactionName = KTextView(parent) { withId(R.id.backbaseRetail_transactionView_name) }
        val transactionSubtitle = KTextView(parent) { withId(R.id.backbaseRetail_transactionView_subtitle) }
        val transactionAmount = KTextView(parent) { withId(R.id.backbaseRetail_transactionView_amount) }
        val transactionIcon = KImageView(parent) { withId(R.id.backbaseRetail_transactionView_icon) }
    }

    class PocketItem(parent: Matcher<View>) : KRecyclerItem<PocketItem>(parent) {
        val pocketName = KTextView(parent) { withId(R.id.pocket_journey_overview_item_title) }
        val pocketIcon = KImageView(parent) { withId(R.id.pocket_journey_overview_item_icon) }
        val currentAmount = KTextView(parent) { withId(R.id.pocket_journey_overview_item_subtitle_left) }
        val goalAmount = KTextView(parent) { withId(R.id.pocket_journey_overview_item_subtitle_right) }
        val progressBar = KProgressBar(parent) { withId(R.id.pocket_journey_overview_item_progress) }
        val completionPercentage = KTextView(parent) { withId(R.id.pocket_journey_overview_item_progress_caption_left) }
    }

    fun skipWelcomeScreen() {
        waitForView(R.id.pocketsJourney_tutorialScreen_nextAction,2, TimeUnit.SECONDS)
        continueBtn {
            isDisplayed()
            click()
        }
    }

    fun tapOnPocketsViewAll(){
        waitForUiThread()
        viewAllPockets.click()
    }

    fun tapOnContinueTutorial() {
        continueBtn.click()
    }

    fun typePocketName(value: String) {
        nameInput.typeText(value)
    }

    fun tapPocketCreationPocketImageAndNameContinue() {
        KButton{ withId(R.id.pocketsJourney_createPocketImageAndNameScreen_nextAction) }.click()
    }

    fun tapContinuePocketCreationPocketGoal() {
        createBtn.click()
    }

    fun tapConfirm() {
        confirmBtn.click()
    }

    fun tapConfirmAction() {
        confirmActionBtn.click()
    }

    fun tapViewPocketOnSuccess() {
        successBtn {
            isDisplayed()
            click()
        }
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

    fun tapOnAccountSelector() {
        accountSelectorImageView.click()
    }

    fun tapOnTestFirstArrangement() {
        accountSelectorRecyclerView {
            childAt<Item>(position = 0) {
                click()
            }
        }
    }

    fun typeAmount(amount: String) {
        amountInput.replaceText(amount)
        closeSoftKeyboard()
    }

    fun tapOnSuccess() {
        inSuccessScreenBtn.click()
    }

    fun tapOnWithdraw() {
        withdrawBtn.click()
    }

    fun tapOnMore() {
        moreBtn.click()
    }

    fun tapOnDelete() {
        deleteBtn.click()
    }

    fun isConfirmWithdrawPositiveIsDisplayed() {
        confirmTxt.isDisplayed()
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

    fun tapConfirmWithdrawPositive() {
        confirmTxt.click()
    }

    fun tapNowTab() {
        nowTab.click()
    }

    fun tapLaterTab() {
        laterTab.click()
    }

    fun tapRecurringTab() {
        recurringTab.click()
    }

    fun tapConfirmAndTransferButton() {
        waitForView(R.string.pockets_reviewScreen_labels_bottomActionText_immediate, 15, TimeUnit.SECONDS)
        confirmAndTransfer.click()
    }

    fun openPocketByName(name: String) {
        KButton { withText(name) }.click()
    }

    private fun deleteNotificationIsDisplayed() {
        successfulDeleteNotification.isDisplayed()
    }

    fun viewAllPocketDisplayed(){
        viewAllPockets.isDisplayed()
    }

    fun navigateToPocketsFromDashboard(){
        if(isEmptyPocketScreenDisplayed()) {
            tapOnNewPocketButton()
        }
        else{
            viewAllPockets.click()
            waitForUiThread()
            createNewPocketBtn.click()
        }
    }

    fun clickOnCreatePocketButton() {
        if(isEmptyPocketScreenDisplayed()) {
            tapOnNewPocketButton()
        }
        else {
            tapOnCreatePocket()
        }
    }

    fun createPocketFamily() {
        waitForUiThread()
        typePocketName(PocketsData.pocketWithTransactions)
        tapPocketCreationPocketImageAndNameContinue()
        typeAmount(PocketsData.amount)
        tapContinuePocketCreationPocketGoal()
        tapConfirm()
        tapViewPocketOnSuccess()
    }

    fun createPocket() {
        clickOnCreatePocketButton()
        typePocketName(PocketsData.pocketWithTransactions)
        tapPocketCreationPocketImageAndNameContinue()
        typeAmount(PocketsData.amount)
        tapContinuePocketCreationPocketGoal()
        tapConfirm()
        tapViewPocketOnSuccess()
    }

    private fun isPocketsTransactionsListDisplayed(): Boolean {
        return try {
            transactionsContainer.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }

    private fun isPocketEmpty(): Boolean {
        return try {
            KTextView {withText("$0.00")}.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }

    private fun isWithdrawButtonDisplayed(): Boolean {
        return try {
            confirmTxt.isDisplayed()
            true
        } catch (exception: NoMatchingViewException) {
            false
        }
    }

    fun performAddMoneyFlow(addMoneyAmount: String) {
        tapAddMoney()
        tapOnAccountSelector()
        tapOnTestFirstArrangement()
        typeAmount(addMoneyAmount)
        tapLaterTab()
        tapRecurringTab()
        tapNowTab()
        tapConfirmAction()
        tapConfirmAndTransferButton()
        tapViewPocketOnSuccess()
    }

    fun performAddMoneyNowFlow(addMoneyAmount: String) {
        tapAddMoney()
        tapOnAccountSelector()
        tapOnTestFirstArrangement()
        typeAmount(addMoneyAmount)
        tapConfirmAction()
        tapConfirmAndTransferButton()
        tapViewPocketOnSuccess()
    }
    fun performPocketDeleteFlow(withdrawToDelete: String) {
            tapOnMore()
            tapOnDelete()
            if(isWithdrawButtonDisplayed()) {
                tapConfirmWithdrawPositive()
                tapOnAccountSelector()
                tapOnTestFirstArrangement()
                typeAmount(withdrawToDelete)
                tapConfirmAction()
                tapConfirmAndTransferButton()
                tapViewPocketOnSuccess()
                tapOnMore()
                tapOnDelete()
            }
            tapConfirmDelete()
    }

    fun assertTransactionListDisplayed() {
        if(!isDisplayedWithId(R.id.pocketsJourney_pocketDetailsScreen_transactionsList, 3)) {
            performAddMoneyFlow(PocketsData.amount)
        }

        pocketsTransactionListRecyclerView {
            childAt<TransactionItem>(1) {
                transactionIcon.isDisplayed()
                transactionName.isDisplayed()
                transactionAmount.isDisplayed()
                transactionSubtitle.isDisplayed()
            }
        }
    }

    fun tapOnFirstPocket() {
        if(isEmptyPocketScreenDisplayed()) {
            createPocket()
            navigateBack()
        }

        pocketsRecyclerView {
            isDisplayed()
            childAt<PocketItem>(0) {
                pocketName.click()
            }
            perform {
                click()
            }
        }
    }

    fun tapOnPocketByName(pocketName: String) {
        pocketsRecyclerView {
            isDisplayed()
            childWith<PocketItem> {
                withDescendant {
                    withText("Home$pocketName")
                }
            } perform {
                click()
            }
        }
    }

    fun assertIfPocketsListDisplayedWithPocket(pocketName: String) {
        pocketsRecyclerView {
            isDisplayed()
            childAt<PocketItem>(0) {
                pocketName {
                    withText(pocketName)
                    isDisplayed()
                }
                pocketIcon.isDisplayed()
                currentAmount.isDisplayed()
                goalAmount.isDisplayed()
                progressBar.isDisplayed()
                completionPercentage.isDisplayed()
            }
        }
    }

    fun assertIfPocketsListDisplayed() {
        if(isEmptyPocketScreenDisplayed()) {
            createPocket()
            navigateBack()
        }

        pocketsRecyclerView {
            isDisplayed()
        }
    }

    fun navigateBack() {
        KButton { withContentDescription(R.string.pockets_create_goal_labels_navigate_contentDescription)}.click()
    }

    fun performPocketDeleteFlow() {
        tapOnMore()
        tapOnDelete()
        tapConfirmDelete()
    }

    fun checkIfPocketScreenDisplayed() {
        createNewPocketBtn.isDisplayed()
    }

    private fun tapOnNewPocketButton() {
        newPocketBtn.click()
    }

    private fun tapOnCreatePocket() {
        createNewPocketBtn {
            isDisplayed()
            click()
        }
    }

    private fun isEmptyPocketScreenDisplayed() = isDisplayedWithText(R.string.pockets_overview_buttons_createPocket,15)
}


