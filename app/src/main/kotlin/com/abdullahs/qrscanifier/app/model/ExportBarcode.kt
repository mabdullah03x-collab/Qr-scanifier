package com.abdullahs.qrscanifier.app.model

import androidx.room.TypeConverters
import com.abdullahs.qrscanifier.app.domain.history.BarcodeDatabaseTypeConverter
import com.google.zxing.BarcodeFormat

@TypeConverters(BarcodeDatabaseTypeConverter::class)
data class ExportBarcode(
    val date: Long, val format: BarcodeFormat, val text: String
)