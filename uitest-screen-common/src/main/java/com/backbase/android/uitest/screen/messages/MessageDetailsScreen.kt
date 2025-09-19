package com.backbase.android.uitest.screen.messages

import com.backbase.engagementchannels.messages.R
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView

object MessageDetailsScreen : Screen<MessageDetailsScreen>() {

    private val deleteBtn = KButton  { withId(R.id.menu_conversation_delete) }
    private val deleteOnPopUpBtn = KButton { withText(R.string.messages_journey_conversation_delete_dialog_delete) }
    private val messagesContainer = KView { withId(R.id.messages_container)}
    private val replyBtn = KView { withId(R.id.menu_conversation_reply)}

    fun assertThatMessageDetailsIsDisplayed() {
        messagesContainer.isVisible()
    }

    fun assertThatMessageAtFirstPositionIsDisplayed() {
        KTextView {
            withId(R.id.message_title)
            isDescendantOfA { withId(R.id.message_header) }
        }.isDisplayed()
    }

    fun assertThatMessageWithBodyIsDisplayed(body: String) {
        KTextView {
            withId(R.id.message_body)
            withText(body)
        }.isDisplayed()
    }

    fun clickDeleteButton() {
        deleteBtn {
            isDisplayed()
            click()
        }
    }

    fun clickConfirmDeleteMessage() {
        deleteOnPopUpBtn {
            isDisplayed()
            click()
        }
    }

    fun clickReplyButton() {
        replyBtn {
            isDisplayed()
            click()
        }
    }
}