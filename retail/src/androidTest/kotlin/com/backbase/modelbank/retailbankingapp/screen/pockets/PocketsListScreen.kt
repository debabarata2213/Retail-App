package com.backbase.modelbank.retailbankingapp.screen.pockets

import android.view.View
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.backbase.android.retail.journey.pockets.R
import com.backbase.android.uitest.screen.common.isDisplayedWithText
import com.backbase.android.uitest.screen.common.waitForView
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.progress.KProgressBar
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher
import java.util.concurrent.TimeUnit

object PocketsListScreen : Screen<PocketsListScreen>(){

    private val continueBtn = KButton { withId(R.id.pocketsJourney_tutorialScreen_nextAction) }
    private val newPocketBtn = KButton { withText(R.string.pockets_overview_buttons_createPocket) }
    private val createNewPocketBtn = KButton { withId(R.id.pocketsJourney_overviewScreen_fab) }
    private val pocketsRecyclerView = KRecyclerView(
        builder = { withId(R.id.pocketsJourney_overviewScreen_pocketList) },
        itemTypeBuilder = { itemType(::PocketItem) }
    )

    class PocketItem(parent: Matcher<View>) : KRecyclerItem<PocketItem>(parent) {
        val pocketName = KTextView(parent) { withId(R.id.pocket_journey_overview_item_title) }
        val pocketIcon = KImageView(parent) { withId(R.id.pocket_journey_overview_item_icon) }
        val currentAmount = KTextView(parent) { withId(R.id.pocket_journey_overview_item_subtitle_left) }
        val goalAmount = KTextView(parent) { withId(R.id.pocket_journey_overview_item_subtitle_right) }
        val progressBar = KProgressBar(parent) { withId(R.id.pocket_journey_overview_item_progress) }
        val completionPercentage = KTextView(parent) { withId(R.id.pocket_journey_overview_item_progress_caption_left) }
    }

    fun skipWelcomeScreen() {
        waitForView(R.id.pocketsJourney_tutorialScreen_nextAction,2, TimeUnit.SECONDS)
        continueBtn {
            isDisplayed()
            click()
        }
    }

    fun assertPocketListDoesNotContainPocket(pocketName: String) {
        KTextView {
            withId(R.id.pocket_journey_overview_item_title)
            withText(pocketName)
        }.assert { doesNotExist() }
    }

    fun clickOnCreatePocketButton() {
        if(isEmptyPocketScreenDisplayed()) {
            tapOnNewPocketButton()
        }
        else {
            tapOnCreatePocket()
        }
    }

    fun tapOnPocketByName(pocketName: String) {
        pocketsRecyclerView {
            isDisplayed()
            childWith<PocketItem> {
                withDescendant {
                    withText("Home$pocketName")
                }
            } perform {
                click()
            }
        }
    }

    fun assertIfPocketsListDisplayedWithPocket(pocketName: String) {
        pocketsRecyclerView {
            isDisplayed()
            childAt<PocketItem>(0) {
                pocketName {
                    withText(pocketName)
                    isDisplayed()
                }
                pocketIcon.isDisplayed()
                currentAmount.isDisplayed()
                goalAmount.isDisplayed()
                progressBar.isDisplayed()
                completionPercentage.isDisplayed()
            }
        }
    }

    private fun tapOnNewPocketButton() {
        newPocketBtn.click()
    }

    private fun tapOnCreatePocket() {
        createNewPocketBtn {
            isDisplayed()
            click()
        }
    }

    private fun isEmptyPocketScreenDisplayed() = isDisplayedWithText(R.string.pockets_overview_buttons_createPocket,15)
}