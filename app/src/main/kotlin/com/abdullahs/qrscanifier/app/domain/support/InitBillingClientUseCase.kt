package com.abdullahs.qrscanifier.app.domain.support

import com.abdullahs.qrscanifier.app.data.support.SupportRepository

class InitBillingClientUseCase(private val repository: SupportRepository) {

    operator fun invoke(onConnected: (() -> Unit)? = null) {
        repository.initBillingClient(onConnected)
    }
}
