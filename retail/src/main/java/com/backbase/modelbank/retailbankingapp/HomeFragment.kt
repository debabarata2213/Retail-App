package com.backbase.modelbank.retailbankingapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle.State
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.NavHostFragment
import com.backbase.android.app.AppBottomMenuNavSelection
import com.backbase.android.app.menu.MenuConfiguration
import com.backbase.android.app.menu.bottom.configuration.BottomMenuConfiguration
import com.backbase.android.app.menu.topbar.TopHeaderViewModel
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationStore
import com.backbase.android.design.header.AvatarConfiguration
import com.backbase.android.design.header.TabHeaderViewModel
import com.backbase.android.design.header.TopBarConfiguration
import com.backbase.engagementchannels.core.util.hide
import com.backbase.mobilenotifications.core.NotificationsFramework
import com.backbase.mobilenotifications.core.metricusecase.PushCampaignMetricCapture
import com.backbase.modelbank.retailbankingapp.databinding.FragmentHomeBinding
import com.backbase.modelbank.retailbankingapp.journey.households.saveShouldRouteToFamilyTab
import com.backbase.modelbank.retailbankingapp.journey.households.shouldRouteToFamilyTab
import com.backbase.modelbank.retailbankingapp.utils.setupBottomNavigation
import kotlinx.coroutines.launch
import org.koin.android.ext.android.get
import org.koin.android.ext.android.inject

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null

    // This property is only valid between onCreateView and onDestroyView.
    private val binding get() = _binding!!

    private val menuConfiguration: MenuConfiguration by inject()

    private val topHeaderViewModel: TopHeaderViewModel by inject()

    private val tabHeaderViewModel: TabHeaderViewModel by activityViewModels()

    private val notificationRouter: NotificationRouter by inject()

    private val notificationStore: NotificationStore by inject()

    private val menuNavSelector: AppBottomMenuNavSelection by inject()

    private val notificationsFramework: NotificationsFramework by inject()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val view = binding.root
        menuNavSelector.bind(binding.bottomNavigationView)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setUpNavigationGraph()

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(State.STARTED) {
                topHeaderViewModel.headerUiState.collect(
                    ::updateTopHeader
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()

        val pendingNotification = notificationStore.getPendingNotification()
        if (pendingNotification != null) {
            notificationRouter.routeNotification(pendingNotification)
            notificationStore.clearNotification()

            if (pendingNotification.campaign != null) {
                val campaign = pendingNotification.campaign
                get<PushCampaignMetricCapture>().invoke(campaign)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        menuNavSelector.unbind()
        _binding = null
    }

    private fun setUpNavigationGraph() {
        val navHostFragment = childFragmentManager
            .findFragmentById(R.id.containerFragmentView) as NavHostFragment
       val navController = navHostFragment.navController

        binding.bottomNavigationView.setupBottomNavigation(
            navController,
            menuConfiguration.bottomMenuConfiguration
        )
        if (menuConfiguration.bottomMenuConfiguration.items.size == 1) {
            binding.bottomNavigationView.hide()
        }

        if (shouldRouteToFamilyTab() == true) {
            val familyTabPosition = getTabPosition(
                getString(R.string.usApp_accounts_tabMenu_family),
                bottomMenuConfiguration = menuConfiguration.bottomMenuConfiguration
            )
            familyTabPosition?.let {
                navigateToTab(familyTabPosition.first)
                tabHeaderViewModel.selectTab(familyTabPosition.second)
            }
            saveShouldRouteToFamilyTab(false)
        }
    }

    /**
     * This method takes tab name and bottomMenuConfiguration as params.
     * @return Pair<Int, Int>,
     * pair.first indicates bottom menu index of that tab
     * pair.second indicates tabHeader index of that tab.
     * returns null if that tab is not found.
     **/
    private fun getTabPosition(tabName: String, bottomMenuConfiguration: BottomMenuConfiguration,): Pair<Int,Int>? {
        bottomMenuConfiguration.items.forEachIndexed { bottomMenuIndex, bottomMenuItem ->
            bottomMenuItem.tabListConfiguration?.tabList?.forEachIndexed { tabIndex, tabConfiguration ->
                if(tabConfiguration.name == tabName){
                    return Pair(bottomMenuIndex,tabIndex)
                }
            }
        }
        return null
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

    private fun navigateToTab(tabIndex: Int) {
        binding.bottomNavigationView.selectedItemId =
            menuConfiguration.bottomMenuConfiguration.items[tabIndex].navGraphResId
    }
}