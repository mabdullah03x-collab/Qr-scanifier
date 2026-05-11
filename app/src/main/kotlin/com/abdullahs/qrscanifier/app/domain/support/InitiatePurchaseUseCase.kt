package com.abdullahs.qrscanifier.app.domain.support

import com.abdullahs.qrscanifier.app.data.support.SupportRepository

class InitiatePurchaseUseCase(private val repository: SupportRepository) {

    operator fun invoke(productId: String): SupportRepository.BillingFlowLauncher? {
        return repository.initiatePurchase(productId)
    }
}
