package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.design.header.NavigationConfiguration

/**
 * Is a configuration for obtaining [NavigationConfiguration] with [condition]. Main purpose is to be able
 * to handle several (two in that case) navigation configs, that could be changed if the [condition]
 * is met or not. For instance - which [NavigationConfiguration] we should bring if the [BottomMenu]
 * is shown or not (this particular case is used for proper configuration of navigation in 'Investing'
 * tab. So if we wanna show [BottomMenu] for second in the future - the configuration could be easily
 * changed by replacing the condition. Other staff will be executed automatically.
 *
 * @property condition is a lambda, that returns [Boolean] value - to select what [NavigationConfiguration]
 * should be executed.
 * @property conditionNotMetConfiguration is a [NavigationConfiguration] in case if the configuration
 * is met (true).
 * @property conditionNotMetConfiguration is a [NavigationConfiguration] in case if the configuration
 * is not met (false).
 */
internal class ConditionNavigationConfiguration private constructor(
    internal val condition: () -> Boolean,
    internal val conditionIsMetConfiguration: NavigationConfiguration,
    internal val conditionNotMetConfiguration: NavigationConfiguration
) {

    class Builder internal constructor() {

        internal var condition: () -> Boolean = { false }

        internal var conditionIsMetConfiguration: NavigationConfiguration = NavigationConfiguration {  }

        internal var conditionNotMetConfiguration: NavigationConfiguration = NavigationConfiguration {  }

        internal fun build(): ConditionNavigationConfiguration {
            return ConditionNavigationConfiguration(condition, conditionIsMetConfiguration, conditionNotMetConfiguration)
        }
    }

    internal fun resolveNavigationConfiguration(): NavigationConfiguration {
        return when(condition()) {
            true -> conditionIsMetConfiguration
            else -> conditionNotMetConfiguration
        }
    }
}

internal fun ConditionNavigationConfiguration(builder: ConditionNavigationConfiguration.Builder.() -> Unit): ConditionNavigationConfiguration =
    ConditionNavigationConfiguration.Builder().apply(builder).build()

internal fun AlwaysConditionNavigationConfiguration(builder: NavigationConfiguration.Builder.() -> Unit): ConditionNavigationConfiguration =
    ConditionNavigationConfiguration {
        condition = { true }
        conditionIsMetConfiguration = NavigationConfiguration(builder)
    }