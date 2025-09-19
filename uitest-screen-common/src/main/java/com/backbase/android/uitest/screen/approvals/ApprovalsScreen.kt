package com.backbase.android.uitest.screen.approvals

import android.view.View
import androidx.test.platform.app.InstrumentationRegistry.getInstrumentation
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiScrollable
import androidx.test.uiautomator.UiSelector
import androidx.test.uiautomator.Until
import com.backbase.android.business.journey.managepayments.R
import com.backbase.android.uitest.screen.approvals.formatter.AmountWithCurrencyFormatter.stripCurrencyFromAmount
import com.backbase.android.uitest.screen.common.getText
import com.backbase.android.uitest.screen.common.resourceName
import com.backbase.android.uitest.screen.common.waitForCondition
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit

object ApprovalsScreen : Screen<ApprovalsScreen>() {

    private val approveButton = KButton { withId(R.id.approveButton) }
    private val selectButton = KButton { withId(R.id.action_choose_approval) }

    fun hasSelectButton() {
        selectButton.isDisplayed()
    }

    fun clickSelectMenuItem() {
        selectButton.click()
    }

    fun tapOnThePayment(amount: String) {
        approvalsRecyclerView
            .childAt<Payment>(getPaymentPositionBy(amount)) {
                transferAmount.click()
            }
    }

    fun tapOnPaymentWith(position: Int) {
        approvalsRecyclerView
            .childAt<Payment>(position) {
                transferAmount.click()
            }
    }

    fun tapApproveButton() {
        approveButton.click()
    }

    fun assertPaymentExistWithAmount(amount: String, timeoutMillis: Long = 5000L) {
        val startTime = System.currentTimeMillis()
        var lastError: Throwable? = null

        while (System.currentTimeMillis() - startTime < timeoutMillis) {
            try {
                approvalsRecyclerView
                    .childAt<Payment>(getPaymentPositionBy(amount)) {
                        transferAmount.isDisplayed()
                    }
                return // Success! Exit if found
            } catch (e: Throwable) {
                lastError = e
                Thread.sleep(100) // Small delay before retry
            }
        }
        throw AssertionError("Payment with amount '$amount' not found after $timeoutMillis ms. Last error: ${lastError?.message}")
    }

    private fun getPaymentPositionBy(amount: String): Int {
        var position = 0
        var size = countPayments() - 1
        var actualPosition = 0
        while (position <= size) {
            loadMoreApprovalsAt(position)
            var transferAmountValue = ""
            approvalsRecyclerView.childAt<Payment>(position) {
                transferAmount.isDisplayed()
                val transferTileAmount = transferAmount.view.interaction.getText()
                transferAmountValue = stripCurrencyFromAmount(transferTileAmount)
            }

            if (transferAmountValue == amount) {
                actualPosition = position
                break
            }
            position++
            approvalsRecyclerView.scrollTo(position)
            if (position >= size) {
                size = countPayments()
            }
        }
        return actualPosition
    }

    private fun countPayments(): Int = approvalsRecyclerView.getSize()

    private val approvalsRecyclerView: KRecyclerView = KRecyclerView(
        builder = {
            withId(R.id.approvalsList)
            isDisplayed()
        },
        itemTypeBuilder = {
            itemType(ApprovalsScreen::Payment)
        }
    )

    private class Payment(matcher: Matcher<View>) : KRecyclerItem<Payment>(matcher) {
        val transferAmount = KTextView(matcher) {
            withId(R.id.amountText)
            isDisplayed()
            withAnyText()
        }
    }
    private fun UiSelector.id(resId: Int) =
        resourceId(getInstrumentation().targetContext.resources.getResourceName(resId))

    private fun loadMoreApprovalsAt(position: Int) {
        if(position%20 == 0 && position != 0) {
            UiScrollable(UiSelector().id(R.id.approvalsList)).flingForward()
            val progressBarGoneCondition = Until.gone(By.res(resourceName(R.id.progressBar)))
            waitForCondition(progressBarGoneCondition, 5000, TimeUnit.SECONDS)
            approvalsRecyclerView.scrollTo(position + 1)
        }
    }
}