/*
* Created by Backbase R&D B.V. on 31/07/2024.
*/
package com.backbase.android.app.menu.bottom

import android.view.Menu
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavArgument
import androidx.navigation.NavController
import androidx.navigation.ui.setupWithNavController
import com.backbase.android.app.menu.bottom.configuration.BottomMenuConfiguration
import com.backbase.android.app.menu.bottom.configuration.toBundle
import com.backbase.android.design.header.TabHeaderFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.launch

fun BottomNavigationView.setupBottomNav(
    navController: NavController,
    configuration: BottomMenuConfiguration
) {
    if (navController.currentDestination == null) {
        val selectedItemConfig = configuration.items.firstOrNull()
        navController.setGraph(
            graphResId = configuration.rootNavigationRes,
            startDestinationArgs =
            if (selectedItemConfig?.tabListConfiguration != null) {
                selectedItemConfig.toBundle()
            } else {
                null
            }
        )
    }

    val navGraph = navController.graph

    configuration.items.forEach { bottomMenuItem ->
        val addedMenuItem =
            menu.add(Menu.NONE, bottomMenuItem.navGraphResId, Menu.NONE, bottomMenuItem.title.resolve(context))

        addedMenuItem.icon = bottomMenuItem.icon.resolve(context)
        bottomMenuItem.contentDescription?.let {
            addedMenuItem.contentDescription = it.resolve(context)
        }

        navGraph.findNode(bottomMenuItem.navGraphResId)?.apply {
            addArgument(
                TabHeaderFragment.TabListConfigurationKey,
                NavArgument.Builder()
                    .setIsNullable(true)
                    .setDefaultValue(
                        bottomMenuItem.tabListConfiguration
                    )
                    .build()
            )
            bottomMenuItem.startDestinationArgs?.keySet()?.forEach { key ->
                addArgument(
                    key,
                    NavArgument.Builder()
                        .setIsNullable(true)
                        .setDefaultValue(bottomMenuItem.startDestinationArgs)
                        .build()
                )
            }
        }
    }

    setupWithNavController(navController)
}

fun LifecycleOwner.repeatOnStarted(block: suspend () -> Unit) = lifecycleScope
    .launch { repeatOnLifecycle(Lifecycle.State.STARTED) { block() } }