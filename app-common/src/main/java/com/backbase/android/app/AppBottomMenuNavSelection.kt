package com.backbase.android.app

import com.backbase.deferredresources.DeferredText
import com.google.android.material.bottomnavigation.BottomNavigationView
import dev.drewhamilton.poko.Poko

/**
 * This interface defines methods for accessing the root [BottomNavigationView] of the application,
 * including binding, unbinding, and selecting menu item of it
 */
interface AppBottomMenuNavSelection {

    /**
     * Binds the root [BottomNavigationView] of the app to the selector.
     *
     * @param bottomNavView the root [BottomNavigationView] that should be bond.
     */
    fun bind(bottomNavView: BottomNavigationView)

    /**
     * Used as a method to selected the menu item, presented by [BottomNavigationView]
     *
     * @param item is an abstraction of the item, that should be selected by invoking the [select]
     * function.
     */
    fun select(item: SelectBottomItem)

    /**
     * Unbinds the root [BottomNavigationView] of the app from the selector.
     */
    fun unbind()
}


/**
 * Is an abstraction for [AppBottomMenuNavSelection] interface. Used to define which item
 * should be selected by invoking [AppBottomMenuNavSelection.select] function
 *
 * @property title the tile of the menu item, that should be selected. In case of localization this
 * property is defined as [DeferredText]. Defaults to [DeferredText.Constant] with empty string.
 */
@Poko
class SelectBottomItem private constructor(val title: DeferredText) {

    /**
     * Builder class for creating [SelectBottomItem] object. Defined to be used as a DSL
     * parameter to make a DSL function.
     */
    class Builder {

        /**
         * Is a parameter to define  the title of the [SelectBottomItem] object.  Defaults to
         * [DeferredText.Constant] with empty string.
         */
        var title: DeferredText = DeferredText.Constant("")

        fun build(): SelectBottomItem {
            return SelectBottomItem(title)
        }
    }
}

@JvmSynthetic
fun SelectBottomItem(block: SelectBottomItem.Builder.() -> Unit): SelectBottomItem =
    SelectBottomItem.Builder().apply(block).build()