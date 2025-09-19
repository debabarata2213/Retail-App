/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.android.app.menu.topbar

/**
 * The router of the toolbar on the top bar that gets triggered when any item is clicked.
 */
interface TopHeaderBarRouter {

    /**
     * Gets called when the menu items on top bar is clicked.
     * Do your actions/navigation by implementing this.
     *
     * @param menuItem Clicked item
     * @return return true if it is handled; otherwise false.
     */
    fun onMenuItemClick(menuItem: android.view.MenuItem): Boolean
}