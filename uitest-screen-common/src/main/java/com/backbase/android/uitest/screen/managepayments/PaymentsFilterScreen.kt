package com.backbase.android.uitest.screen.managepayments

import android.view.View
import com.backbase.android.business.journey.managepayments.R
import com.backbase.android.uitest.screen.common.MaterialDatePicker.chooseDateAndConfirm
import com.backbase.android.uitest.screen.managepayments.model.FilterStatus
import com.backbase.android.uitest.screen.omnipayments.model.FilterSchedule
import io.github.kakaocup.kakao.edit.KTextInputLayout
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.switch.KSwitch
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import java.math.BigDecimal
import java.time.LocalDate

object PaymentsFilterScreen : Screen<PaymentsFilterScreen>() {

    private val btnDateFromId = KTextView { withId(R.id.btnDateFrom) }
    private val btnDateToId = KTextView { withId(R.id.btnDateTo) }
    private val inputAmountMin = KTextInputLayout { withId(R.id.inputAmountMin) }
    private val inputAmountMax = KTextInputLayout { withId(R.id.inputAmountMax) }
    private val showResultsButton = KButton { withId(R.id.btnShowResults) }
    private val resetFilterButton = KButton { withId(R.id.action_reset) }

    fun setSchedule(schedule: FilterSchedule) {
        val switchSchedule = KSwitch { withId(schedule.switchId) }
        switchSchedule.click()
    }

    fun setStatus(status: FilterStatus) {
        recyclerViewStatus
            .childAt<PaymentStatus>(status.index) {
                scrollTo()
                statusName.isDisplayed()
                statusSwitch.isVisible()
                statusSwitch.click()
            }
    }

    fun setAmountMin(value: BigDecimal) {
        inputAmountMin.scrollTo()
        inputAmountMin.click()
        inputAmountMin.edit.replaceText(value.toString())
    }

    fun setAmountMax(value: BigDecimal) {
        inputAmountMax.scrollTo()
        inputAmountMax.click()
        inputAmountMax.edit.replaceText(value.toString())
    }

    fun setDateFrom(value: LocalDate) {
        btnDateFromId {
            scrollTo()
            isDisplayed()
            click()
        }
        chooseDateAndConfirm(value)
    }

    fun setDateTo(value: LocalDate) {
        btnDateToId {
            scrollTo()
            isDisplayed()
            click()
        }
        chooseDateAndConfirm(value)
    }

    fun clickShowResults() {
        showResultsButton.isDisplayed()
        showResultsButton.click()
    }

    fun clickResetMenuItem() {
        resetFilterButton.click()
    }

    private val recyclerViewStatus = KRecyclerView(
        builder = { withId(R.id.recyclerViewStatus) },
        itemTypeBuilder = {
            itemType {
                PaymentStatus(it)
            }
        }
    )

    private class PaymentStatus(matcher: Matcher<View>) : KRecyclerItem<PaymentStatus>(matcher) {
        val statusName = KTextView(matcher) { withId(R.id.txtStatusName) }
        val statusSwitch = KSwitch(matcher) { withId(R.id.checkBoxFilterStatus) }
    }
}