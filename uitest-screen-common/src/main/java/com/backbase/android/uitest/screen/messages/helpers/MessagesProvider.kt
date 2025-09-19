package com.backbase.android.uitest.screen.messages.helpers

import com.backbase.android.uitest.screen.messages.MessagesScreen
import com.backbase.android.uitest.screen.messages.NewMessageScreen

class MessagesProvider {

    fun sendMessageWithSubjectAndBody(subject: String, body: String) {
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
}