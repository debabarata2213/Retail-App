package com.backbase.modelbank.retailbankingapp.tests.real_time_communication.live_chat.send_a_message

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.help.HelpScreen
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.android.uitest.screen.rtc.RtcLiveChatScreen
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Real Time Communication")
@TestMapping(
    journey = "Real Time Communication",
    feature = "Live Chat",
    subfeature = "Send a message"
)
class SendAMessage : BaseTest() {

    @Before
    fun setUp() = run {
        step("Login app and go to Help") {
            application(appInitializationRule) {
                TopBar {
                    openHelp()
                }
            }
        }
        step("Open new chat") {
            HelpScreen {
                openLiveChat()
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
    fun sendAMessage() = run {
        step("Send message and check if it is displayed on the messages screen") {
            val randomMessage = TestData().randomString(40)
            RtcLiveChatScreen {
                flakySafely (15000){
                    checkIfMessageRecyclerIsDisplayed()
                    sendMessageWithText(randomMessage)
                    checkMessageRecyclerContainsMessage(randomMessage)
                }
            }
        }
    }
}