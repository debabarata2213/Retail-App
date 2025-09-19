package com.backbase.modelbank.businessbankingapp.tests.contacts.approve_contacts.approve_or_reject_contact_createEdit_or_delete_requests

import com.backbase.android.uitest.screen.TestData
import com.backbase.android.uitest.screen.TestData.Companion.REJECTION_REASON
import com.backbase.android.uitest.screen.common.bottomHub
import com.backbase.android.uitest.screen.contacts_business.ContactConfirmationScreen
import com.backbase.android.uitest.screen.contacts_business.ContactApproveRejectCommentScreen
import com.backbase.android.uitest.screen.contacts_business.ContactDetailScreen
import com.backbase.android.uitest.screen.contacts_business.ContactAccountScreen
import com.backbase.android.uitest.screen.contacts_business.ContactListScreen
import com.backbase.android.uitest.screen.contacts_business.ContactSearchScreen
import com.backbase.android.uitest.screen.contacts_business.ContactsPendingApprovals
import com.backbase.modelbank.businessbankingapp.BaseTest
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub
import com.backbase.modelbank.businessbankingapp.tests.common.BottomHub.openMoveMoneyHub
import com.backbase.modelbank.businessbankingapp.tests.common.HeaderTab
import com.backbase.modelbank.businessbankingapp.tests.contacts.ContactProvider
import com.backbase.modelbank.businessbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.Before
import org.junit.Test

@Tag("Contacts")
@TestMapping(
    journey = "Contacts",
    feature = "Contact List & Details",
    subfeature = "Approve or reject contact create, edit or delete requests"
)
class ApproveOrRejectContactCreateEditOrDeleteRequests : BaseTest() {

    private val testData = TestData

    @Before
    fun setUp() = run {
        step("Navigating to list") {
            authorize(TestData.User.DUAL_APPROVAL_USER_2_UN)
            BottomHub {
                openMoveMoneyHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_contacts)
            }
        }
    }

    @Test
    fun approveNewContact() = run {
        val contactAndAccountName = "00" + TestData().randomString(8)
        step("Create a new contact") {
            ContactProvider().createAContactWithOneAccountAndName(contactAndAccountName)
        }
        step("Approve Contact") {
            ContactListScreen {
                hasApprovalsTile()
                hasContactsList()
                tapApprovalButton()
            }
            ContactsPendingApprovals {
                hasTabs()
                hasPendingApprovalsList()
                clickOnContactWithAccountName(contactAndAccountName)
            }
            ContactDetailScreen {
                hasContactName()
                clickApprove()
            }
            ContactApproveRejectCommentScreen {
                typeComment("Test comment")
                clickConfirm()
            }
            ContactConfirmationScreen {
                clickDone()
            }
            ContactsPendingApprovals {
                contactWithNameDoesNotExist(contactAndAccountName)
            }
        }
    }

    @Test
    fun rejectEditedContact() = run {
        val contactAndAccountName = "00" + TestData().randomString(8)
        val contactAndAccountNameUpdatedName = "000" + TestData().randomString(6)
        step("Create a new contact") {
            ContactProvider().createAContactWithOneAccountAndName(contactAndAccountName)
        }
        step("Approve Contact") {
            approveContact(contactAndAccountName)
        }

        step("Re-login to app with a different user") {
            baseTestTearDown()
            authorize(TestData.User.DUAL_APPROVAL_USER_1_UN)
            bottomHub {
                openMoveMoneyHub()
            }
            HeaderTab {
                tapOnHeaderTabWithText(R.string.bb_contacts)
            }
        }
        step("Approve Contact") {
            approveContact(contactAndAccountName)
        }
        step("Find this contact") {
            ContactListScreen {
                hasSearchField()
                clickSearchIcon()
            }
            ContactSearchScreen {
                searchWithKeyword(contactAndAccountName)
                clickContactWithIndex(0)
            }
            ContactDetailScreen {
                clickAccountsTab()
                clickFirstAccount()
                clickEditAccountData()
            }
            step("Edit contact") {
            ContactAccountScreen {
                clearFieldsOfForm(arrayOf(1,2))
                fillInEditAccountForm(
                    contactAndAccountNameUpdatedName,
                    testData.ACCOUNT_NUMBER,
                    null
                )
                pressSubmitButton()
                pressDoneButton()
                pressBack()
            }
        }
        }
        step("Reject contact edition") {
            ContactListScreen {
                tapApprovalButton()
            }
            ContactsPendingApprovals {
                hasTabs()
                hasPendingApprovalsList()
                clickContactWithUpdateRequest()
            }
            ContactDetailScreen {
                hasContactName()
                clickReject()
            }
            ContactApproveRejectCommentScreen {
                typeComment(REJECTION_REASON)
                clickConfirm()
            }
            ContactConfirmationScreen {
                clickDone()
            }
            ContactsPendingApprovals {
                pressBack()
            }
            ContactListScreen {
                validateContactNotInList(contactAndAccountNameUpdatedName)
            }
        }
    }

    private fun approveContact(contactName: String) {
        ContactListScreen {
            hasApprovalsTile()
            hasContactsList()
            tapApprovalButton()
        }
        ContactsPendingApprovals {
            hasTabs()
            hasPendingApprovalsList()
            clickOnContactWithAccountName(contactName)
        }
        ContactDetailScreen {
            hasContactName()
            clickApprove()
        }
        ContactApproveRejectCommentScreen {
            typeComment("Test comment")
            clickConfirm()
        }
        ContactConfirmationScreen {
            clickDone()
            pressBack()
        }
    }
}