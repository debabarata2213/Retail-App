package com.backbase.android.uitest.screen.retail_payments

import com.backbase.android.retail.journey.payments.R
import com.backbase.android.uitest.screen.common.viewHasText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object MakeTransferReviewScreen : Screen<MakeTransferReviewScreen>() {

    private val submitBtn = KButton { withId(R.id.bottomButton) }
    private val laterDateTxt = KTextView { withId(R.id.laterDate) }

    fun tapSubmit() {
        submitBtn.click()
    }

    fun checkLaterDateIsDisplayed(laterDate: String) {
        laterDateTxt.containsText(laterDate)
    }

    fun checkRecurringSelectionIsDisplayed(frequency: String, date: String, ending: String) {
        viewHasText(R.id.frequencyText, "Frequency: $frequency")
        viewHasText(R.id.startingDateText, "Start: $date")
        viewHasText(R.id.endingDateText, "End: $ending")
    }
}