package com.backbase.android.uitest.screen.batches.screen

import android.view.View
import com.backbase.android.business.journey.batches.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object BatchesListScreen : Screen<BatchesListScreen>() {

    private val searchBar = KEditText {
        withId(R.id.searchBar)
        isDisplayed()
        isDescendantOfA { withId(R.id.filtersHeader) }
    }
    private val searchBarFilterButtonId = KButton {
        withId(R.id.searchBarFilterButton)
        withParent { withId(R.id.searchBar) }
        isDescendantOfA { withId(R.id.filtersHeader) }
        isDisplayed()
    }

    private val batchesList = KView {
        withId(R.id.recyclerView)
    }

    fun clickSearchBar() {
        searchBar.isDisplayed()
        searchBar.click()
    }

    fun clickFilter() {
        searchBarFilterButtonId.click()
    }

    fun checkBatchesJourneyIsDisplayed() {
        searchBar.isDisplayed()
        batchesList.isDisplayed()
    }

    fun isAnyBatchInTheList() {
        batchesListRecycler.isDisplayed()
    }

    private val batchesListRecycler: KRecyclerView = KRecyclerView({
        withId(R.id.recyclerView)
        withDescendant {
            withId(R.id.cardView)
        }
    }, itemTypeBuilder = {
        itemType(BatchesListScreen::BatchType)
    })

    private class BatchType(parent: Matcher<View>) : KRecyclerItem<BatchType>(parent) {
        val batchType = KTextView(parent) { withId(R.id.txtPaymentType) }
    }
}
