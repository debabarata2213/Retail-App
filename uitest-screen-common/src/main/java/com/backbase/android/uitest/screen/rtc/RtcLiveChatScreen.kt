package com.backbase.android.uitest.screen.rtc

import android.view.View
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import com.backbase.android.retail.journey.rtc.R
import com.backbase.android.uitest.screen.common.getText
import com.backbase.android.uitest.screen.common.waitForView
import java.util.concurrent.TimeUnit

object RtcLiveChatScreen : Screen<RtcLiveChatScreen>() {

    private val rtcInput = KEditText { withId(R.id.rtc_screen_edittext) }
    private val rtcSendMessageBtn = KButton { withId(R.id.rtc_send_message) }
    private val endChatButton = KButton { withText(R.string.rtc_chat_screen_menu_end_chat_tooltip_text)}
    private val endChatAlertButton = KButton { withId(android.R.id.button1)}

    fun checkIfMessageRecyclerIsDisplayed() {
        waitForView(R.id.rtc_screen_recycler, 10000, TimeUnit.SECONDS)
        messagesRecycler.isDisplayed()
    }

    fun checkMessageRecyclerContainsDefaultMessage() {
        messagesRecycler.childAt<Item>(0) {
            messageText.hasText(R.string.rtc_screen_employee_default_message)
        }
    }

    fun checkMessageRecyclerContainsMessage(message: String) {
        messagesRecycler.childWith<Item> {
            withDescendant {
                withText(message)
            }
        }.isDisplayed()
    }

    fun chooseFirstPredefinedTopic() {
        predefinedTopicsRecycler.childAt<Topic>(0) {
            topicTitle.click()
        }
    }

    fun getFirstPredefinedTopicText(): String {
        var text: String? = null
        predefinedTopicsRecycler.childAt<Topic>(0) {
            text = topicTitle.view.interaction.getText()
        }
        return text ?: throw IllegalStateException("Failed to retrieve text from the first predefined topic")
    }

    fun sendMessageWithText(message: String) {
        rtcInput.replaceText(message)
        rtcSendMessageBtn.click()
    }

    fun endNotEmptyChat() {
        endChatButton {
            isDisplayed()
            click()
        }
        endChatAlertButton {
            isDisplayed()
            click()
        }
    }

    fun endEmptyChat() {
        endChatButton {
            isDisplayed()
            click()
        }
    }

    private val messagesRecycler = KRecyclerView(
        builder = {
            withId(R.id.rtc_screen_recycler)
        },
        itemTypeBuilder = { itemType(::Item) }
    )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val messageText = KTextView(parent) { withId(R.id.message_text) }
    }

    private val predefinedTopicsRecycler = KRecyclerView(
        builder = {
            withId(R.id.rtc_chat_queues_recyclerview)
        },
        itemTypeBuilder = { itemType(::Topic) }
    )

    internal class Topic(parent: Matcher<View>) : KRecyclerItem<Topic>(parent) {
        val topicTitle = KTextView(parent) { withId(R.id.rtc_btn_chat_queue) }
    }
}
