/*
 * Created by Backbase R&D B.V. on 02/07/2024.
 */
package com.backbase.modelbank.retailbankingapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.MotionEvent
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.layoutDirection
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.backbase.android.app.AppRouting
import com.backbase.android.app.apprating.AppRatingHandler
import com.backbase.android.app.apprating.promptInAppReview
import com.backbase.android.app.auth.session.SessionEndedRouter
import com.backbase.android.app.ext.setDynamicThemeIfApply
import com.backbase.android.app.inactivity.AppLifecycleObserver
import com.backbase.android.app.inactivity.InactivityObserver
import com.backbase.android.app.inactivity.InactivityState
import com.backbase.android.app.inactivity.UserInactivityObserver
import com.backbase.android.app.menu.bottom.repeatOnStarted
import com.backbase.android.app.menu.topbar.TopHeaderBarRouter
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.checkPendingNotification
import com.backbase.android.app.notifications.startOnMainThread
import com.backbase.android.app.workspaces.WorkspaceUpdater
import com.backbase.modelbank.retailbankingapp.journey.households.navigateToWorkSpaceSelector
import com.backbase.android.core.utils.BBLogger
import com.backbase.android.design.header.TabHeaderViewModel
import com.backbase.android.modules.SessionState
import com.backbase.android.retail.journey.SessionEmitter
import com.backbase.android.retail.journey.cardsmanagement.entrust_wallet_use_case.didEntrustWalletHandleActivityResult
import com.backbase.android.retail.journey.locale_selector.interceptAttachBaseContextWithSelectedLocale
import com.backbase.android.retail.journey.locale_selector.persistent.getPersistedLocaleSelection
import com.backbase.engagementchannels.banners.overlays.OverlaysManager
import com.backbase.mobilenotifications.core.NotificationsFramework
import com.backbase.modelbank.retailbankingapp.journey.flowselector.FlowSelectorDependenciesScope.Companion.FLOW_SELECTOR_REQUEST_CODE
import com.backbase.modelbank.retailbankingapp.journey.households.HouseholdsConstants.PARTICIPANT_LEGAL_ENTITY_QUALIFIER
import com.backbase.modelbank.retailbankingapp.journey.households.isAdultInHouseholdContext
import com.google.android.material.color.MaterialColors
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.koin.android.ext.android.get
import org.koin.android.ext.android.inject
import com.backbase.android.design.R as DesignSystemR

class RetailActivity : AppCompatActivity() {

    private val appRouting: AppRouting by inject()

    private val appRatingHandler: AppRatingHandler by inject()

    private val topHeaderBarRouter: TopHeaderBarRouter by inject()

    private val tabHeaderViewModel: TabHeaderViewModel by viewModels()

    private val notificationsFramework: NotificationsFramework by inject()

    private val notificationRouter: NotificationRouter by inject()

    private val inactivityObserver: InactivityObserver by lazy {
        UserInactivityObserver(lifecycleScope)
    }

    private val lifecycleObserver: AppLifecycleObserver by lazy {
        AppLifecycleObserver(
            inactivityObserver
        )
    }

    override fun attachBaseContext(newBase: Context) {
        val selectedLocale = newBase.getPersistedLocaleSelection()
        val localeBase = interceptAttachBaseContextWithSelectedLocale(newBase, selectedLocale)
        val config = localeBase.resources.configuration
        config.setLayoutDirection(selectedLocale)
        super.attachBaseContext(localeBase.createConfigurationContext(config))
    }

    private val onBackPressedListener = object : OnBackPressedCallback(true) {
        override fun handleOnBackPressed() {
            if (!hasChildFragmentInBackStack() && isAdultInHouseholdContext()) {
                navigateToWorkSpaceSelector(appRouting)
            } else {
                supportFragmentManager.popBackStack()
            }
        }
    }

    private fun hasChildFragmentInBackStack(): Boolean {
        return (supportFragmentManager.primaryNavigationFragment?.childFragmentManager?.backStackEntryCount
            ?: 0) > 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        setDynamicThemeIfApply()
        super.onCreate(savedInstanceState)
        onBackPressedDispatcher.addCallback(this, onBackPressedListener)
        setContentView(R.layout.activity_retail)

        setAppRouting()

        updateStatusBarColor(isInRootScreen = tabHeaderViewModel.uiState.map { it.isInRootScreen })

        getPersistedLocaleSelection()?.layoutDirection?.let {
            window.decorView.layoutDirection = it
        }

        notificationsFramework.apply {
            startOnMainThread(this@RetailActivity)

            checkPendingNotification(
                intent = intent,
                overlaysManager = get<OverlaysManager>()
            )?.let {
                notificationRouter.routeNotification(it)
            }
        }

        setInactivityTimer()

        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                WorkspaceUpdater.selectedWorkspace.collectLatest {
                    onBackPressedListener.isEnabled =
                        it.workspace.additions?.get(PARTICIPANT_LEGAL_ENTITY_QUALIFIER) != null
                }
            }
        }

        lifecycleScope.launch {
            appRatingHandler.observerRatingEvent().collect { showRating ->
                if (showRating) {
                    this@RetailActivity.promptInAppReview(appRatingHandler)
                }
            }
        }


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

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return topHeaderBarRouter.onMenuItemClick(item)
    }

    override fun dispatchTouchEvent(ev: MotionEvent?): Boolean {
        inactivityObserver.onEvent()
        return super.dispatchTouchEvent(ev)
    }

    private fun setAppRouting() {
        val flowSelectorActivityLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == RESULT_OK) {
                findNavController().popBackStack()
                findNavController().navigate(R.id.authenticationJourney)
            }
        }

        // Pass the launcher to AppRouting so it can be triggered from anywhere
        appRouting.registerActivityResultLauncher(
            FLOW_SELECTOR_REQUEST_CODE,
            flowSelectorActivityLauncher
        )

        appRouting.bind(findNavController())
    }

    private fun findNavController(): NavController {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_container) as NavHostFragment
        return navHostFragment.navController
    }

    private fun setInactivityTimer() {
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

    private fun updateStatusBarColor(isInRootScreen: Flow<Boolean>) = repeatOnStarted {
        isInRootScreen.collect { isInRootScreen ->
            window.statusBarColor = MaterialColors
                .getColorOrNull(
                    this@RetailActivity,
                    if (isInRootScreen) {
                        DesignSystemR.attr.colorBackgroundBrand
                    } else {
                        DesignSystemR.attr.colorBackgroundSurface2
                    }
                ) ?: run {
                BBLogger.warning(
                    "",
                    "Cannot update status bar color, please check that your theme is extending from Theme.Backbase."
                )
                return@collect
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (BuildConfig.FLAVOR == "1rtStg" || BuildConfig.FLAVOR == "1rtProd" || BuildConfig.FLAVOR == "1rtDev") {
            didEntrustWalletHandleActivityResult(requestCode, resultCode, data)
        }
    }
}
