package com.backbase.android.uitest.screen.omnipayments

import android.view.View
import androidx.annotation.StringRes
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.business.journey.omnipayments.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object PaymentOptionScreen: Screen<PaymentOptionScreen>() {

    private val continueButton = KButton { withId(R.id.continueButton) }
    private val firstOptionTitle = KTextView {
        withId(R.id.toggleTitlePrimary)
    }
    private val whoPayFeesField = KView {
        withId(R.id.selectionView)
        isDescendantOfA { withId(R.id.recyclerView) }
    }

    fun clickContinueButton() {
        continueButton.click()
    }

    fun setWhoPayFees(@StringRes id: Int) {
        whoPayFeesField.click()
        feesRecycler.childWith<RadioButtonTitle> {
            withDescendant { withText(id) }
        }.click()
    }

    fun firstToggleHasText(expectedText: String) {
        firstOptionTitle.containsText(expectedText)
    }

    fun choosePaymentOption(optionName: String) {
        onView(withText(optionName)).perform(click())
    }

    private val feesRecycler: KRecyclerView = KRecyclerView({
        isDescendantOfA {  withId(R.id.choiceList) }
        withId(R.id.recyclerView)
    }, itemTypeBuilder = {
        itemType(::RadioButtonTitle)
    })

    private class RadioButtonTitle (matcher: Matcher<View>) : KRecyclerItem<RadioButtonTitle>(matcher) {
        val title = KTextView(matcher) { withId(R.id.title) }
    }
}