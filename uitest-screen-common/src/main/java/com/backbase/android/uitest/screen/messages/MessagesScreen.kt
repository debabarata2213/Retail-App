package com.backbase.android.uitest.screen.messages

import android.view.View
import com.backbase.android.uitest.screen.common.KViewsExtension.checkCondition
import com.backbase.engagementchannels.messages.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object MessagesScreen : Screen<MessagesScreen>() {

    private val sentTxt = KTextView { withText(R.string.messages_journey_messages_list_sent_title) }
    private val draftTxt = KTextView { withText(R.string.messages_journey_messages_list_drafts_title) }
    private val createMessageBtn = KButton { withContentDescription(R.string.messages_journey_messages_compose_title) }
    private val markAsUnreadBtn = KButton { withId(R.id.menu_messages_action_mode_mark_as_unread) }
    private val markAsReadBtn = KButton { withId(R.id.menu_messages_action_mode_mark_as_read) }

    private val draftMessagesRecyclerView : KRecyclerView = KRecyclerView({
        isDescendantOfA{withId(R.id.draftList)}
        withId(R.id.recycler)
        withDescendant {
            withId(R.id.avatarContainer)
        }
    }, itemTypeBuilder = {
        itemType(MessagesScreen::Item)
    })

    private val sentMessagesRecyclerView : KRecyclerView = KRecyclerView({
        isDisplayed()
        withId(R.id.recycler)
        withDescendant {
            withId(R.id.avatarContainer)
        }
    }, itemTypeBuilder = {
        itemType(::Item)
    })

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val unreadIcon = KView { withId(R.id.unreadIconView) }
    }

    fun setMessageWithTextAsUnread(messageText: String) {
        val isMessageUnread = sentMessagesRecyclerView.childWith<Item> {
            withDescendant { withText(messageText) }
        }.unreadIcon.checkCondition { isDisplayed() }

        if(!isMessageUnread) {
            sentMessagesRecyclerView.childWith<Item> {
                withDescendant { withText(messageText) }
            }.longClick()

            markAsUnreadBtn {
                isDisplayed()
                click()
            }
        }
    }

    fun setMessageWithTextAsRead(messageText: String) {
        sentMessagesRecyclerView.childWith<Item> {
            withDescendant { withText(messageText) }
        }.longClick()

        markAsReadBtn {
            isDisplayed()
            click()
        }
    }

    fun assertThatMessageJourneyIsDisplayed() {
        sentTxt.isDisplayed()
    }

    fun tapCreateMessageButton() {
        createMessageBtn.click()
    }

    fun tapSentMessages() {
        sentTxt {
            isDisplayed()
            click()
        }
    }

    fun tapOnDraftMessages() {
        draftTxt.click()
    }

    fun tapSentMessageWithSubject(subject: String) {
        sentMessagesRecyclerView.isDisplayed()
        sentMessagesRecyclerView.childWith<Item> {
            withDescendant {
                withText(subject)
            }
        }.click()
    }

    fun assertThatMessageWithBodyIsInSentList(expectedBody: String) {
        checkMessageWithBodyIsInList(sentMessagesRecyclerView, expectedBody)
    }

    fun assertThatMessageWithBodyIsNotInSentList(expectedBody: String) {
        checkMessageWithBodyIsNotInList(sentMessagesRecyclerView, expectedBody)
    }

    fun assertThatMessageWithBodyIsInDraftsList(expectedBody: String) {
        checkMessageWithBodyIsInList(draftMessagesRecyclerView, expectedBody)
    }

    private fun checkMessageWithBodyIsNotInList(recycler: KRecyclerView, expectedBody: String) {
        recycler.childWith<Item> {
            withDescendant {
                withText(expectedBody)
            }
        }.doesNotExist()

    }

    private fun checkMessageWithBodyIsInList(recycler: KRecyclerView, expectedBody: String) {
        recycler.isDisplayed()
        recycler.childWith<Item> {
            withDescendant {
                withText(expectedBody)
            }
        }.isDisplayed()
    }
}