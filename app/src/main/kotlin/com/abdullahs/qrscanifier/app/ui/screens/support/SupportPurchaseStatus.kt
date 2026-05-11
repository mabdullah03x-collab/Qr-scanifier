package com.abdullahs.qrscanifier.app.ui.screens.support

data class SupportPurchaseStatus(
    val productId: String,
    val state: State,
    val isNewPurchase: Boolean,
) {

    enum class State {
        GRANTED,
        REVOKED,
    }
}
