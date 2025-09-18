package com.backbase.modelbank.businessbankingapp.tests.real_time_communication.live_chat.start_a_new_live_chat_conversation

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
    subfeature = "Start a new live chat conversation"
)
class StartANewLiveChatConversation: BaseTest() {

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
            endEmptyChat()
        }
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun startANewLiveChatConversation() = run {
        step("Validate new conversation is started") {
            RtcLiveChatScreen {
                flakySafely (15000) {
                    checkIfMessageRecyclerIsDisplayed()
                    checkMessageRecyclerContainsDefaultMessage()
                }
            }
        }
    }
}