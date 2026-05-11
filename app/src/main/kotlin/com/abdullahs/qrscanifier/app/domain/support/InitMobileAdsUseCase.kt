package com.abdullahs.qrscanifier.app.domain.support

import com.abdullahs.qrscanifier.app.data.support.SupportRepository
import com.google.android.gms.ads.AdRequest

class InitMobileAdsUseCase(private val repository: SupportRepository) {

    operator fun invoke(): AdRequest {
        return repository.initMobileAds()
    }
}
