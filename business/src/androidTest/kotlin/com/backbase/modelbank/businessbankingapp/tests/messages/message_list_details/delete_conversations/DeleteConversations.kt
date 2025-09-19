package com.backbase.modelbank.businessbankingapp.tests.messages.message_list_details.delete_conversations

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.messages.MessageDetailsScreen
import com.backbase.android.uitest.screen.messages.MessagesScreen
import com.backbase.android.uitest.screen.messages.helpers.MessagesProvider
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Messages")
@TestMapping(
    journey = "Messages",
    feature = "Message List & Details",
    subfeature = "Delete conversations"
)
class DeleteConversations: BaseTest() {

    private val subject = TestData().randomString(10)
    private val body = TestData().randomString(20)

    @Before
    fun setup() = run {
        step("Authorize and navigate to messages") {
            authorize()
            HeaderTab {
                tapOnAvatar()
            }
            moreMenuScreen {
                tapMessagesButton(R.string.bb_more_menu_item_title_messages)
            }
        }
        step("Compose a message with a topic, subject, and body") {
            MessagesProvider().sendMessageWithSubjectAndBody(subject, body)
        }
    }

    @Test
    fun deleteConversations() = run {
        step("Check if message is sent") {
            MessagesScreen {
                tapSentMessages()
                assertThatMessageWithBodyIsInSentList(subject)
                tapSentMessageWithSubject(subject)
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