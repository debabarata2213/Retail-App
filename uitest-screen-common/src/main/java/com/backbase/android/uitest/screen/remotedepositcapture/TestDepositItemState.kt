package com.backbase.android.uitest.screen.remotedepositcapture

/**
 * Data class used to pass check verification state to [TestRdcServiceUseCase] during
 * `RDC Journey` local UI tests
 */

data class TestDepositItemState(
    var isUnverified: Boolean = false,
    var isRejected: Boolean = false,
    var isLimitExceed: Boolean = false
)