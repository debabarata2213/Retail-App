package com.backbase.modelbank.retailbankingapp.tests.messages.message_list_details.delete_conversations_single_or_in_bulk_sent_or_received

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.help.HelpScreen
import com.backbase.android.uitest.screen.messages.MessageDetailsScreen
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
    subfeature = "Delete conversations (single or in bulk & sent or received)"
)
class DeleteConversations: BaseTest() {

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
    fun deleteConversations() = run {
        step("Check if message is sent") {
            MessagesScreen {
                flakySafely (12000) {
                    tapSentMessages()
                    assertThatMessageWithBodyIsInSentList(subject)
                    tapSentMessageWithSubject(subject)
                }
            }
        }
        step("Delete the conversation") {
            MessageDetailsScreen {
                assertThatMessageDetailsIsDisplayed()
                clickDeleteButton()
                clickConfirmDeleteMessage()
            }
        }
        step("Assert that the message is deleted") {
            MessagesScreen {
                assertThatMessageWithBodyIsNotInSentList(subject)
            }
        }
    }
}