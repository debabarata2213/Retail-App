package com.backbase.android.uitest.screen.managepayments

import com.backbase.android.business.journey.managepayments.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object ApproveRejectCommentScreen : Screen<ApproveRejectCommentScreen>() {

    private val screenSubtitle = KView { withId(R.id.lblMessage) }
    private val editComment = KEditText { withId(R.id.textAreaInput) }
    private val approveBtn = KButton { withId(R.id.btnApprove) }
    private val rejectBtn = KButton { withId(R.id.btnReject) }

    fun hasSubtitle() {
        screenSubtitle.isDisplayed()
    }

    fun typeComment(comment: String) {
        editComment.replaceText(comment)
    }

    fun clickConfirmApprove() {
        approveBtn.click()
    }

    fun clickConfirmReject() {
        rejectBtn.click()
    }
}