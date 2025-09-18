/*
 * Created by Backbase R&D B.V. on 02/10/2024.
 */
package com.backbase.modelbank.retailbankingapp.journey.flowselector

import com.backbase.android.flow.selector.FlowSelectorConfiguration
import org.koin.core.definition.Definition
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Registers a module definition for the Flow Selector Journey using the provided configuration block.
 *
 * This function allows you to configure dependencies specific to the Flow Selector Journey by
 * applying the provided configuration block to a [FlowSelectorDependenciesScope].
 *
 * @param block The configuration block where you can define the [FlowSelectorConfiguration].
 */
internal fun Module.flowSelectorModule(block: FlowSelectorDependenciesScope.() -> Unit) {
    val dependencies = FlowSelectorDependenciesScope().apply(block)

    factory(definition = dependencies.flowSelectorConfiguration)
}

/**
 * Provides a pre-configured Koin module for the Flow Selector Journey.
 *
 * This function creates a Koin module and sets up the [FlowSelectorConfiguration] using
 * default values. It simplifies the process of adding the Flow Selector Journey to the
 * dependency graph.
 *
 * @return A Koin [Module] for the Flow Selector Journey.
 */
internal fun flowSelectorModule(): Module = module {
    flowSelectorModule {
        flowSelectorConfiguration = {
            FlowSelectorConfiguration { }
        }
    }
}

/**
 * A scope for defining the dependencies of the Flow Selector Journey.
 *
 * This class provides a way to define and configure the [FlowSelectorConfiguration] for the Flow
 * Selector Journey. It is used internally by the `flowSelectorModule()` functions to bind
 * dependencies related to the Flow Selector functionality.
 */
class FlowSelectorDependenciesScope internal constructor() {

    /**
     * The definition of [FlowSelectorConfiguration] for the Flow Selector Journey.
     *
     * This property holds the factory definition for providing the [FlowSelectorConfiguration]
     * within the Koin dependency injection framework.
     */
    lateinit var flowSelectorConfiguration: Definition<FlowSelectorConfiguration>

    companion object {
        /**
         * The request code for the Flow Selector Journey.
         *
         * This constant is used to identify the Flow Selector Journey when requesting an
         * activity result.
         */
        const val FLOW_SELECTOR_REQUEST_CODE = 61
        const val FLOW_SELECTOR_FAMILY_BANKING_REQUEST_CODE = 62
    }
}

