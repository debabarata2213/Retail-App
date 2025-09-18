package com.backbase.android.uitest.screen.batches.view.action

import com.backbase.android.uitest.screen.common.DateFormatter.formatTransactionsFilterDateValue
import com.backbase.android.uitest.screen.common.waitForView
import com.google.android.material.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import org.hamcrest.CoreMatchers.endsWith
import java.time.LocalDate
import java.util.concurrent.TimeUnit

object MaterialDatePicker {

    private val toggleButton = KView { withTag("TOGGLE_BUTTON_TAG") }
    private val input = KEditText {
        isDescendantOfA { withId(R.id.mtrl_picker_text_input_date) }
        withClassName(endsWith("EditText"))
    }
    private val confirmButton = KView { withTag("CONFIRM_BUTTON_TAG") }

    fun chooseDateAndConfirm(date: LocalDate) {
        toggleButton.click()
        waitForView(R.id.mtrl_picker_text_input_date, 3, TimeUnit.SECONDS)
        input.replaceText(formatTransactionsFilterDateValue(date))
        confirmButton.click()
    }
}
