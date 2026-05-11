package com.abdullahs.qrscanifier.app.domain.support

import com.abdullahs.qrscanifier.app.data.support.SupportRepository

class QueryProductDetailsUseCase(private val repository: SupportRepository) {

    operator fun invoke(
        productIds: List<String>,
        listener: SupportRepository.OnProductDetailsListener,
    ) {
        repository.queryProductDetails(productIds, listener)
    }
}
