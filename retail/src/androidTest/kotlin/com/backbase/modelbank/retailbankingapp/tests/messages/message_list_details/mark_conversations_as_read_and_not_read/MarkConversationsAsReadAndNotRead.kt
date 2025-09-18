package com.backbase.modelbank.retailbankingapp.tests.messages.message_list_details.mark_conversations_as_read_and_not_read

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.help.HelpScreen
import com.backbase.android.uitest.screen.messages.MessagesScreen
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
    subfeature = "Mark conversations as read and not read"
)
class MarkConversationsAsReadAndNotRead: BaseTest() {

    private val subject = TestData().randomString(10)
    private val body = TestData().randomString(20)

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
    fun markConversationAsReadAndUnread() = run {
        step("Check if message is sent") {
            MessagesScreen {
                flakySafely (16000) {
                    tapSentMessages()
                    assertThatMessageWithBodyIsInSentList(subject)
                }
            }
        }
        step("Set message as unread") {
            MessagesScreen {
                setMessageWithTextAsUnread(subject)
            }
        }
        step("Set message as read") {
            MessagesScreen {
                setMessageWithTextAsRead(subject)
            }
        }
    }
}