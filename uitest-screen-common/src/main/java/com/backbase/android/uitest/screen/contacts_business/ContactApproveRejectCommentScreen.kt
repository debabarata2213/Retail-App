package com.backbase.android.uitest.screen.contacts_business

import com.backbase.android.business.journey.contactsmanager.R
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton

object ContactApproveRejectCommentScreen: Screen<ContactApproveRejectCommentScreen>() {

    private val confirmButton = KButton {
        withId(R.id.button)
        isDescendantOfA {
            withId(R.id.listView)
        }
    }
    private val commentField = KEditText { withId(R.id.textAreaInput)}

    fun clickConfirm() {
        confirmButton.isDisplayed()
        confirmButton.click()
    }

    fun typeComment(comment: String) {
        commentField.replaceText(comment)
    }
}