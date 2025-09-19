package com.backbase.android.uitest.screen.retail_payments

import com.backbase.android.uitest.screen.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.scroll.KScrollView
import io.github.kakaocup.kakao.tabs.KTabLayout
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import com.backbase.android.retail.journey.more.R as moreR

object MoveMoneyScreen : Screen<MoveMoneyScreen>() {

    private val makeTransferTxt = KTextView { withContentDescription(R.string.usApp_moveMoney_item_makeATransfer_title) }
    private val scheduledTransferTxt = KTextView { withContentDescription(R.string.usApp_moveMoney_item_scheduledTransfers_title) }
    private val sendMoneyToSomeoneTxt = KTextView { withContentDescription(R.string.usApp_moveMoney_item_sendMoneyToSomeone_title) }
    private val depositCheckBtn = KButton { withText(R.string.usApp_moreMenu_item_remote_deposits_title) }
    private val contactsBtn = KTextView { withContentDescription(R.string.usApp_moveMoney_tab_contacts_title) }
    private val sendMoneyToMemberTxt = KTextView { withContentDescription(R.string.usApp_moveMoney_item_sendMoneyToMember_title) }
    private val transferMoneyWithInBankTxt = KTextView { withContentDescription(R.string.usApp_moveMoney_transferMoneyWithInBank_contentDescription) }
    private val moreMenuList = KScrollView { withId(moreR.id.menu_section_list) }
    private val tabLayout = KTabLayout { withId(moreR.id.tab_layout) }

    fun openMakeTransfer() {
        makeTransferTxt.click()
    }

    fun openContacts() {
        tabLayout.selectTabByText(R.string.usApp_moveMoney_tab_contacts_title)
    }

    fun openScheduledTransfer() {
        scheduledTransferTxt.click()
    }

    fun openSendMoneyToSomeone() {
        sendMoneyToSomeoneTxt.click()
    }

    fun openDepositCheck() {
        moreMenuList.swipeUp()
        depositCheckBtn.click()
    }

    fun openSendMoneyToMember() {
        sendMoneyToMemberTxt.click()
    }

    fun openTransferMoneyWithInBank() {
        transferMoneyWithInBankTxt.click()
    }

    fun checkIfMoveMoneyScreenIsDisplayed() {
        makeTransferTxt.isDisplayed()
    }
}
