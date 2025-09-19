package com.backbase.android.uitest.screen.common

import androidx.test.espresso.assertion.ViewAssertions
import io.github.kakaocup.kakao.text.TextViewAssertions

/**
 * Created by Backbase RnD BV on 21/05/2025.
 */
interface BackbaseButtonAssertions : TextViewAssertions {

    fun isLoading() {
        view.check(ViewAssertions.matches(IsBackbaseButtonLoadingMatcher))
    }
}