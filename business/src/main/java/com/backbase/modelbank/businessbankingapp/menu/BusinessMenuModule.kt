/*
* Created by Backbase R&D B.V. on 31/07/2024.
*/
package com.backbase.modelbank.businessbankingapp.menu

import android.content.Context
import com.backbase.android.app.feature_filter.UserEntitlementFeature
import com.backbase.android.app.menu.MenuConfiguration
import com.backbase.android.app.menu.TabHeaderMenuProviderImpl
import com.backbase.android.app.menu.bottom.configuration.BottomMenuConfiguration
import com.backbase.android.app.menu.menuModule
import com.backbase.android.app.menu.topbar.TopHeaderBarRouter
import com.backbase.android.design.header.AvatarConfiguration
import com.backbase.android.design.header.TopBarConfiguration
import com.backbase.engagementchannels.unreadnotifications.gen_2_notification_client_3.UnreadNotificationsUseCase
import com.backbase.modelbank.businessbankingapp.R
import com.backbase.modelbank.businessbankingapp.journey.notifications.BusinessNotificationMenuItemTransformer
import com.backbase.modelbank.businessbankingapp.menu.provider.BusinessTopHeaderBarRouterImpl
import com.backbase.modelbank.businessbankingapp.menu.provider.MenuConfigurationProvider
import org.koin.core.module.Module
import org.koin.dsl.module
import com.backbase.android.design.header.MenuConfiguration as MDSMenuConfiguration

internal fun menuModule(allowedFeatures: Set<UserEntitlementFeature>): Module =
    module {
        menuModule {
            menuConfiguration = {
                //The values are hard-coded to provide an example for any default values set by the VS.
                MenuConfiguration {
                    topBarConfiguration = TopBarConfiguration {
                        avatar = AvatarConfiguration {
                            initials = "IN"
                        }
                        title = "Title"
                        subtitle = "SubTitle"
                        menu = MDSMenuConfiguration {
                            menuProvider =
                                TabHeaderMenuProviderImpl(R.menu.business_topbar_menu)
                        }
                    }
                    bottomMenuConfiguration = BottomMenuConfiguration {
                        rootNavigationRes = R.navigation.navigation_business
                        items =
                            MenuConfigurationProvider(get<Context>()).getMenuList(allowedFeatures)
                    }
                }
            }
            menuItemTransformers = {
                listOf(
                    BusinessNotificationMenuItemTransformer(
                        itemId = R.id.notifications,
                        unreadNotificationUseCase = getKoin().get<UnreadNotificationsUseCase>()
                    )
                )
            }
        }

        single<TopHeaderBarRouter> { BusinessTopHeaderBarRouterImpl(get()) }
    }
