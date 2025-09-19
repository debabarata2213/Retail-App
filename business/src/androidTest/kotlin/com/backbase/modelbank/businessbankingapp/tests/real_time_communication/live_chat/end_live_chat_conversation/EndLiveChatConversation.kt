package com.backbase.modelbank.businessbankingapp.tests.real_time_communication.live_chat.end_live_chat_conversation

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
    subfeature = "End live chat conversation"
)
class EndLiveChatConversation: BaseTest() {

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
        application(appInitializationRule) {
            resetAuthenticate()
        }
    }

    @Test
    fun endLiveChatConversation() = run {
        step("Close chat") {
            RtcLiveChatScreen {
                endEmptyChat()
            }
        }
        step("Validate chat is closed") {
            moreMenuScreen {
                validateMenuItemIsDisplayed(R.string.bb_more_menu_item_title_rtc)
            }
        }
    }
}