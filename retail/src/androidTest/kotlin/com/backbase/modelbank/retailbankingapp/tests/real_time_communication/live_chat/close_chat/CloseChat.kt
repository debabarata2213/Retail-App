package com.backbase.modelbank.retailbankingapp.tests.real_time_communication.live_chat.close_chat

import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.help.HelpScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.android.uitest.screen.rtc.RtcLiveChatScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Real Time Communication")
@TestMapping(
    journey = "Real Time Communication",
    feature = "Live Chat",
    subfeature = "Close chat"
)
class CloseChat : BaseTest() {

    @Before
    fun setUp() = run {
        step("Login app and go to Help") {
            application(appInitializationRule) {
                TopBar {
                    openHelp()
                }
            }
        }
    }

    @Test
    fun closeChat() = run {
        step("Open new chat") {
            HelpScreen {
                openLiveChat()
            }
        }
        step("Close chat") {
            RtcLiveChatScreen {
                endEmptyChat()
            }
        }
        step("Validate chat is closed") {
            HelpScreen {
                checkIfHelpScreenIsDisplayed()
            }
        }
    }
}