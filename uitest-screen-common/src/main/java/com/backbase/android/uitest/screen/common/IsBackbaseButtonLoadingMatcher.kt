/**
 * Created by Backbase RnD BV on 21/05/2025.
 */
package com.backbase.android.uitest.screen.common

import android.view.View
import androidx.test.espresso.matcher.BoundedDiagnosingMatcher
import com.backbase.android.design.button.BackbaseButton
import org.hamcrest.Description


object IsBackbaseButtonLoadingMatcher :
    BoundedDiagnosingMatcher<View, BackbaseButton>(BackbaseButton::class.java) {

    override fun matchesSafely(
        item: BackbaseButton?,
        mismatchDescription: Description?
    ): Boolean {
        return item?.loading == true
    }

    override fun describeMoreTo(description: Description?) {
        description?.appendText("BackbaseButton.isLoading to match: ")
    }
}