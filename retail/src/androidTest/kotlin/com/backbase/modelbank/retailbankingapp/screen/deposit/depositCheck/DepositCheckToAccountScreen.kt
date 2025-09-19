package com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck

import android.view.View
import com.backbase.modelbank.retailbankingapp.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.Matcher
import com.backbase.android.retail.journey.rdc.R as paymentR

object DepositCheckToAccountScreen : Screen<DepositCheckToAccountScreen>() {

    private val continueBtn = KButton { withText(R.string.rdc_account_selection_screen_bottom_button_text) }
    private val tutorialScreenView = KView { withId(paymentR.id.rdc_tutorial_screen_container) }

    private val rdcAccountRecyclerView = KRecyclerView(
        builder = { withId(paymentR.id.recyclerView) },
        itemTypeBuilder = {itemType(DepositCheckToAccountScreen::Item)}
    )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {}

    fun selectFirstAccount(){
        rdcAccountRecyclerView {
            firstChild<Item> {
                click()
            }
        }
    }

    fun tapContinue(){
        continueBtn.click()
    }

    fun checkIfDepositCheckToAccountScreenDisplayed() {
        continueBtn.isDisplayed()
    }

    fun checkIfDepositCheckTutorialScreenDisplayed() {
        tutorialScreenView.isDisplayed()
    }
}