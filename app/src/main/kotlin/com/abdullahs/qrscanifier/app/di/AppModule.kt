package com.abdullahs.qrscanifier.app.di

import androidx.room.Room
import com.abdullahs.qrscanifier.app.data.engagement.SharedPreferencesAppEngagementRepository
import com.abdullahs.qrscanifier.app.data.settings.SharedPreferencesMainPreferencesRepository
import com.abdullahs.qrscanifier.app.data.settings.SharedPreferencesUsageAndDiagnosticsRepository
import com.abdullahs.qrscanifier.app.data.support.GoogleSupportRepository
import com.abdullahs.qrscanifier.app.data.support.SupportRepository
import com.abdullahs.qrscanifier.app.domain.barcode.BarcodeDetailsRepository
import com.abdullahs.qrscanifier.app.domain.barcode.BarcodeImageGenerator
import com.abdullahs.qrscanifier.app.domain.barcode.BarcodeImageSaver
import com.abdullahs.qrscanifier.app.domain.barcode.WifiConnector
import com.abdullahs.qrscanifier.app.domain.create.ContactHelper
import com.abdullahs.qrscanifier.app.domain.create.OTPGenerator
import com.abdullahs.qrscanifier.app.domain.engagement.AppEngagementRepository
import com.abdullahs.qrscanifier.app.domain.history.BARCODE_DATABASE_MIGRATION_1_2
import com.abdullahs.qrscanifier.app.domain.history.BarcodeDatabase
import com.abdullahs.qrscanifier.app.domain.history.BarcodeDatabaseFactory
import com.abdullahs.qrscanifier.app.domain.history.BarcodeHistoryRepository
import com.abdullahs.qrscanifier.app.domain.history.BarcodeSaver
import com.abdullahs.qrscanifier.app.domain.main.MainPreferencesRepository
import com.abdullahs.qrscanifier.app.domain.scan.BarcodeImageScanner
import com.abdullahs.qrscanifier.app.domain.scan.BarcodeParser
import com.abdullahs.qrscanifier.app.domain.settings.Settings
import com.abdullahs.qrscanifier.app.domain.settings.UsageAndDiagnosticsPreferencesRepository
import com.abdullahs.qrscanifier.app.domain.support.InitBillingClientUseCase
import com.abdullahs.qrscanifier.app.domain.support.InitMobileAdsUseCase
import com.abdullahs.qrscanifier.app.domain.support.InitiatePurchaseUseCase
import com.abdullahs.qrscanifier.app.domain.support.QueryProductDetailsUseCase
import com.abdullahs.qrscanifier.app.domain.support.RefreshPurchasesUseCase
import com.abdullahs.qrscanifier.app.domain.support.SetPurchaseStatusListenerUseCase
import com.abdullahs.qrscanifier.app.utils.helpers.PermissionsHelper
import com.abdullahs.qrscanifier.app.utils.helpers.RotationHelper
import kotlinx.coroutines.Dispatchers
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val appModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            BarcodeDatabaseFactory::class.java,
            "db"
        ).addMigrations(BARCODE_DATABASE_MIGRATION_1_2).build()
    }

    single<BarcodeDatabase> { get<BarcodeDatabaseFactory>().getBarcodeDatabase() }

    single { BarcodeHistoryRepository(get()) }

    single { Settings(androidContext()) }

    single<MainPreferencesRepository> { SharedPreferencesMainPreferencesRepository(androidContext()) }
    single<UsageAndDiagnosticsPreferencesRepository> {
        SharedPreferencesUsageAndDiagnosticsRepository(androidContext())
    }
    single<AppEngagementRepository> { SharedPreferencesAppEngagementRepository(androidContext()) }

    single { BarcodeParser }
    single { BarcodeImageScanner }
    single { BarcodeImageGenerator }
    single { BarcodeSaver }
    single { BarcodeImageSaver }
    single { BarcodeDetailsRepository(get(), Dispatchers.IO) }
    single { WifiConnector }
    single { OTPGenerator }
    single { ContactHelper }
    single { PermissionsHelper }
    single { RotationHelper }
    single<SupportRepository> { GoogleSupportRepository(androidContext()) }
    single { InitBillingClientUseCase(get()) }
    single { QueryProductDetailsUseCase(get()) }
    single { InitiatePurchaseUseCase(get()) }
    single { InitMobileAdsUseCase(get()) }
    single { RefreshPurchasesUseCase(get()) }
    single { SetPurchaseStatusListenerUseCase(get()) }
}
