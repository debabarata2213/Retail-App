package com.backbase.android.uitest.screen.batches.screen

import com.backbase.android.business.journey.batches.R
import com.backbase.android.uitest.screen.batches.model.BatchStatus
import com.backbase.android.uitest.screen.common.scrollTo
import com.backbase.android.uitest.screen.common.viewWithIdIsDisplayed
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object BatchDetailsScreen : Screen<BatchDetailsScreen>() {

    private val approveButton = KButton { withId(R.id.approveButton) }
    private val rejectButton = KButton { withId(R.id.rejectButton) }
    private val cancelButton = KButton { withId(R.id.cancelButton) }
    private val paymentStatus = KTextView { withId(R.id.statusLabel) }

    fun checkApprovalLogSectionIsDisplayed() {
        viewWithIdIsDisplayed(R.id.approvalCardView)
    }

    fun hasStatus(status: BatchStatus) {
        paymentStatus.containsText(status.value)
    }

    fun clickApprove() {
        approveButton.isDisplayed()
        approveButton.click()
    }

    fun clickReject() {
        rejectButton.isDisplayed()
        rejectButton.click()
    }

    fun clickCancelBatch() {
        scrollTo(R.id.cancelButton)
        cancelButton.click()
    }
}