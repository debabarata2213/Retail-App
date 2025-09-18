package com.backbase.modelbank.retailbankingapp.tests

import android.os.Build
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.rule.GrantPermissionRule
import com.backbase.android.uitest.screen.account_and_transactions.AccountsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.accounts_statements.AccountsStatementScreen
import com.backbase.android.uitest.screen.cards.card_details.CardDetailsScreen
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.contacts_retail.ContactsListScreen
import com.backbase.android.uitest.screen.contacts_retail.ContactsScreen
import com.backbase.android.uitest.screen.dashboard.DashboardScreen
import com.backbase.android.uitest.screen.help.HelpScreen
import com.backbase.android.uitest.screen.identity.IdentityPasscodeScreen
import com.backbase.android.uitest.screen.identity.IdentityWelcomeBackScreen
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.android.uitest.screen.messages.MessagesScreen
import com.backbase.android.uitest.screen.moremenu.AvatarScreen
import com.backbase.android.uitest.screen.notifications.MarketingPreferencesScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferResultScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferReviewScreen
import com.backbase.android.uitest.screen.retail_payments.MakeTransferScreen
import com.backbase.android.uitest.screen.retail_payments.MoveMoneyScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransferScreen
import com.backbase.android.uitest.screen.retail_payments.scheduledTransfers.ScheduledTransfersData
import com.backbase.android.uitest.screen.settings.SettingsScreen
import com.backbase.android.uitest.screen.userprofile.personalinformation.UserProfileScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.RetailActivity
import com.backbase.modelbank.retailbankingapp.RetailApplication
import com.backbase.modelbank.retailbankingapp.screen.TopBar
import com.backbase.modelbank.retailbankingapp.screen.billpayssoScreen.BillPaySSOScreen
import com.backbase.modelbank.retailbankingapp.screen.deposit.DepositMenuScreen
import com.backbase.modelbank.retailbankingapp.screen.deposit.depositCheck.DepositCheckToAccountScreen
import com.backbase.modelbank.retailbankingapp.screen.financial_insights.InsightsScreen
import com.backbase.modelbank.retailbankingapp.screen.locale_selector.LocaleSelectorScreen
import com.backbase.modelbank.retailbankingapp.screen.notifications.NotificationJourney
import com.backbase.modelbank.retailbankingapp.screen.places.PlacesMapScreen
import com.backbase.modelbank.retailbankingapp.screen.pockets.PocketsScreen
import com.backbase.android.uitest.screen.rtc.RtcLiveChatScreen
import com.backbase.modelbank.retailbankingapp.screen.self_enrollment.SelfEnrollmentScreen
import com.backbase.modelbank.retailbankingapp.tests.common.ScreenRecordingRuleChain
import com.backbase.modelbank.retailbankingapp.tests.common.ScreenShotRuleChain
import com.backbase.modelbank.retailbankingapp.tests.common.getUserContent
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import org.junit.After
import org.junit.Before
import org.junit.Ignore
import org.junit.Rule
import org.junit.Test
import org.junit.rules.RuleChain

class SanityTests : TestCase() {

    private val context = InstrumentationRegistry.getInstrumentation().context
    val userData = getUserContent(context, "identityAuthenticationCredentials.json")

    @get:Rule
    val screenRecordingRule: RuleChain = ScreenRecordingRuleChain()

    @get:Rule
    val mRuntimePermissionRule: GrantPermissionRule =
        if (Build.VERSION.SDK_INT >= 33) {
            GrantPermissionRule.grant(
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
                android.Manifest.permission.POST_NOTIFICATIONS,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            )

        } else {
            GrantPermissionRule.grant(
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
                android.Manifest.permission.ACCESS_FINE_LOCATION
            )
        }

    @get:Rule
    val screenShotRule: RuleChain = ScreenShotRuleChain()

    @get:Rule
    val appInitializationRule = RetailApplication.InitializationRule()

