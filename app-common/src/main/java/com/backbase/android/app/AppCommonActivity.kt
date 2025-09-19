/*
* Created by Backbase R&D B.V. on 29/07/2024.
*/
package com.backbase.android.app

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle.State.STARTED
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.findNavController
import com.backbase.android.app.databinding.ActivityMainBinding
import com.backbase.android.app.menu.MenuConfiguration
import com.backbase.android.app.menu.bottom.repeatOnStarted
import com.backbase.android.app.menu.topbar.TopHeaderBarRouter
import com.backbase.android.app.menu.topbar.TopHeaderViewModel
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.design.header.AvatarConfiguration
import com.backbase.android.design.header.TabHeaderFragment
import com.backbase.android.design.header.TabHeaderViewModel
import com.backbase.android.design.header.TopBarConfiguration
import com.google.android.material.color.MaterialColors
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.core.context.loadKoinModules
import org.koin.dsl.module
import com.backbase.android.design.R as DesignSystemR

/**
 * Base Activity for other value stream specific activity.
 * Sets the root view, Applies top header configuration by combining lifecycle state.
 */
abstract class AppCommonActivity : AppCompatActivity() {

    private val navigator: AppRouting by inject()
    private val tabHeaderViewModel: TabHeaderViewModel by viewModels()
    lateinit var binding: ActivityMainBinding
    private val menuConfiguration: MenuConfiguration by inject()
    private val topHeaderViewModel: TopHeaderViewModel by inject()
    private val topHeaderBarRouter: TopHeaderBarRouter by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        navigator.bind(findNavController())
        loadKoinModules(
            module {
                factory<NavController?> { params ->
                    val tabId = params.component1<Int>()
                    findTopBarNavController(tabId)
                }
            }
        )

        lifecycleScope.launch {
            repeatOnLifecycle(STARTED) {
                topHeaderViewModel.headerUiState.collect(::updateTopHeader)
            }
        }

    }

    internal fun findNavController(): NavController {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.containerFragmentView) as NavHostFragment
        return navHostFragment.navController
    }

    private fun findTopBarNavController(tabIndex: Int): NavController {
        var fm: FragmentManager? = supportFragmentManager
        var fragment: Fragment? = fm?.findFragmentByTag("f$tabIndex")

        while (fragment == null && fm != null) {
            fm = if (fm.fragments.size == 1) {
                fm.fragments.first().childFragmentManager
            } else {
                fm.fragments.lastOrNull { it is TabHeaderFragment }?.childFragmentManager
            }
            fragment = fm?.findFragmentByTag("f$tabIndex")
        }

        if (fragment != null) {
            // this is the fragment that hosts our fragment in tab on the top bar.
            return if (fragment is NavHostFragment) {
                fragment.findNavController()
            } else
                fragment.childFragmentManager
                    .fragments
                    .first { it is NavHostFragment }
                    .findNavController()
        }

        throw IllegalStateException(
            "Please, be sure that the fragment in which NavController that is asked is attached!"
        )
    }

    /**
     * Updates the [MenuConfiguration.topBarConfiguration] in all the TabHeaderFragment. This will update
     * the toolbar content with the information passed in the configuration.
     */
    private fun updateTopHeader(uiState: TopHeaderViewModel.TopHeaderUiState) =
        tabHeaderViewModel update TopBarConfiguration {
            title = uiState.fullName
            subtitle = uiState.serviceAgreementName
            avatar = AvatarConfiguration { initials = uiState.userInitials }
            menu = menuConfiguration.topBarConfiguration?.menu
            contentDescription = menuConfiguration.topBarConfiguration?.contentDescription
        }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return topHeaderBarRouter.onMenuItemClick(item)
    }
}
