package com.abdullahs.qrscanifier.app.domain.support

import com.abdullahs.qrscanifier.app.data.support.SupportRepository

class SetPurchaseStatusListenerUseCase(private val repository: SupportRepository) {

    operator fun invoke(listener: SupportRepository.PurchaseStatusListener) {
        repository.setPurchaseStatusListener(listener)
    }
}
