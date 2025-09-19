package com.backbase.android.uitest.screen.userprofile.personalinformation

import android.view.View
import com.backbase.android.identity.journey.userprofile.R
import io.github.kakaocup.kakao.common.builders.ViewBuilder
import io.github.kakaocup.kakao.common.views.KBaseView
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.text.KTextView
import org.hamcrest.Matcher

class UserProfileScreenCard(function: ViewBuilder.() -> Unit) :
    KBaseView<KView>(function),
    UserProfileScreenCardInteractions,
    UserProfileScreenCardAssertions {

    private val addBtn = KTextView {
        isDescendantOfA(function)
        withId(R.id.userProfileJourney_personalInformationScreen_addDataTitle)
    }
    private val recyclerView = KRecyclerView(
        {
            isDescendantOfA(function)
            withId(R.id.userProfileJourney_personalInformationScreen_cardContent_recyclerView)
        },
        itemTypeBuilder = {
            itemType(::UserProfileScreenCardItem)
        }
    )

    val numberOfItems: Int
        get() = recyclerView.getSize()

    // UserProfileScreenAssertions
    override val isAbleToAddNewData: Boolean
        get() = try {
            addBtn.isDisplayed()
            true
        } catch (_: Throwable) {
            false
        }

    override fun containsChildCount(count: Int) {
        assert(count == recyclerView.getSize())
    }

    override fun lastCardContainsData(address: String, type: String, isPrimary: Boolean) {
        recyclerView {
            lastChild<UserProfileScreenCardItem> {
                header {
                    containsText(type)
                    if (isPrimary) {
                        containsText("(primary)")
                    }
                }
                text {
                    containsText(address)
                }
            }
        }
    }

    // UserProfileScreenInteractions
    override fun addData() {
        addBtn.click()
    }

    override fun editData(address: String) {
        recyclerView {
            childWith<UserProfileScreenCardItem> {
                withDescendant { withText(address) }
            } perform {
                click()
            }
        }
    }

    override fun editLast() {
        recyclerView {
            lastChild<UserProfileScreenCardItem> {
                click()
            }
        }
    }

}

interface UserProfileScreenCardInteractions {
    fun addData()

    fun editData(address: String)

    fun editLast()
}

interface UserProfileScreenCardAssertions {
    val isAbleToAddNewData: Boolean

    fun containsChildCount(count: Int)

    fun lastCardContainsData(address: String, type: String, isPrimary: Boolean)
}

class UserProfileScreenCardItem(parent: Matcher<View>) : KRecyclerItem<UserProfileScreenCardItem>(parent) {
    val header = KTextView(parent) { withId(R.id.userProfileJourney_personalInformationScreen_cardHeading) }
    val text = KTextView(parent) { withId(R.id.userProfileJourney_personalInformationScreen_cardBody) }
}
