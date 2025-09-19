package com.backbase.android.uitest.screen.retail_payments.makeTransfer

import androidx.test.espresso.Espresso
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions
import androidx.test.espresso.matcher.ViewMatchers
import com.backbase.android.retail.journey.payments.R
import com.google.android.material.textfield.TextInputEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import org.hamcrest.Matchers.allOf

object OtherAmountScreen : Screen<OtherAmountScreen>() {

    private val saveBtn = KButton { withId(R.id.bottomButton) }

    fun fillAmount(amount: String) {
        onView(allOf(
            ViewMatchers.isDescendantOfA(ViewMatchers.withId(R.id.otherAmountInput)),
            ViewMatchers.isAssignableFrom(TextInputEditText::class.java))
        ).perform(ViewActions.typeText(amount))
        Espresso.closeSoftKeyboard()
    }

    fun tapOnSave() {
        saveBtn.click()
    }
}