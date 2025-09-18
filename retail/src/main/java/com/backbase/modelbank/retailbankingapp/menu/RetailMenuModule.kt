package com.backbase.modelbank.retailbankingapp.menu

import android.content.Context
import com.backbase.android.app.AppRouting
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.menu.MenuConfiguration
import com.backbase.android.app.menu.TabHeaderMenuProviderImpl
import com.backbase.android.app.menu.bottom.configuration.BottomMenuConfiguration
import com.backbase.android.app.menu.menuModule
import com.backbase.android.app.menu.topbar.TopHeaderBarRouter
import com.backbase.android.design.header.TopBarConfiguration
import com.backbase.engagementchannels.unreadnotifications.gen_2_notification_client_3.UnreadNotificationsUseCase
import com.backbase.modelbank.retailbankingapp.R
import com.backbase.modelbank.retailbankingapp.journey.notifications.NotificationMenuItemTransformer
import com.backbase.modelbank.retailbankingapp.menu.provider.MenuConfigurationProvider
import com.backbase.modelbank.retailbankingapp.menu.provider.RetailTopHeaderBarRouterImpl
import org.koin.core.module.Module
import org.koin.dsl.module
import com.backbase.android.design.header.MenuConfiguration as MDSMenuConfiguration

internal fun menuModule(allowedFeatures: Set<UserEntitlementFeature>): Module =
    module {
        menuModule {
            menuConfiguration = {
                MenuConfiguration {
                    topBarConfiguration = TopBarConfiguration {
                        menu = MDSMenuConfiguration {
                            menuProvider = TabHeaderMenuProviderImpl(R.menu.retail_topbar_menu)
                        }
                    }
                    bottomMenuConfiguration = BottomMenuConfiguration {
                        rootNavigationRes = R.navigation.navigation_home_screen
                        items =
                            MenuConfigurationProvider(get<Context>()).getMenuList(allowedFeatures)
                    }
                }
            }
            menuItemTransformers = {
                listOf(
                    NotificationMenuItemTransformer(
                        itemId = R.id.notifications,
                        unreadNotificationUseCase = getKoin().get<UnreadNotificationsUseCase>()
                    )
                )
            }
        }

        single<TopHeaderBarRouter> { RetailTopHeaderBarRouterImpl(get<AppRouting>()) }
    }
