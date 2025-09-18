/*
 * Created by Backbase R&D B.V. on 29/07/2024
 */
package com.backbase.android.app.menu

import android.os.Parcel
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import androidx.annotation.MenuRes
import androidx.core.view.forEach
import com.backbase.android.app.menu.topbar.TopHeaderBarRouter
import com.backbase.android.design.header.TabHeaderMenuProvider
import kotlinx.parcelize.Parcelize
import org.koin.core.qualifier.Qualifier
import org.koin.core.qualifier.StringQualifier
import org.koin.java.KoinJavaComponent.getKoin

/**
 * Implementation of [TabHeaderMenuProvider] in the app-side.
 *
 * @property menuId Id of the [Menu] to be inflated.
 */
@Parcelize
class TabHeaderMenuProviderImpl(
    @MenuRes private val menuId: Int,
    private val qualifier: Qualifier = DEFAULT_TAB_HEADER_MENU_QUALIFIER,
) : TabHeaderMenuProvider {

    override fun describeContents(): Int {
        return 0
    }

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menuInflater.inflate(menuId, menu)

        val itemTransformers: List<MenuItemTransformer>? = getKoin().getOrNull(qualifier)

        menu.forEach { menuItem ->
            menuItem.actionView?.setOnClickListener { _ ->
                menu.performIdentifierAction(menuItem.itemId, 0)
            }

            itemTransformers?.let {
                for (index in it.indices) {
                    if (it[index].transform(menuItem)) break
                }
            }
        }
    }

    override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
        return getKoin().getOrNull<TopHeaderBarRouter>()?.onMenuItemClick(menuItem) ?: false
    }

    override fun writeToParcel(p0: Parcel, p1: Int) {}

    companion object {
        private const val DEFAULT_TAB_HEADER_MENU_PROVIDER = "DEFAULT_TAB_HEADER_MENU_PROVIDER"
        val DEFAULT_TAB_HEADER_MENU_QUALIFIER = StringQualifier(DEFAULT_TAB_HEADER_MENU_PROVIDER)
    }
}

/**
 * Transforms a [MenuItem].
 * It is useful when you want to update [MenuItem] after it is already inflated.
 */
fun interface MenuItemTransformer {

    /**
     * It will be called during that [MenuItem] is being added to the [Menu]
     * to allow implementers to make transformations on it.
     *
     * @param menuItem Item to be transformed.
     * @return True if it is handled.
     */
    fun transform(menuItem: MenuItem): Boolean
}