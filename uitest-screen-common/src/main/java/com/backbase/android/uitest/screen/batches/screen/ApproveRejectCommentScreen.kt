package com.backbase.android.uitest.screen.batches.screen

import com.backbase.android.business.journey.batches.R
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object ApproveRejectCommentScreen : Screen<ApproveRejectCommentScreen>() {

    private val approveButton = KButton { withId(R.id.approveButton) }
    private val rejectButton = KButton { withId(R.id.rejectButton) }
    private val commentField = KEditText { withId(R.id.commentInput)}

    fun clickApprove() {
        approveButton.isDisplayed()
        approveButton.click()
    }

    fun clickReject() {
        rejectButton.isDisplayed()
        rejectButton.click()
    }

    fun typeComment(comment: String) {
        commentField.replaceText(comment)
    }
}
