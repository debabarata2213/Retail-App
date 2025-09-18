package com.backbase.modelbank.businessbankingapp.tests.messages.compose_message.compose_a_message_with_a_topic_a_subject_and_a_body

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.messages.MessagesScreen
import com.backbase.android.uitest.screen.messages.NewMessageScreen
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
    feature = "Compose Message",
    subfeature = "Compose a message with a topic, a subject, and a body"
)
class ComposeAMessageWithATopicASubjectAndABody: BaseTest() {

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
    }

    @Test
    fun composeMessageWithATopicASubjectAndABody() = run {
        step("Compose a message with a topic, subject, and body") {
            MessagesScreen {
                assertThatMessageJourneyIsDisplayed()
                tapCreateMessageButton()
            }
            NewMessageScreen {
                selectTopicFromTopicList()
                fillSubject(subject)
                fillMessageBody(body)
                tapSendMessage()
            }
        }
        step("Check that the message is in the sent list") {
            MessagesScreen {
                tapSentMessages()
                assertThatMessageWithBodyIsInSentList(subject)
            }
        }
    }
}