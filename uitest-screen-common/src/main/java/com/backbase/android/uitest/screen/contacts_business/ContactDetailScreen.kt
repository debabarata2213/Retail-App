package com.backbase.android.uitest.screen.contacts_business

import com.backbase.android.business.journey.contactsmanager.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.tabs.KTabLayout
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import com.backbase.android.business.journey.contactsmanager.R as cmjR

object ContactDetailScreen : Screen<ContactDetailScreen>() {

    private val contactAccountsTab = KTabLayout { withId(cmjR.id.contactAccountsTab) }
    private val editAccountDataButton = KButton { withId(R.id.buttonEditAction) }
    private val deleteContactButton = KButton { withId(cmjR.id.buttonDeleteContact) }
    private val contactName = KTextView { withId(R.id.contactNameTitle) }
    private val contactInfo = KView { withId(R.id.contactDetailsListView) }
    private val contactDeletedText = KTextView { withText(cmjR.string.bcm_contact_details_delete_approved_success_title) }
    private val doneButton = KButton { withId(R.id.buttonPrimary) }
    private val deleteDialogButton = KButton {
        withId(android.R.id.button1)
        withText(R.string.bcm_contact_details_delete_dialog_secondary_button_title)
    }
    private val doneText =
        KTextView { withText(cmjR.string.bcm_add_contact_confirmation_primary_button_title) }
    private val firstAccountName = KTextView {
        withId(R.id.primaryText)
        withSibling {
            withId(R.id.secondaryText)
        }
        isDescendantOfA {
            withId(R.id.contactAccountsTabVP)
        }
    }
    private val firstAccountNumber = KTextView {
        withId(R.id.secondaryText)
        withSibling {
            withId(R.id.primaryText)
        }
        isDescendantOfA {
            withId(R.id.contactAccountsTabVP)
        }
    }
    private val approveButton = KButton {
        withId(R.id.buttonApprove)
        withSibling {
            withId(R.id.buttonsGroup)
        }
    }
    private val rejectButton = KButton {
        withId(R.id.buttonReject)
        withSibling {
            withId(R.id.buttonsGroup)
        }
    }

    fun hasContactName() {
        contactName.isDisplayed()
    }

    fun hasContactInfo() {
        contactInfo.isDisplayed()
    }

    fun hasAccountNumber(accountNumber: String) {
        firstAccountNumber.containsText(accountNumber)
    }

    fun clickContactInfoTab() {
        contactAccountsTab.selectTabByText(cmjR.string.bcm_contact_details_contact_info_tab_title)
    }

    fun clickAccountsTab() {
        contactAccountsTab.selectTab(1)
    }

    fun clickApprove() {
        approveButton.click()
    }

    fun clickReject() {
        rejectButton.click()
    }

    fun clickDeleteContact() {
        deleteContactButton {
            isDisplayed()
            click()
        }
    }

    fun confirmDeleteDialog() {
        deleteDialogButton.click()
    }

    fun validateContactDeleted() {
        doneText.isDisplayed()
        contactDeletedText.isDisplayed()
        doneButton.click()
    }

    fun clickFirstAccount() {
        firstAccountName.click()
    }

    fun clickEditAccountData() {
        editAccountDataButton.click()
    }
}