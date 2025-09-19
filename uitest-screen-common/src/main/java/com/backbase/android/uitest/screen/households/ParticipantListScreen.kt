package com.backbase.android.uitest.screen.households

import android.view.View
import com.backbase.android.retail.journey.households.R
import com.backbase.android.uitest.screen.common.clickOnViewWithId
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import org.hamcrest.Matcher

object ParticipantListScreen : Screen<ParticipantListScreen>(){
    private val participantList = KRecyclerView(
        builder = { withId(R.id.householdsJourney_participantListScreen_recyclerView) },
        itemTypeBuilder = { itemType(ParticipantListScreen::ParticipantItem) }
    )
    private val stateView =  KView {withId(R.id.householdsJourney_participantListScreen_stateView)}

    internal class ParticipantItem(parent: Matcher<View>) : KRecyclerItem<ParticipantItem>(parent) {

    }


    fun checkIfOnBoardingFlowIsLaunched() {
        // validate onboarding flow
    }

    fun performCreateNewAccount() {
        clickOnViewWithId(R.id.householdsJourney_participantListScreen_fab)
    }

    fun tapOnFirstAccount() {
        participantList {
            firstChild<ParticipantItem> {
                click()
            }
        }
    }

    fun tapOnParticipantWithName(name: String) {
        val participant = participantList.childWith<ParticipantItem> {
            withDescendant {
                withText(name)
            }
        }
        participant {
            scrollTo()
            isDisplayed()
            click()
        }
    }
}