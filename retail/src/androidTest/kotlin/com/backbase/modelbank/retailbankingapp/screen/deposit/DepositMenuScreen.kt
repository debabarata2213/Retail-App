package com.backbase.modelbank.retailbankingapp.screen.deposit

import com.backbase.modelbank.retailbankingapp.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object DepositMenuScreen: Screen<DepositMenuScreen>() {

    private val depositCheckBtn = KButton { withText(R.string.usApp_depositMenu_item_depositCheck_title) }
    private val depositHistoryBtn = KButton { withText(R.string.usApp_depositMenu_item_depositHistory_title) }
    private val beginCheckDepositBtn = KButton { withText("Begin check deposit") }
    private val tutorialScreenTitle = KView { withContentDescription(com.backbase.android.uitest.screen.R.string.rdc_tutorial_screen_title) }

    fun openDepositACheck() {
        depositCheckBtn.click()
    }

    fun openDepositHistory() {
        depositHistoryBtn.click()
    }

    fun assertTutorialScreenTitle() {
        tutorialScreenTitle.isDisplayed()
    }

    fun assertBeginDepositButton() {
        beginCheckDepositBtn.isDisplayed()
    }
    
    fun tapOnBeginDeposit() {
        beginCheckDepositBtn.click()
    }
}