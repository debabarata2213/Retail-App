package com.backbase.android.uitest.screen.dashboard

import android.view.View
import androidx.test.espresso.NoMatchingViewException
import com.backbase.android.journey.dashboard.R
import io.github.kakaocup.kakao.common.views.KView
import io.github.kakaocup.kakao.recycler.KRecyclerItem
import io.github.kakaocup.kakao.recycler.KRecyclerView
import io.github.kakaocup.kakao.screen.Screen
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import junit.framework.AssertionFailedError
import org.hamcrest.Matcher

object DashboardPersonalisationScreen : Screen<DashboardPersonalisationScreen>() {

    private val customizeDashboardButton = KButton {
        withId(R.id.bb_dashboard_journey_intro_screen_PrimaryButton)
    }

    private val updateDashboardButton = KButton {
        withId(R.id.bb_dashboard_journey_reorder_tile_button)
    }

    private val updateQuickActionButton = KButton {
        withId(R.id.bb_dashboard_journey_quick_action_reorder_update_button)
    }

    val recyclerViewReorderList: KRecyclerView = KRecyclerView({
        withId(R.id.bb_dashboard_journey_reorder_tile_recyclerview)
    }, itemTypeBuilder = {
        itemType(::TileViewData)
    })

    val recyclerViewHideReorderList: KRecyclerView = KRecyclerView({
        withId(R.id.bb_dashboard_journey_hide_tile_recyclerview)
    }, itemTypeBuilder = {
        itemType(::TileViewData)
    })

    private class TileViewData(parent: Matcher<View>) : KRecyclerItem<TileViewData>(parent) {
        val tileName =
            KTextView(parent) { withId(R.id.bb_dashboard_journey_reorder_list_item_text_view) }
        val quickActionArrow =
            KView(parent) { withId(R.id.bb_dashboard_journey_reorder_list_item_detail_tile_icon) }
        val addIcon =
            KView(parent) { withId(R.id.bb_dashboard_journey_hide_tile_item_add_icon) }

    }

    private val introCloseIcon = KButton {
        withId(R.id.bb_dashboard_journey_intro_screen_closeIcon)
    }

    fun tapOnCustomizeDashboard() {
        customizeDashboardButton {
            isDisplayed()
            click()
        }
    }

    fun isTileNamePresent(recyclerView: KRecyclerView, checkForAddIcon: Boolean = false): Boolean {
        var isPresent = true
        return try {
            recyclerView {
                childWith<TileViewData> { withDescendant { withText("QuickActionTile") } } perform {
                    try {
                        if (checkForAddIcon) {
                            addIcon.isCompletelyDisplayed()
                        } else {
                            quickActionArrow.isDisplayed()
                        }
                    } catch (e: AssertionFailedError) {
                        // If quickActionArrow is GONE or INVISIBLE, return false
                        isPresent = false
                    }
                }
            }
            isPresent // If no exception is thrown, the tile exists
        } catch (e: NoMatchingViewException) {
            false // If an exception occurs, the tile does not exist
        }
    }


    fun checkQuickActionCustomizationAvailable(): Boolean {
        return isTileNamePresent(recyclerViewReorderList, false) || isTileNamePresent(
            recyclerViewHideReorderList, true
        )
    }

    fun clickOnQuickActionTileCustomization() {
        if (isTileNamePresent(recyclerViewReorderList)) {
            recyclerViewReorderList.scrollTo()
            recyclerViewReorderList {
                childWith<TileViewData> { withDescendant { withText("QuickActionTile") } } perform {
                    quickActionArrow.click()
                }
            }
        } else if (isTileNamePresent(recyclerViewHideReorderList, true)) {
            recyclerViewHideReorderList.scrollTo()
            recyclerViewHideReorderList {
                childWith<TileViewData> { withDescendant { withText("QuickActionTile") } } perform {
                    addIcon.click()
                }
            }
        }
    }

    fun checkUpdateQuickActionVisible(): Boolean {
        return try {
            updateQuickActionButton {
                isDisplayed()
            }
            true // If no exception is thrown, the tile exists
        } catch (e: NoMatchingViewException) {
            false // If an exception occurs, the tile does not exist
        } catch (e: AssertionFailedError) {
            false
        }

    }

    fun tapOnUpdateQuickActionUpdate() {
        updateQuickActionButton {
            isDisplayed()
            click()
        }
    }

    fun tapOnUpdateDashboard() {
        updateDashboardButton {
            isDisplayed()
            click()
        }
    }
}