package com.backbase.modelbank.retailbankingapp.tests.messages.message_list_details.save_a_draft_and_view_draft_messages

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
    feature = "Message List & Details",
    subfeature = "Save a draft and view draft messages"
)
class SaveADraftAndViewDraftMessages: BaseTest() {

    private val subject = TestData().randomString(10)
    private val body = TestData().randomString(20)

    @Before
    fun setUp() = run {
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

    @After
    fun tearDown() {
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun saveADraftAndViewDraftMessages() = run {
        step("Save a draft message with a topic, subject, and body") {
            MessagesScreen {
                flakySafely(16000) {
                    assertThatMessageJourneyIsDisplayed()
                }
                tapCreateMessageButton()
            }
            NewMessageScreen {
                selectTopicFromTopicList()
                fillSubject(subject)
                fillMessageBody(body)
                tapOnCancelComposeMessage()
            }
        }
        step("Check if draft is displayed") {
            MessagesScreen {
                tapOnDraftMessages()
                assertThatMessageWithBodyIsInDraftsList(subject)
            }
        }
    }
}