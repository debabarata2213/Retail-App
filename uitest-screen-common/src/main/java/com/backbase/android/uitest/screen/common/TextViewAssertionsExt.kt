package com.backbase.android.uitest.screen.common

import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers
import io.github.kakaocup.kakao.text.TextViewAssertions
import org.hamcrest.text.IsEqualIgnoringCase.equalToIgnoringCase

internal fun TextViewAssertions.hasTextIgnoringCase(text: String) {
    view.check(ViewAssertions.matches(ViewMatchers.withText(equalToIgnoringCase(text))))
}
