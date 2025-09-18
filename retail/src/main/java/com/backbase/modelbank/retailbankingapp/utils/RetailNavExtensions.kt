/*
* Created by Backbase R&D B.V. on 18/11/2024.
*/
package com.backbase.modelbank.retailbankingapp.utils

import android.view.Menu
import androidx.navigation.NavArgument
import androidx.navigation.NavController
import androidx.navigation.ui.setupWithNavController
import com.backbase.android.app.menu.bottom.configuration.BottomMenuConfiguration
import com.backbase.android.app.menu.bottom.configuration.toBundle
import com.backbase.android.design.header.TabHeaderFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

fun BottomNavigationView.setupBottomNavigation(
    navController: NavController,
    configuration: BottomMenuConfiguration,
) {
    if (navController.currentDestination == null) {
        val selectedItemConfig = configuration.items.firstOrNull()
        val navGraph = navController.navInflater.inflate(configuration.rootNavigationRes)
        selectedItemConfig?.navGraphResId?.let {
            navGraph.setStartDestination(it)
        }
        navController.setGraph(
            graph = navGraph,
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
            menu.add(
                Menu.NONE,
                bottomMenuItem.navGraphResId,
                Menu.NONE,
                bottomMenuItem.title.resolve(context)
            )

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