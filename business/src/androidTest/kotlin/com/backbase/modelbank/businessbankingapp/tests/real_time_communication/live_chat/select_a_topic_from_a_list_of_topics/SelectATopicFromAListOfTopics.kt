package com.backbase.modelbank.businessbankingapp.tests.real_time_communication.live_chat.select_a_topic_from_a_list_of_topics

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.moremenu.moreMenuScreen
import com.backbase.android.uitest.screen.rtc.RtcLiveChatScreen
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Real Time Communication (RTC)")
@TestMapping(
    journey = "Real Time Communication (RTC)",
    feature = "Live Chat",
    subfeature = "Select a topic from a list of topics"
)
class SelectATopicFromAListOfTopics: BaseTest() {

    @Before
    fun setUp() = run {
        step("Authorize user") {
            authorize()
        }
        step("Open RTC") {
            HeaderTab {
                tapOnAvatar()
            }
            moreMenuScreen {
                tapLiveChatButton(R.string.bb_more_menu_item_title_rtc)
            }
        }
    }

    @After
    fun tearDown() {
        RtcLiveChatScreen {
            endNotEmptyChat()
        }
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun selectATopicFromAListOfTopics() = run {
        step("Select topic and check if it is displayed on the messages screen") {
            RtcLiveChatScreen {
                flakySafely (15000){
                    checkIfMessageRecyclerIsDisplayed()
                    val topicText = getFirstPredefinedTopicText()
                    chooseFirstPredefinedTopic()
                    checkMessageRecyclerContainsMessage(topicText)
                }
            }
        }
    }
}