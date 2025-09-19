package com.backbase.android.uitest.screen.contacts_retail

import android.annotation.SuppressLint
import android.view.View
import com.backbase.android.uitest.screen.R
import com.backbase.android.business.journey.contactsmanager.R as contactR
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object ContactsDetailScreen : Screen<ContactsDetailScreen>() {

    @SuppressLint("PrivateResource")
    private val doneBtn = KTextView { withText(R.string.contacts_success_delete_done) }
    private val deleteAlertTxt = KTextView { withText(R.string.contacts_alerts_deleteConfirmation_options_confirm) }
    private val contactNameTxt = KTextView { withId(contactR.id.contactNameTitle) }
    private val editBtn = KImageView { withId(contactR.id.buttonEditAction) }
    private val deleteBtn = KImageView { withId(contactR.id.buttonDeleteContact) }
    private val contactDetailsListViewRecycler =
        KRecyclerView(builder = {
            withId(contactR.id.contactDetailsListView)
        },
            itemTypeBuilder = { itemType(::Item) }
        )

    internal class Item(parent: Matcher<View>) : KRecyclerItem<Item>(parent) {
        val accountName = KTextView(parent) {
            withId(contactR.id.text)
            withSibling { withText(contactR.string.bcm_contact_details_info_name_title) }
        }
        val accountNumber = KTextView(parent) {
            withId(contactR.id.text)
            withSibling { withText(contactR.string.bcm_contact_form_label_account_number)}
        }
    }

    fun checkContactNameOnCardWith(contactName: String) {
        contactDetailsListViewRecycler.childAt<Item>(0) {
            accountName.hasText(contactName)
        }
    }

    fun checkAccountNumberWith(expectedAccountNumber: String) {
        contactDetailsListViewRecycler.childAt<Item>(1) {
            accountNumber.hasText(expectedAccountNumber)
        }
    }

    fun checkContactNameIsDisplayed() {
        contactNameTxt.isDisplayed()
    }

    fun checkContactNameWith(contactName: String) {
        contactNameTxt.hasText(contactName)
    }

    fun tapDeleteButton() {
        deleteBtn.click()
    }

    fun tapDeleteAlert() {
        deleteAlertTxt.click()
    }

    fun tapEditButton() {
        editBtn.click()
    }

    fun tapDoneButton() {
        doneBtn.click()
    }

    private fun formatToIban(input: String): String {
        return input.replace("(.{4})".toRegex(), "$1 ").trim()
    }
}