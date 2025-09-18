package com.backbase.modelbank.retailbankingapp

import androidx.core.view.iterator
import com.backbase.android.app.AppBottomMenuNavSelection
import com.backbase.android.app.SelectBottomItem
import com.backbase.deferredresources.text.resolveToString
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * Is a Retail implementation of the [AppBottomMenuNavSelection] interface. allows user
 * to operate which tab should be selected programmatically form the code. For instance,
 * th use case, when we need to go to the investing bottom tab item, if the user clicks
 * on 'View all' on the Value Over Time Tile on the Dashboard screen.
 */
class RetailBottomMenuNavSelector: AppBottomMenuNavSelection {

    /**
     * Is an instance of the [BottomNavigationView]
     */
    private var bottomNavView: BottomNavigationView? = null

    /**
     * Binding the [BottomNavigationView] instance. Should be called in 'OnCreate', 'OnCreateView',
     * 'OnViewCreated'
     */
    override fun bind(bottomNavView: BottomNavigationView) {
        this.bottomNavView = bottomNavView
    }

    /**
     * Method, responsible for implementation if the click event processing. In this implementation,
     * we are selecting by setting [bottomNavView.selectedItemId] the first value, found among
     * [bottomNavView.menu] items. The selection processed by comparison titles of items and the selected one.
     */
    override fun select(item: SelectBottomItem) {
        bottomNavView
            ?.menu
            ?.iterator()
            ?.asSequence()
            ?.find { menuItem ->
                menuItem.title == item.title.resolveToString(bottomNavView!!.context)
            }
            ?.let { bottomNavView?.selectedItemId = it.itemId }
    }

    /**
    * Unbind the [BottomNavigationView] instance from the selector. Should be called in the corresponding method
     * of the Android Component Lifecycle. For example, if the [bind] method was called in 'OnCreate',
     * [unbind] should be called in 'OnDestroy'.
    */
    override fun unbind() {
        bottomNavView = null
    }
}