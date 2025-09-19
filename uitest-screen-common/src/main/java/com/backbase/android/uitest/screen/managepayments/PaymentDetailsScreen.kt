package com.backbase.android.uitest.screen.managepayments

import android.view.View
import com.backbase.android.business.journey.managepayments.R
import com.backbase.android.uitest.screen.managepayments.model.PaymentStatus
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object PaymentDetailsScreen : Screen<PaymentDetailsScreen>() {

    private val paymentStatus = KTextView { withId(R.id.paymentStatus) }
    private val approveButton = KButton { withId(R.id.approveButton) }
    private val rejectButton = KButton { withId(R.id.rejectButton) }
    private val cancelButton = KButton { withId(R.id.cancelButton) }
    private val downloadButton = KButton { withId(R.id.action_menu_download_proof_of_payment) }

    fun hasStatus(status: PaymentStatus) {
        paymentStatus.isDisplayed()
        paymentStatus.containsText(status.value)
    }

    fun hasApprovalLogRows(rowCount: Int) {
        approvalLogRecycler.hasSize(rowCount)
    }

    fun hasApprovalLogTitleAtPosition(rowNumber: Int, expectedTitle: String) {
        approvalLogRecycler.childAt<ApprovalLogEntry>(rowNumber) {
            approvalLogItemTitle.hasText(expectedTitle)
        }
    }

    fun hasApprovalLogCommentAtPosition(rowNumber: Int, expectedComment: String) {
        approvalLogRecycler.childAt<ApprovalLogEntry>(rowNumber) {
            approvalLogItemComment.hasText(expectedComment)
        }
    }

    fun hasApproveButton() {
        approveButton.isDisplayed()
    }

    fun hasRejectButton() {
        rejectButton.isDisplayed()
    }

    fun hasDownloadProofOfPaymentButton() {
        downloadButton.isDisplayed()
    }

    fun clickApprove() {
        approveButton.click()
    }

    fun clickReject() {
        rejectButton.click()
    }

    fun clickCancel() {
        cancelButton.click()
    }

    fun clickDownloadProofOfPaymentButton() {
        downloadButton.click()
    }

    private val approvalLogRecycler: KRecyclerView = KRecyclerView({
        withId(R.id.approvalLogList)
    }, itemTypeBuilder = {
        itemType(::ApprovalLogEntry)
    })

    private class ApprovalLogEntry(parent: Matcher<View>) : KRecyclerItem<ApprovalLogEntry>(parent) {
        val approvalLogItemTitle = KTextView(parent) { withId(R.id.txtTitle) }
        val approvalLogItemComment = KTextView(parent) { withId(R.id.txtCaption) }
    }
}