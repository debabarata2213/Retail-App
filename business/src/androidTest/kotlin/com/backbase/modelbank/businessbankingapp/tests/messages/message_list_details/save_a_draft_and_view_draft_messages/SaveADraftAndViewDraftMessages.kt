package com.backbase.modelbank.businessbankingapp.tests.messages.message_list_details.save_a_draft_and_view_draft_messages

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
    feature = "Message List & Details",
    subfeature = "Save a draft and view draft messages"
)
class SaveADraftAndViewDraftMessages: BaseTest() {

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
    fun saveADraftAndViewDraftMessages() = run {
        step("Save a draft message with a topic, subject, and body") {
            MessagesScreen {
                assertThatMessageJourneyIsDisplayed()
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