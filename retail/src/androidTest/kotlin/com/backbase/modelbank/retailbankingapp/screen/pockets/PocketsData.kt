package com.backbase.modelbank.retailbankingapp.screen.pockets

import kotlin.random.Random

/**
 * Created by Backbase R&D B.V.
 *
 * These are common test data required to create a pocket from `PocketsFlowTest`
 */
object PocketsData {
    val pocketName = "Pocket ${Random.nextInt(100)}"
    val pocketWithTransactions = "Pocket ${Random.nextInt(100)}"
    const val amount = "1"
    const val decimalAmount = "{$amount}.02"
    const val newPocketName = "New Pocket"
}