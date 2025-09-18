package com.backbase.modelbank.businessbankingapp.tests.common

import com.backbase.modelbank.businessbankingapp.R
import io.github.kakaocup.kakao.bottomnav.KBottomNavigationView
import io.github.kakaocup.kakao.screen.Screen
import com.backbase.android.app.R as appCommonR

object BottomHub : Screen<BottomHub>() {

    private val bottomHub = KBottomNavigationView {
        withId(appCommonR.id.bottomNavigationView)
        isDisplayed()
    }

    fun openHomeHub() {
        bottomHub.setSelectedItem(R.id.homeTabBusiness)
    }

    fun openMoveMoneyHub() {
        bottomHub.setSelectedItem(R.id.moveMoneyTabBusiness)
    }

    fun openAccountsHub() {
        bottomHub.setSelectedItem(R.id.accountsTabBusiness)
    }
}