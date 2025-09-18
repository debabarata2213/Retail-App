package com.backbase.android.uitest.util

import com.mailosaur.MailosaurClient
import com.mailosaur.models.MessageSearchParams
import com.mailosaur.models.SearchCriteria
import org.junit.Assert.assertNotNull

class MailosaurHelper(
    private val apiKey: String,
    private val serverId: String
) {

    fun getCodeFromEmail(fullEmailAddress: String): String {

        val mailosaur = MailosaurClient(apiKey)

        val params = MessageSearchParams().apply {
            withTimeout(60000)
            withServer(serverId)
            withReceivedAfter(System.currentTimeMillis() - 60000)
        }

        val criteria = SearchCriteria().apply {
            withSentTo(fullEmailAddress)
        }

        val message = mailosaur.messages().get(params, criteria)

        assertNotNull(message)
        return message.subject().split(" - ")[1]
    }
}