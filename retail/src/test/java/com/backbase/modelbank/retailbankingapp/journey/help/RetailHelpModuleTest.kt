package com.backbase.modelbank.retailbankingapp.journey.help

import com.backbase.android.app.feature_filter.DefaultsUserEntitlementFeature
import com.backbase.android.identity.journey.authentication.fake.FakeAuthenticationUseCase
import com.backbase.android.identity.journey.authentication.use_case.api.AuthenticationUseCase
import com.backbase.android.retail.journey.more.MoreConfiguration
import com.backbase.android.retail.journey.more.MoreJourneyScope
import com.backbase.deferredresources.DeferredText
import com.backbase.modelbank.retailbankingapp.JourneyModuleDefinitionTest
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.localeselector.localeSelectorModule
import com.google.common.truth.Truth.assertThat
import org.junit.Before
import org.junit.Test
import org.koin.core.component.getScopeId
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.test.check.checkModules

class RetailHelpModuleTest : JourneyModuleDefinitionTest() {

    override fun getJourneyModules(): List<Module> {
        return listOf(
            localeSelectorModule(), helpModule(
                setOf(
                    DefaultsUserEntitlementFeature.MESSAGES,
                    DefaultsUserEntitlementFeature.REAL_TIME_COMMUNICATIONS,
                    DefaultsUserEntitlementFeature.SELF_SERVE_APPOINTMENTS,
                )
            )
        )
    }

    @Before
    fun setup() {
        koinTestRule.koin.loadModules(
            listOf(
                module {
                    single<AuthenticationUseCase> { FakeAuthenticationUseCase() }
                }
            )
        )
    }

    @Test
    fun `check dependencies are available`() {
        koinTestRule.koin.checkModules()
    }

    @Test
    fun `check ContactUsMoreMenuSection does not contain messages when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                helpModule(
                    setOf(
                        DefaultsUserEntitlementFeature.REAL_TIME_COMMUNICATIONS,
                        DefaultsUserEntitlementFeature.SELF_SERVE_APPOINTMENTS,
                    )
                )
            )
        )

        val moreJourneyScope =
            koinTestRule.koin.getOrCreateScope<MoreJourneyScope>(MoreJourneyScope::class.java.getScopeId())
        val helpConfiguration =
            moreJourneyScope.get<MoreConfiguration>(qualifier = HELP_INSTANCE_ID)

        assertThat(helpConfiguration.sections.size).isEqualTo(1)
        assertThat(helpConfiguration.sections[0].items.size).isEqualTo(3)
        assertThat(helpConfiguration.sections[0].items.find {
            it.title == DeferredText.Resource(R.string.usApp_moreMenu_item_messages_title)
        }).isNull()
    }

    @Test
    fun `check ContactUsMoreMenuSection does not contain Appointments when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                helpModule(
                    setOf(
                        DefaultsUserEntitlementFeature.MESSAGES,
                        DefaultsUserEntitlementFeature.REAL_TIME_COMMUNICATIONS,
                    )
                )
            )
        )

        val moreJourneyScope =
            koinTestRule.koin.getOrCreateScope<MoreJourneyScope>(MoreJourneyScope::class.java.getScopeId())
        val headerProfileConfiguration =
            moreJourneyScope.get<MoreConfiguration>(qualifier = HELP_INSTANCE_ID)

        assertThat(headerProfileConfiguration.sections.size).isEqualTo(1)
        assertThat(headerProfileConfiguration.sections[0].items.size).isEqualTo(3)
        assertThat(headerProfileConfiguration.sections[0].items.find {
            it.title == DeferredText.Resource(R.string.usApp_moreMenu_item_appointments_title)
        }).isNull()
        assertThat(headerProfileConfiguration.sections[0].items.find {
            it.title == DeferredText.Resource(R.string.usApp_moreMenu_item_rtc_title)
        }).isNotNull()
    }

    @Test
    fun `check ContactUsMoreMenuSection does not contain RTC when it is not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                helpModule(
                    setOf(
                        DefaultsUserEntitlementFeature.MESSAGES,
                        DefaultsUserEntitlementFeature.SELF_SERVE_APPOINTMENTS,
                    )
                )
            )
        )

        val moreJourneyScope =
            koinTestRule.koin.getOrCreateScope<MoreJourneyScope>(MoreJourneyScope::class.java.getScopeId())
        val headerProfileConfiguration =
            moreJourneyScope.get<MoreConfiguration>(qualifier = HELP_INSTANCE_ID)


        assertThat(headerProfileConfiguration.sections.size).isEqualTo(1)
        assertThat(headerProfileConfiguration.sections[0].items.size).isEqualTo(3)
        assertThat(headerProfileConfiguration.sections[0].items.find {
            it.title == DeferredText.Resource(R.string.usApp_moreMenu_item_appointments_title)
        }).isNotNull()
        assertThat(headerProfileConfiguration.sections[0].items.find {
            it.title == DeferredText.Resource(R.string.usApp_moreMenu_item_rtc_title)
        }).isNull()
    }

    @Test
    fun `check ContactUsMoreMenuSection does not contain RTC and appointments when they are not allowed`() {
        koinTestRule.koin.loadModules(
            listOf(
                helpModule(emptySet())
            )
        )

        val moreJourneyScope =
            koinTestRule.koin.getOrCreateScope<MoreJourneyScope>(MoreJourneyScope::class.java.getScopeId())
        val headerProfileConfiguration =
            moreJourneyScope.get<MoreConfiguration>(qualifier = HELP_INSTANCE_ID)

        assertThat(headerProfileConfiguration.sections.size).isEqualTo(1)
        assertThat(headerProfileConfiguration.sections[0].items.size).isEqualTo(1)
        assertThat(headerProfileConfiguration.sections[0].items.find {
            it.title == DeferredText.Resource(R.string.usApp_moreMenu_item_appointments_title)
        }).isNull()
        assertThat(headerProfileConfiguration.sections[0].items.find {
            it.title == DeferredText.Resource(R.string.usApp_moreMenu_item_rtc_title)
        }).isNull()
    }
}
