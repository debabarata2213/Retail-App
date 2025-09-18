package com.backbase.modelbank.retailbankingapp.screen.pockets

import android.view.View
import com.backbase.android.retail.journey.pockets.R
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.CoreMatchers.endsWith
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit

object TransferMoneyScreen : Screen<TransferMoneyScreen>(){

    private val amountInput = KEditText { withClassName(endsWith("EditText")) }
    private val continueBtn = KButton { withId(R.id.pocketsJourney_tutorialScreen_nextAction) }
    private val confirmActionBtn = KButton { withId(R.id.pocketsJourney_paymentCommonScreen_confirmAction) }
    private val successBtn = KButton { withId(R.id.pocketsJourney_successScreen_button) }
    private val accountSelectorImageView = KImageView { withId(R.id.pocketsJourney_paymentCommonScreen_accountSelectorIndicatorIcon) }
    private val nowTab = KTextView { withText(R.string.pockets_schedule_labels_immediate_header) }
    private val laterTab = KTextView { withText(R.string.pockets_schedule_labels_later_header) }
    private val recurringTab = KTextView { withText(R.string.pockets_schedule_labels_recurring_header) }
    private val confirmAndTransfer = KTextView { withText(R.string.pockets_reviewScreen_labels_bottomActionText_immediate) }
    private val accountSelectorRecyclerView: KRecyclerView = KRecyclerView({
        withId(R.id.pocketsJourney_accountSelectorScreen_recyclerView)
    }, itemTypeBuilder = {
        itemType(::Item)
    })

    private class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val item = KTextView(parent) { withId(R.id.pocket_journey_overview_item_title) }
        val pocketItem = KView(parent) { withId(R.id.constraintLayout_item_container) }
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
}