    @Before
    fun setUp() {
        application(appInitializationRule) {
            launch<RetailActivity>()
            LocaleSelectorScreen {
                tapOnContinue()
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
    fun test_navigate_to_dashboard() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to dashboard") {
            MainBottomMenuScreen {
                screenIsDisplayed()
                openDashboard()
            }
            DashboardScreen {
                validateDashboardJourney()
            }
        }
    }

    @Test
    fun test_navigate_to_account_details() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to account details") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
            AccountsScreen {
                assertIfAccountsScreenIsDisplayed()
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                checkIfDetailButtonDisplayedOnTransactionScreen()
                tapDetailsButton()
            }
            AccountsDetailScreen {
                assertIfAccountsDetailScreenIsDisplayed()
                pressBack()
                pressBack()
            }
        }
    }

    @Test
    fun test_navigate_to_account_statements() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to account statements") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                tapStatementsButton()
            }
            AccountsStatementScreen {
                assertAccountsStatementsIsDisplayed()
                pressBack()
                pressBack()
            }
        }
    }

    @Test
    fun test_navigate_to_cards() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to cards") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
            TopBar {
                openCards()
            }
            CardDetailsScreen {
                checkIfCardScreenDisplayed()
            }
        }
    }

    @Test
    fun test_navigate_to_make_transfer() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to move money") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
            }
            TopBar {
                openMoveMoney()
            }
            MoveMoneyScreen {
                checkIfMoveMoneyScreenIsDisplayed()
                openMakeTransfer()
            }
            MakeTransferScreen {
                checkIfMakeTransferScreenDisplayed()
                pressBack()
            }
            MainBottomMenuScreen {
                openAccounts(bottomMenuPosition = 1)
            }
        }
    }

    @Test
    fun test_navigate_to_m2m() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to send money to someone") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
            }
            TopBar {
                openMoveMoney()
            }
            MoveMoneyScreen {
                openSendMoneyToSomeone()
            }
            ContactsListScreen {
                checkIfContactListScreenOpened()
                pressBack()
            }
        }
    }

    @Test
    fun test_navigate_to_payment_activity() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to payment activity") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
            }
            TopBar {
                openScheduledTransfers()
            }
            ScheduledTransferScreen {
                checkIfScheduledTransferScreenDisplayed()
                pressBack()
            }
            MainBottomMenuScreen {
                openAccounts(bottomMenuPosition = 1)
            }
        }
    }

    @Test
    @Ignore("Data issue on environment")
    fun test_navigate_to_bill_pay() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to Bill pay") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
            }
            TopBar {
                openMoveMoney()
            }
            BillPaySSOScreen {
                openBillPay()
                verifyBillPaySSO()
                pressBack()
            }
            MainBottomMenuScreen {
                openAccounts(bottomMenuPosition = 1)
            }
        }
    }

    @Test
    fun test_navigate_to_deposit_check() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to Deposit Check") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
            }
            MoveMoneyScreen {
                openDepositCheck()
            }
            DepositMenuScreen {
                openDepositACheck()
            }
            DepositCheckToAccountScreen {
                flakySafely(16000) {
                    checkIfDepositCheckTutorialScreenDisplayed()
                }
                pressBack()
            }
        }
    }

    @Test
    fun test_navigate_to_notifications() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to notifications") {
            TopBar {
                openNotifications()
            }
        }
        step("Check if notification list screen is displayed") {
            NotificationJourney {
                checkNotificationsListScreenIsDisplayed()
                pressBack()
            }
        }
    }

    @Test
    fun test_navigate_to_financial_insights() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to Financial insights") {
            TopBar {
                openInsightsFromTopBar()
            }
            InsightsScreen {
                assertPeriodNameIsDisplayed()
                pressBack()
            }
            MainBottomMenuScreen {
                openAccounts(bottomMenuPosition = 1)
            }
        }
    }

    @Test
    fun test_navigate_to_pockets() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Navigate to pockets") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
            }
            TopBar {
                openPockets()
            }
            PocketsScreen {
                skipWelcomeScreen()
                checkIfPocketScreenDisplayed()
                pressBack()
            }
            MainBottomMenuScreen {
                openAccounts(bottomMenuPosition = 1)
            }
        }
    }

    @Test
    fun test_navigate_to_user_profile() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Check if User Profile Journey displayed") {
            TopBar {
                clickOnAvatar()
            }
            AvatarScreen {
                openProfileAndSecurity()
            }
            SettingsScreen {
                openUserProfile()
            }
            UserProfileScreen {
                checkIfUserProfileIsDisplayed()
                pressBack()
                pressBack()
                pressBack()
            }
            MainBottomMenuScreen {
                openAccounts(bottomMenuPosition = 1)
            }
        }
    }

    @Test
    fun test_navigate_to_messages() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Check if Messages Journey displayed") {
            TopBar {
                openHelp()
            }
            HelpScreen {
                openMessages()
            }
            MessagesScreen {
                assertThatMessageJourneyIsDisplayed()
                pressBack()
            }
            MainBottomMenuScreen {
                openAccounts(bottomMenuPosition = 1)
            }
        }
    }

    @Test
    fun test_navigate_to_marketing_preferences_screen() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Check if Marketing Preferences screen displayed") {
            TopBar {
                clickOnAvatar()
            }
            AvatarScreen {
                openMarketingPreferences()
            }
            MarketingPreferencesScreen {
                screenIsDisplayed()
            }
        }
    }

    @Test
    @Ignore
    fun test_navigate_to_places() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Check if Places Journey displayed") {
            TopBar {
                openHelp()
            }
            HelpScreen {
                openPlaces()
            }
            PlacesMapScreen {
                if (denyRationaleAlert()) {
                    checkMapViewVisible()
                } else {
                    if (checkNoResultsFoundAlert()) {
                        clickOkOnNoResultFoundAlert()
                    }
                    checkMapViewVisible()
                }
                pressBack()
            }
            MainBottomMenuScreen {
                openAccounts(bottomMenuPosition = 1)
            }
        }
    }

    @Test
    fun test_navigate_to_live_chat() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Check if Live Chat Journey displayed") {
            TopBar {
                openHelp()
            }
            HelpScreen {
                openLiveChat()
            }
            flakySafely(timeoutMs = 16000) {
                RtcLiveChatScreen {
                    checkIfMessageRecyclerIsDisplayed()
                    pressBack()
                }
            }
        }
    }

    @Test
    fun test_navigate_to_contacts() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Check if Contacts Journey displayed") {
            MainBottomMenuScreen {
                openAccounts(R.id.retailMoveMoneyTab)
            }
            TopBar {
                openMoveMoney()
            }
            MoveMoneyScreen {
                openContacts()
            }
            ContactsScreen {
                checkContactsListHasAtLeastOneResult()
                pressBack()
            }
            MainBottomMenuScreen {
                openAccounts(bottomMenuPosition = 1)
            }
        }
    }

    @Test
    fun test_logging_out() = run {
        SelfEnrollmentScreen.login()
        application(appInitializationRule) {
            authenticate(
                userData.username,
                password = userData.password,
                passcode = userData.passcode
            )
        }
        step("Logout from the application and check if Welcome screen displayed") {
            TopBar {
                clickOnAvatar()
            }
            AvatarScreen {
                clickLogoutButton()
            }
            IdentityWelcomeBackScreen {
                screenIsDisplayed()
            }
        }
    }

    @Test
    fun givenTransactionCompletedWithNowOption_WhenTransferredAccountOpened_ThenTransactionDisplayed() =
        run {
            SelfEnrollmentScreen.login()
            application(appInitializationRule) {
                authenticate(
                    userData.username,
                    password = userData.password,
                    passcode = userData.passcode
                )
            }
            var toAccountName = ""
            step("Creating payment with now option in make transfer screen") {
                MainBottomMenuScreen {
                    openAccounts(R.id.retailMoveMoneyTab)
                }
                TopBar {
                    openMoveMoney()
                }
                MoveMoneyScreen {
                    openMakeTransfer()
                }
                MakeTransferScreen {
                    flakySafely(timeoutMs = 16_000) {
                        tapFrom()
                        selectAccount(2)
                        tapTo()
                        selectAccount(0)
                        toAccountName = getToAccountName()
                        fillDescription(description = ScheduledTransfersData.description)
                        fillAmount(amount = ScheduledTransfersData.amount)
                        tapOnReview()
                    }
                }
                MakeTransferReviewScreen {
                    tapSubmit()
                }
                IdentityPasscodeScreen {
                    enterPasscodeForTransaction(userData.passcode)
                }
                MakeTransferResultScreen {
                    flakySafely(timeoutMs = 16_000) {
                        checkIfMakeTransferResultScreenIsDisplayed()
                        tapDone()
                    }
                }
                MainBottomMenuScreen {
                    openAccounts(R.id.retailAccountsTab)
                }
                AccountsScreen {
                    tapAccountWithName(toAccountName)
                }
                AccountsTransactionsScreen {
                    tapFirstTransaction()
                }
                AccountsTransactionsDetailScreen {
                    checkIfTransactionIsSuccessful(ScheduledTransfersData.description)
                }
            }
        }
}