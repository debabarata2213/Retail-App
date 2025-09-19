import com.backbase.android.uitest.screen.account_and_transactions.AccountsChangeTransactionCategoryScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsData
import com.backbase.android.uitest.screen.account_and_transactions.AccountsScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsDetailScreen
import com.backbase.android.uitest.screen.account_and_transactions.AccountsTransactionsScreen
import com.backbase.android.uitest.screen.account_and_transactions.getRandomCategory
import com.backbase.android.uitest.screen.common.application
import com.backbase.android.uitest.screen.menu.MainBottomMenuScreen
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.tests.common.BaseTest
import com.backbase.modelbank.retailbankingapp.utils.TestMapping
import io.qameta.allure.kotlin.junit4.Tag
import org.junit.After
import org.junit.Before
import org.junit.Test

@Tag("Accounts Transactions")
@TestMapping(
    journey = "Accounts Transactions",
    feature = "Transaction List Details",
    subfeature = "Change The Transaction Category"
)
class ChangeTheTransactionCategory : BaseTest() {

    @Before
    fun setUp() {
        application(appInitializationRule) {
            MainBottomMenuScreen {
                openAccounts(R.id.retailAccountsTab)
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
    fun transaction_list_details_change_the_transaction_category() = run {
        step("Open transaction details screen and tap on category chip") {
            AccountsScreen {
                tapOnFirstAccount()
            }
            AccountsTransactionsScreen {
                AccountsData.firstTransactionTitle = getFirstTransactionName()
                AccountsData.currentTransactionCategory = getFirstTransactionCategoryName()
                tapFirstTransaction()
            }
            AccountsTransactionsDetailScreen {
                assertIfTransactionDetailElementsAreDisplayed()
                assertTransactionDetailsContainsTitle(AccountsData.firstTransactionTitle)
                assertTransactionDetailsContainsTitle(AccountsData.currentTransactionCategory)
                tapOnChipWithText(AccountsData.currentTransactionCategory)
            }
        }

        step("Tap on first category to change the transaction category") {
            AccountsChangeTransactionCategoryScreen {
                assertChangeTransactionCategoryScreenDisplayed()
                assertCategoryIsSelected(AccountsData.currentTransactionCategory)
                tapOnSearchButton()
                AccountsData.newTransactionCategory = getRandomCategory(AccountsData.currentTransactionCategory)
                searchWithText(AccountsData.newTransactionCategory)
                assertCategoryIsDisplayed(AccountsData.newTransactionCategory)
                tapOnCategory(AccountsData.newTransactionCategory)
                assertCategoryIsSelected(AccountsData.newTransactionCategory)
                clickConfirmButton()
            }
        }

        step("Navigate back to transaction details screen and verify the category change") {
            AccountsTransactionsDetailScreen {
                assertIfTransactionDetailElementsAreDisplayed()
                assertTransactionDetailsContainsTitle(AccountsData.newTransactionCategory)
            }
        }
    }
}