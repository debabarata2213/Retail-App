package com.backbase.android.uitest.screen.approvals

import com.backbase.android.business.journey.managepayments.R
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import java.util.concurrent.TimeUnit
import android.widget.TextView

object BulkApproveSummaryScreen : Screen<BulkApproveSummaryScreen>() {

    private val title = KTextView {
        isInstanceOf(TextView::class.java)
        withParent {
            withId(R.id.toolbar)
        }
        isDescendantOfA { withId(R.id.view_pager) }
    }
    private val totalHeader = KTextView { withId(R.id.totalsHeader) }
    private val approveButton = KButton {
        withParent {
            withId(R.id.approveRejectButtonBar)
        }
        withId(R.id.approveButton)
    }

    fun hasTitle(expectedTitle: String) {
        title.isDisplayed()
        title.hasText(expectedTitle)
    }

    fun hasTotalHeader() {
        totalHeader.isDisplayed()
    }

    fun clickConfirmApprovalButton() {
        waitForView(R.id.approveRejectButtonBar, 3000, TimeUnit.SECONDS)
        approveButton.click()
    }
}