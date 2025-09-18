package com.backbase.android.uitest.screen.common

enum class UITestType {
    RegularUITest,
    FlowSelector,
    SelfEnrollment,
    UserProfileAddressAutocomplete
}

fun UITestType.ignoreAuthentication(): Boolean {
    return this == UITestType.FlowSelector || this == UITestType.SelfEnrollment
}
