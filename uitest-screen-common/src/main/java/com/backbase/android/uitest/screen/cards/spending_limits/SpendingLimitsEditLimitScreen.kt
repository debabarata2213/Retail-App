package com.backbase.android.uitest.screen.cards.spending_limits

import com.backbase.android.retail.journey.cardsmanagement.R
import com.google.android.material.textfield.TextInputEditText
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.Matchers

object SpendingLimitsEditLimitScreen : Screen<SpendingLimitsEditLimitScreen>() {

    private val limitAmountInput = KEditText { withMatcher(Matchers.instanceOf(TextInputEditText::class.java)) }
    private val updateBtn = KButton { withId(R.id.cardsManagementJourney_spendingLimitEditDetailsScreen_button) }

    fun enterNewLimitAmount(amount: String){
        limitAmountInput.isDisplayed()
        limitAmountInput.replaceText(amount)
    }

    fun tapOnUpdate() {
        updateBtn.click()
    }
}