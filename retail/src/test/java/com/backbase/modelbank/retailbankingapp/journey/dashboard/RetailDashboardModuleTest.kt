package com.backbase.modelbank.retailbankingapp.journey.dashboard

import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.app.notifications.NotificationRouter
import com.backbase.android.app.notifications.NotificationStore
import com.backbase.android.business.journey.common.user.User
import com.backbase.android.business.journey.common.user.UserRepository
import com.backbase.android.journey.dashboard.config.DashboardJourneyConfiguration
import com.backbase.android.journey.dashboard.koin.DashboardJourneyScope
import com.backbase.android.journey.dashboard.koin.dashboardModule
import com.backbase.android.journey.dashboard.quickactions.config.QuickActionTileConfiguration
import com.backbase.android.journey.dashboard.quickactions.router.DashboardRouting
import com.backbase.android.journey.dashboard.quickactions.view.QuickActionTile
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.tile.AccountsTile
import com.backbase.android.retail.journey.accounts_and_transactions.accounts.total_balance.tile.TotalBalanceTile
import com.backbase.android.retail.journey.accounts_and_transactions.transactions.tile.TransactionTile
import com.backbase.android.retail.journey.cardsmanagement.tile.CardsTile
import com.backbase.android.retail.journey.pockets.tile.overview.PocketsOverviewTile
import com.backbase.deferredresources.DeferredText
import com.backbase.engagementchannels.banners.tile.view.BannersCarouselTile
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.engagement.engagementModule
import com.backbase.modelbank.retailbankingapp.journey.accounts_transactions.accountsAndTransactionsModule
import com.backbase.modelbank.retailbankingapp.journey.banner.carouselBannerModule
import com.backbase.modelbank.retailbankingapp.journey.households.HouseholdsContext
import com.backbase.modelbank.retailbankingapp.journey.households.USER_PLAN_ID_FAMILY_ADULT
import com.backbase.modelbank.retailbankingapp.journey.households.USER_PLAN_ID_FAMILY_JUNIOR
import com.backbase.modelbank.retailbankingapp.journey.pockets.pocketsModule
import com.backbase.modelbank.retailbankingapp.pushnotifications.routing.RetailPushNotificationRouter
import com.google.common.truth.Truth.assertThat
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.core.scope.Scope
import org.koin.dsl.module
import org.koin.test.check.checkModules
import org.koin.test.get
import kotlin.test.assertTrue

class RetailDashboardModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(
            module {
                single<NotificationRouter> {
                    RetailPushNotificationRouter(
                        mockk(),
                        mockk(),
                        NotificationStore(),
                        mockk()
                    )
                }
            },
            pocketsModule(),
            engagementModule(),
            carouselBannerModule(),
            accountsAndTransactionsModule(emptySet()),
            dashboardModule,
            retailDashboardModule(
                setOf(
                    DefaultsUserEntitlementFeature.MAKE_TRANSFER,
                    DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
                    DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS,
                    DefaultsUserEntitlementFeature.POCKETS,
                    DefaultsUserEntitlementFeature.CARDS
                ),
                null
            )
        )
    }

    private lateinit var scope: Scope

    @Before
    fun setUp() {
        scope = koinTestRule.koin.createScope("testScopeId", named<DashboardJourneyScope>())
    }

    @Test
    fun `check dependencies are available`() = runTest {
        scope.get<DashboardRouting>().bind(mockNavController)

        koinTestRule.koin.checkModules()
    }

    @Test
    fun `check journeyConfiguration contains all tiles when all is allowed`() {
        val journeyConfiguration = scope.get<DashboardJourneyConfiguration>()

        assertThat(journeyConfiguration.tileDefinitions.size).isEqualTo(7)
        assertThat(journeyConfiguration.tileDefinitions[0].tileClass).isEqualTo(TotalBalanceTile::class)
        assertThat(journeyConfiguration.tileDefinitions[1].tileClass).isEqualTo(AccountsTile::class)
        assertThat(journeyConfiguration.tileDefinitions[2].tileClass).isEqualTo(QuickActionTile::class)
        assertThat(journeyConfiguration.tileDefinitions[3].tileClass).isEqualTo(TransactionTile::class)
        assertThat(journeyConfiguration.tileDefinitions[4].tileClass).isEqualTo(PocketsOverviewTile::class)
        assertThat(journeyConfiguration.tileDefinitions[5].tileClass).isEqualTo(BannersCarouselTile::class)
        assertThat(journeyConfiguration.tileDefinitions[6].tileClass).isEqualTo(CardsTile::class)
    }

    @Test
    fun `check journeyConfiguration does not contain transfer quick action when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                retailDashboardModule(
                    setOf(
                        DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
                        DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS,
                        DefaultsUserEntitlementFeature.POCKETS,
                        DefaultsUserEntitlementFeature.CARDS
                    ),
                    null
                )
            )
        )

        val journeyConfiguration = scope.get<DashboardJourneyConfiguration>()

        assertThat(journeyConfiguration.tileDefinitions.size).isEqualTo(7)

        val quickActionConfig =
            journeyConfiguration.tileDefinitions.find { it.tileClass == QuickActionTile::class }?.tileConfiguration as QuickActionTileConfiguration
        assertThat(quickActionConfig.items.size).isEqualTo(1)
        assertThat(quickActionConfig.items.find { it.title == DeferredText.Resource(R.string.usApp_mainMenu_dashboard_quickAction_payment) }).isNull()
        assertThat(quickActionConfig.items.find { it.title == DeferredText.Resource(R.string.usApp_mainMenu_dashboard_quickAction_depositCheck) }).isNotNull()
    }

    @Test
    fun `check journeyConfiguration contains transfer quick action when it is allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                retailDashboardModule(
                    setOf(
                        DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
                        DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS,
                        DefaultsUserEntitlementFeature.POCKETS,
                        DefaultsUserEntitlementFeature.CARDS,
                        DefaultsUserEntitlementFeature.MAKE_TRANSFER,
                    ),
                    null
                )
            )
        )

        val journeyConfiguration = scope.get<DashboardJourneyConfiguration>()

        assertThat(journeyConfiguration.tileDefinitions.size).isEqualTo(7)

        val quickActionConfig =
            journeyConfiguration.tileDefinitions.find { it.tileClass == QuickActionTile::class }?.tileConfiguration as QuickActionTileConfiguration
        assertThat(quickActionConfig.items.size).isEqualTo(2)
        assertThat(quickActionConfig.items.find { it.title == DeferredText.Resource(R.string.usApp_mainMenu_dashboard_quickAction_payment) }).isNotNull()
        assertThat(quickActionConfig.items.find { it.title == DeferredText.Resource(R.string.usApp_mainMenu_dashboard_quickAction_depositCheck) }).isNotNull()
    }

    @Test
    fun `check parentChildDashboardConfig contains only mandatory tiles when entitlements are empty`() {
        koinTestRule.koin.loadModules(
            listOf(
                module {
                    single {
                        HouseholdsContext("61", USER_PLAN_ID_FAMILY_ADULT)
                    }
                    single<UserRepository> {
                        mockk<UserRepository>().apply {
                            every { getUserInfo() } returns User {
                                serviceAgreementName = "Trabzon"
                            }
                        }
                    }
                },
                retailDashboardModule(
                    emptySet(),
                    null
                )
            )
        )

        val journeyConfiguration = scope.get<DashboardJourneyConfiguration>()

        assertThat(journeyConfiguration.tileDefinitions.size).isEqualTo(4)

        assertTrue(journeyConfiguration.tileDefinitions.any { it.tileClass == TotalBalanceTile::class })
        assertTrue(journeyConfiguration.tileDefinitions.any { it.tileClass == AccountsTile::class })
        assertTrue(journeyConfiguration.tileDefinitions.any { it.tileClass == QuickActionTile::class })
        assertTrue(journeyConfiguration.tileDefinitions.any { it.tileClass == BannersCarouselTile::class })
    }

    @Test
    fun `check mainDashboardConfig contains only mandatory tiles when entitlements are empty`() {
        koinTestRule.koin.loadModules(
            listOf(
                module {
                    single {
                        HouseholdsContext("61", USER_PLAN_ID_FAMILY_JUNIOR)
                    }
                },
                retailDashboardModule(
                    emptySet(),
                    null
                )
            )
        )

        val journeyConfiguration = scope.get<DashboardJourneyConfiguration>()

        assertThat(journeyConfiguration.tileDefinitions.size).isEqualTo(4)

        assertTrue(journeyConfiguration.tileDefinitions.any { it.tileClass == TotalBalanceTile::class })
        assertTrue(journeyConfiguration.tileDefinitions.any { it.tileClass == AccountsTile::class })
        assertTrue(journeyConfiguration.tileDefinitions.any { it.tileClass == QuickActionTile::class })
        assertTrue(journeyConfiguration.tileDefinitions.any { it.tileClass == BannersCarouselTile::class })
    }

    @Test
    fun `check journeyConfiguration does not contain remote deposit quick action when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                retailDashboardModule(
                    setOf(
                        DefaultsUserEntitlementFeature.MAKE_TRANSFER,
                        DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS,
                        DefaultsUserEntitlementFeature.POCKETS,
                        DefaultsUserEntitlementFeature.CARDS
                    ),
                    null
                )
            )
        )

        val journeyConfiguration = scope.get<DashboardJourneyConfiguration>()

        assertThat(journeyConfiguration.tileDefinitions.size).isEqualTo(7)

        val quickActionConfig =
            journeyConfiguration.tileDefinitions.find { it.tileClass == QuickActionTile::class }?.tileConfiguration as QuickActionTileConfiguration
        assertThat(quickActionConfig.items.size).isEqualTo(1)
        assertThat(quickActionConfig.items.find { it.title == DeferredText.Resource(R.string.usApp_mainMenu_dashboard_quickAction_payment) }).isNotNull()
        assertThat(quickActionConfig.items.find { it.title == DeferredText.Resource(R.string.usApp_mainMenu_dashboard_quickAction_depositCheck) }).isNull()
    }

    @Test
    fun `check journeyConfiguration does not contain transactions tile when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                retailDashboardModule(
                    setOf(
                        DefaultsUserEntitlementFeature.MAKE_TRANSFER,
                        DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
                        DefaultsUserEntitlementFeature.POCKETS,
                        DefaultsUserEntitlementFeature.CARDS
                    ),
                    null
                )
            )
        )

        val journeyConfiguration = scope.get<DashboardJourneyConfiguration>()

        assertThat(journeyConfiguration.tileDefinitions.size).isEqualTo(6)
        assertThat(journeyConfiguration.tileDefinitions.find { it.tileClass == TransactionTile::class }).isNull()
    }

    @Test
    fun `check journeyConfiguration does not contain pockets tile when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                retailDashboardModule(
                    setOf(
                        DefaultsUserEntitlementFeature.ACCOUNTS_TRANSACTIONS,
                        DefaultsUserEntitlementFeature.MAKE_TRANSFER,
                        DefaultsUserEntitlementFeature.REMOTE_DEPOSIT_CAPTURE,
                        DefaultsUserEntitlementFeature.CARDS
                    ),
                    null
                )
            )
        )

        val journeyConfiguration = scope.get<DashboardJourneyConfiguration>()

        assertThat(journeyConfiguration.tileDefinitions.size).isEqualTo(6)
        assertThat(journeyConfiguration.tileDefinitions.find { it.tileClass == PocketsOverviewTile::class }).isNull()
    }
}
