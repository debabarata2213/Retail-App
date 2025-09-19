package com.backbase.modelbank.retailbankingapp.tests.messages.compose_message.compose_a_message_with_a_topic_a_subject_and_a_body

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.help.HelpScreen
import com.backbase.android.uitest.screen.messages.MessagesScreen
import com.backbase.android.uitest.screen.messages.NewMessageScreen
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
    feature = "Compose Message",
    subfeature = "Compose a message with a topic, a subject, and a body"
)
class ComposeAMessageWithATopicASubjectAndABody: BaseTest() {

    private val subject = TestData().randomString(10)
    private val body = TestData().randomString(20)

    @Before
    fun setUp() {
        application(appInitializationRule) {
            TopBar {
                openHelp()
            }
        }
    }

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun composeAMessageWithATopicASubjectAndABody() = run {
        HelpScreen {
            flakySafely(16000) {
                openMessages()
            }
        }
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