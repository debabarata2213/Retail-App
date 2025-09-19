package com.backbase.android.uitest.screen

import androidx.annotation.StringRes
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import com.backbase.deferredresources.DeferredText

fun AndroidComposeTestRule<*, *>.hasText(
    @StringRes resId: Int,
    substring: Boolean = false,
    ignoreCase: Boolean = false
): SemanticsMatcher {
    return androidx.compose.ui.test.hasText(
        activity.resources.getString(resId),
        substring,
        ignoreCase
    )
}

fun AndroidComposeTestRule<*, *>.hasText(
    deferredText: DeferredText,
    substring: Boolean = false,
    ignoreCase: Boolean = false
): SemanticsMatcher {
    return androidx.compose.ui.test.hasText(
        deferredText.resolve(activity).toString(),
        substring,
        ignoreCase
    )
}