/*
* Created by Backbase R&D B.V. on 31/07/2024.
*/
package com.backbase.android.app.menu

import com.backbase.android.app.menu.TabHeaderMenuProviderImpl.Companion.DEFAULT_TAB_HEADER_MENU_QUALIFIER
import org.koin.core.definition.Definition
import org.koin.core.module.Module

fun Module.menuModule(block: MenuDependenciesScope.() -> Unit) {
    val dependencies = MenuDependenciesScope().apply(block)

    factory(definition = dependencies.menuConfiguration)
    single(
        qualifier = DEFAULT_TAB_HEADER_MENU_QUALIFIER,
        definition = dependencies.menuItemTransformers
    )
}

class MenuDependenciesScope {
    lateinit var menuConfiguration: Definition<MenuConfiguration>

    var menuItemTransformers: Definition<List<MenuItemTransformer>> = { emptyList() }
}
