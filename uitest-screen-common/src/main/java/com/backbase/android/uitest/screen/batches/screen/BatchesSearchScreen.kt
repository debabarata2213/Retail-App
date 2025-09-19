package com.backbase.android.uitest.screen.batches.screen

import android.view.View
import com.backbase.android.business.journey.batches.R
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

object BatchesSearchScreen : Screen<BatchesSearchScreen>() {

    private val searchField = KEditText { withId(R.id.search_src_text) }

    fun openFirstBatchInList() {
        batchesListRecycler.isDisplayed()
        batchesListRecycler
            .childAt<BatchTile>(0) {
                batchType.click()
            }
    }

    fun searchWithKeyword(keyword: String) {
        searchField.replaceText(keyword)
        closeSoftKeyboard()
    }

    fun verifySearchFieldIsDisplayed() {
        searchField.isDisplayed()
    }

    fun resultListIsDisplayed () {
        batchesListRecycler.isDisplayed()
    }

    private val batchesListRecycler: KRecyclerView = KRecyclerView(
        builder = {
            withId(R.id.recyclerView)
        },
        itemTypeBuilder = {
            itemType(BatchesSearchScreen::BatchTile)
        }
    )

    private class BatchTile(matcher: Matcher<View>) : KRecyclerItem<BatchTile>(matcher) {
        val batchType = KTextView(matcher) { withId(R.id.txtPaymentType) }
    }
}
