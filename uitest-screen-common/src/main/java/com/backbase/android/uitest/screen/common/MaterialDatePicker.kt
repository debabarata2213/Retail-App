package com.backbase.android.uitest.screen.common

import com.backbase.android.uitest.screen.common.DateFormatter.formatTransactionsFilterDateValue
import com.google.android.material.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import org.hamcrest.CoreMatchers.endsWith
import java.time.LocalDate

object MaterialDatePicker {

    private val toggleButton = KView { withTag("TOGGLE_BUTTON_TAG") }
    private val input = KEditText {
        isDescendantOfA { withId(R.id.mtrl_picker_text_input_date) }
        withClassName(endsWith("EditText"))
    }
    private val confirmButton = KView { withTag("CONFIRM_BUTTON_TAG") }

    fun chooseDateAndConfirm(date: LocalDate) {
        toggleButton.click()
        input.replaceText(formatTransactionsFilterDateValue(date))
        confirmButton.click()
    }
}
