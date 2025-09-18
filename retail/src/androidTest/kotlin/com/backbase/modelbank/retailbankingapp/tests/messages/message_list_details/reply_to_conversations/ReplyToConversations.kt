package com.backbase.modelbank.retailbankingapp.tests.messages.message_list_details.reply_to_conversations

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.help.HelpScreen
import com.backbase.android.uitest.screen.messages.MessageDetailsScreen
import com.backbase.android.uitest.screen.messages.MessagesScreen
import com.backbase.android.uitest.screen.messages.NewMessageScreen
import com.backbase.android.uitest.screen.messages.helpers.MessagesProvider
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Messages")
@TestMapping(
    journey = "Messages",
    feature = "Message List & Details",
    subfeature = "Reply to conversations"
)
class ReplyToConversations: BaseTest() {

    private val subject = TestData().randomString(10)
    private val body = TestData().randomString(20)
    private val bodyForReply = TestData().randomString(20)

    @Before
    fun setup() = run {
        step("Authorize and navigate to messages") {
            application(appInitializationRule) {
                TopBar {
                    openHelp()
                }
                HelpScreen {
                    flakySafely(16000) {
                        checkIfHelpScreenIsDisplayed()
                        openMessages()
                    }
                }
            }
        }
        step("Compose a message with a topic, subject, and body") {
            MessagesProvider().sendMessageWithSubjectAndBody(subject, body)
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun replyToTheConversation() = run {
        step("Open sent message") {
            MessagesScreen {
                flakySafely (16000) {
                    tapSentMessages()
                    assertThatMessageWithBodyIsInSentList(subject)
                    tapSentMessageWithSubject(subject)
                }
            }
        }
        step("Reply to the message") {
            MessageDetailsScreen {
                assertThatMessageDetailsIsDisplayed()
                clickReplyButton()
            }
            NewMessageScreen {
                fillMessageBody(bodyForReply)
                tapSendMessage()
            }
        }
        step("Check if message is visible") {
            MessageDetailsScreen {
                assertThatMessageDetailsIsDisplayed()
                assertThatMessageWithBodyIsDisplayed(bodyForReply)
            }
        }
    }
}