package com.backbase.android.uitest.screen.messages

import com.backbase.engagementchannels.messages.R
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.spinner.KSpinner
import io.github.kakaocup.kakao.spinner.KSpinnerItem
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object NewMessageScreen : Screen<NewMessageScreen>() {

    private val topicBtn = KTextView { withId(R.id.topic) }
    private val subjectTxtField = KEditText { withId(R.id.subject) }
    private val messageBodyTxtField = KEditText { withId(R.id.body) }
    private val messageSendImageView = KButton { withId(R.id.menu_messages_send) }
    val spinner = KSpinner(
        builder = { withId(R.id.topic_layout) },
        itemTypeBuilder = { itemType(::KSpinnerItem) }
    )

    fun selectTopicFromTopicList() {
        tapOnTopic()
        spinner {
            childAt<KSpinnerItem>(1) {
                isDisplayed()
                click()
            }
        }
    }

    fun fillSubject(subject: String) {
        subjectTxtField.replaceText(subject)
    }

    fun fillMessageBody(messageBody: String) {
        messageBodyTxtField.replaceText(messageBody)
        closeSoftKeyboard()
    }

    fun tapSendMessage() {
        messageSendImageView.click()
    }

    fun tapOnCancelComposeMessage() {
        pressBack()
    }

    private fun tapOnTopic() {
        topicBtn.isClickable()
        topicBtn.click()
    }
}