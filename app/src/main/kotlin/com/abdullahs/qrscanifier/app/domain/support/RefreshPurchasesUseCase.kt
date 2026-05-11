package com.abdullahs.qrscanifier.app.domain.support

import com.abdullahs.qrscanifier.app.data.support.SupportRepository

class RefreshPurchasesUseCase(private val repository: SupportRepository) {

    operator fun invoke() {
        repository.refreshPurchases()
    }
}
