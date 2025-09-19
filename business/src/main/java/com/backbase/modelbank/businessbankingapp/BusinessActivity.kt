/*
 * Created by Backbase R&D B.V. on 02/07/2024.
 */
package com.backbase.modelbank.businessbankingapp

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.view.WindowManager
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.view.children
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.Lifecycle.State.STARTED
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.fragment.FragmentNavigator
import com.backbase.android.app.AppCommonActivity
import com.backbase.android.app.AppRouting
import com.backbase.android.app.auth.session.SessionEndedRouter
import com.backbase.android.app.ext.isInLightMode
import com.backbase.android.app.ext.setNavigationBarTheme
import com.backbase.android.app.ext.setStatusBarTheme
import com.backbase.android.app.inactivity.AppLifecycleObserver
import com.backbase.android.app.inactivity.InactivityObserver
import com.backbase.android.app.inactivity.InactivityState
import com.backbase.android.app.inactivity.UserInactivityObserver
import com.backbase.android.app.menu.MenuConfiguration
import com.backbase.android.app.menu.bottom.repeatOnStarted
import com.backbase.android.app.menu.bottom.setupBottomNav
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.checkPendingNotification
import com.backbase.android.app.notifications.startOnMainThread
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.design.header.TabHeaderViewModel
import com.backbase.android.modules.SessionState
import com.backbase.android.retail.journey.SessionEmitter
import com.backbase.engagementchannels.banners.overlays.OverlaysManager
import com.backbase.mobilenotifications.core.NotificationsFramework
import com.backbase.modelbank.businessbankingapp.feature_filter.BottomMenuViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationBarView
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.koin.android.ext.android.get
import org.koin.android.ext.android.inject
import org.koin.java.KoinJavaComponent
import java.time.Duration
import com.backbase.modelbank.businessbankingapp.R as businessAppR

class BusinessActivity : AppCommonActivity() {

    private val notificationsFramework: NotificationsFramework by lazy {
        get()
    }

    private val notificationRouter: NotificationRouter by lazy {
        get()
    }
    private val bottomMenuViewModel: BottomMenuViewModel by inject()

    private val tabHeaderViewModel: TabHeaderViewModel by viewModels()

    private val navigator: AppRouting by inject()

    private val inactivityObserver: InactivityObserver by lazy {
        UserInactivityObserver(lifecycleScope)
    }

    private val lifecycleObserver: AppLifecycleObserver by lazy {
        AppLifecycleObserver(
            inactivityObserver
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        applySecureFlags()
        notificationsFramework.apply {
            startOnMainThread(this@BusinessActivity)
            consumeIntent(intent)
        }
        bottomMenuViewModel.updateAllowedFeatures(isAllowedFeaturesUpdated = true)
        lifecycleScope.launch {
            repeatOnLifecycle(STARTED) {
                bottomMenuViewModel.allowedFeatures.collect {
                    if (it) {
                        setUpBottomNav(KoinJavaComponent.getKoin().get<MenuConfiguration>())
                        bottomMenuViewModel.updateAllowedFeatures(false)
                    }
                }

            }
        }

        setInactivityTimer()
    }

    private fun setUpBottomNav(menuConfiguration: MenuConfiguration) {
        binding.bottomNavigationView.menu.clear()
        binding.bottomNavigationView.labelVisibilityMode =
            NavigationBarView.LABEL_VISIBILITY_LABELED
        binding.bottomNavigationView.setupBottomNav(
            navController = navigator.getNavController(),
            menuConfiguration.bottomMenuConfiguration
        )

        val showBottomBar = tabHeaderViewModel.uiState.map { it.isInRootScreen }.combine(
            flow = destinationChangedListenerFlow(
                navigator.getNavController(),
                binding.bottomNavigationView
            ),
            transform = { inRootScreen, hasDestinationBottomBar ->
                inRootScreen && hasDestinationBottomBar
            }
        )

        repeatOnStarted {
            showBottomBar.collect { showBottomBar ->
                binding.bottomNavigationView.isVisible = showBottomBar
            }
        }
    }

    private fun destinationChangedListenerFlow(
        navController: NavController,
        bottomNavigationView: BottomNavigationView,
    ) = callbackFlow {
        val destinationsWithBottomBar = bottomNavigationView.menu.children.map { it.itemId }
        val listener = NavController.OnDestinationChangedListener { _, destination, _ ->
            setStatusAndNavigationBar(destination)
            trySend(element = destination.id in destinationsWithBottomBar)
        }

        navController.addOnDestinationChangedListener(listener)
        awaitClose { navController.removeOnDestinationChangedListener(listener) }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        this.intent = intent
        notificationsFramework.checkPendingNotification(
            intent = intent,
            overlaysManager = get<OverlaysManager>()
        )?.let {
            notificationRouter.routeNotification(it)
        }
    }

    private fun applySecureFlags() {
        if (BuildConfig.BUILD_TYPE == "release" && BuildConfig.FLAVOR in listOf("stg", "prod")) {
            window?.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
        }
    }

    override fun dispatchTouchEvent(ev: MotionEvent?): Boolean {
        inactivityObserver.onEvent()
        return super.dispatchTouchEvent(ev)
    }

    private fun setInactivityTimer() {
        inactivityObserver.updateTimeout(Duration.ofMinutes(5))

        get<SessionEmitter>().registerSessionListener { sessionState, _ ->
            if (sessionState == SessionState.VALID) {
                lifecycle.addObserver(lifecycleObserver)
                inactivityObserver.start()
            } else {
                lifecycle.removeObserver(lifecycleObserver)
                inactivityObserver.stop(false)
            }
        }

        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                inactivityObserver.inactivityStateFlow.collectLatest {
                    if (it == InactivityState.INACTIVE) {
                        BBLogger.debug(
                            "UserInactivityObserver",
                            "session ended. navigating to login..."
                        )
                        get<SessionEndedRouter>().onSessionEnded()
                    }
                }
            }
        }
    }

    private fun setStatusBarColorForTabFragments(isInRootScreen: Flow<Boolean>) =
        repeatOnStarted {
            isInRootScreen
                .collect { isInRootScreen ->
                    delay(100)
                    setStatusAndNavigationBarTheme(isInRootScreen)
                }
        }

    private fun setStatusAndNavigationBar(destination: NavDestination) {
        if (destination is FragmentNavigator.Destination) {
            when (destination.id) {
                //Setting the status bar color based on splash screen for below screens
                in listOf(
                    businessAppR.id.splashScreen,
                    businessAppR.id.authenticationJourney,
                    businessAppR.id.appUpdaterJourney,
                    businessAppR.id.workspaces_selector
                ) -> setStatusAndNavigationBarTheme(true)
                //Setting the status bar color based on isInRootScreen flag
                in listOf(
                    businessAppR.id.homeTabBusiness,
                    businessAppR.id.moveMoneyTabBusiness,
                    businessAppR.id.accountsTabBusiness
                ) -> setStatusBarColorForTabFragments(
                    tabHeaderViewModel.uiState.map { it.isInRootScreen }
                )
            }
        }
    }

    private fun setStatusAndNavigationBarTheme(isInRootScreen: Boolean) {
        setStatusBarTheme(window, !isInLightMode() || isInRootScreen)
        setNavigationBarTheme(window, !isInLightMode())
    }
}