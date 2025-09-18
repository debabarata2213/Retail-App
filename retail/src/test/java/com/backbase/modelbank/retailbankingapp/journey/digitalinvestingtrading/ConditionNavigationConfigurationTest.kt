package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import com.backbase.android.design.header.DestinationByIdConfiguration
import com.backbase.android.design.header.NavigationConfiguration
import com.google.common.truth.Truth.assertThat
import org.junit.Test

internal class ConditionNavigationConfigurationTest {

    @Test
    fun `verify default configuration`() {
        val condition = { false }
        val conditionMetConfiguration = NavigationConfiguration {  }
        val conditionNotMetConfiguration = NavigationConfiguration {  }
        val conditionConfig = ConditionNavigationConfiguration {
            this.condition = condition
            this.conditionIsMetConfiguration = conditionMetConfiguration
            this.conditionNotMetConfiguration = conditionNotMetConfiguration
        }

        assertThat(conditionConfig.condition()).isFalse()
        assertThat(conditionConfig.conditionIsMetConfiguration).isEqualTo(conditionMetConfiguration)
        assertThat(conditionConfig.conditionNotMetConfiguration).isEqualTo(conditionNotMetConfiguration)
        assertThat(conditionConfig.resolveNavigationConfiguration()).isEqualTo(conditionNotMetConfiguration)
    }

    @Test
    fun `verify condition for journey is met`() {
        val condition = { true }
        val conditionMetConfiguration = NavigationConfiguration {
            navGraphId = 1
        }
        val conditionConfig = ConditionNavigationConfiguration {
            this.condition = condition
            this.conditionIsMetConfiguration = conditionMetConfiguration
        }

        assertThat(conditionConfig.condition()).isTrue()
        assertThat(conditionConfig.conditionIsMetConfiguration).isEqualTo(conditionMetConfiguration)
        assertThat(conditionConfig.conditionNotMetConfiguration).isNotEqualTo(conditionMetConfiguration)
        assertThat(conditionConfig.resolveNavigationConfiguration()).isEqualTo(conditionMetConfiguration)
    }

    @Test
    fun `verify condition for journey is not met`() {
        val condition = { false }
        val conditionNotMetConfiguration = NavigationConfiguration {
            navGraphId = 1
        }
        val conditionConfig = ConditionNavigationConfiguration {
            this.condition = condition
            this.conditionNotMetConfiguration = conditionNotMetConfiguration
        }

        assertThat(conditionConfig.condition()).isFalse()
        assertThat(conditionConfig.conditionIsMetConfiguration).isNotEqualTo(conditionNotMetConfiguration)
        assertThat(conditionConfig.conditionNotMetConfiguration).isEqualTo(conditionNotMetConfiguration)
        assertThat(conditionConfig.resolveNavigationConfiguration()).isEqualTo(conditionNotMetConfiguration)
    }

    @Test
    fun `verify always condition`() {
        val destination = DestinationByIdConfiguration {
            id = 1
        }
        val graphId = 1

        val conditionConfig = AlwaysConditionNavigationConfiguration {
            this.destination = destination
            this.navGraphId = graphId
        }

        assertThat(conditionConfig.condition()).isTrue()
    }
}