package com.abdullahs.qrscanifier.app.domain.scan

import com.abdullahs.qrscanifier.app.model.Barcode
import com.abdullahs.qrscanifier.app.model.schema.App
import com.abdullahs.qrscanifier.app.model.schema.BoardingPass
import com.abdullahs.qrscanifier.app.model.schema.Bookmark
import com.abdullahs.qrscanifier.app.model.schema.Cryptocurrency
import com.abdullahs.qrscanifier.app.model.schema.Email
import com.abdullahs.qrscanifier.app.model.schema.Geo
import com.abdullahs.qrscanifier.app.model.schema.GoogleMaps
import com.abdullahs.qrscanifier.app.model.schema.MeCard
import com.abdullahs.qrscanifier.app.model.schema.Mms
import com.abdullahs.qrscanifier.app.model.schema.NZCovidTracer
import com.abdullahs.qrscanifier.app.model.schema.Other
import com.abdullahs.qrscanifier.app.model.schema.OtpAuth
import com.abdullahs.qrscanifier.app.model.schema.Phone
import com.abdullahs.qrscanifier.app.model.schema.Schema
import com.abdullahs.qrscanifier.app.model.schema.Sms
import com.abdullahs.qrscanifier.app.model.schema.Url
import com.abdullahs.qrscanifier.app.model.schema.VCard
import com.abdullahs.qrscanifier.app.model.schema.VEvent
import com.abdullahs.qrscanifier.app.model.schema.Wifi
import com.abdullahs.qrscanifier.app.model.schema.Youtube
import com.abdullahs.qrscanifier.app.utils.extension.toZxingFormat
import com.google.zxing.BarcodeFormat
import com.google.mlkit.vision.barcode.common.Barcode as MlKitBarcode

object BarcodeParser {
    fun parse(barcode: MlKitBarcode): Barcode? {
        val rawValue = barcode.rawValue ?: return null
        val format = barcode.format.toZxingFormat() ?: return null
        return parse(format = format, text = rawValue)
    }

    fun parse(
        format: BarcodeFormat,
        text: String,
        timestamp: Long = System.currentTimeMillis(),
        errorCorrectionLevel: String? = null,
        country: String? = null,
    ): Barcode {
        val schema = parseSchema(format, text)
        return Barcode(
            text = text,
            formattedText = schema.toFormattedText(),
            format = format,
            schema = schema.schema,
            date = timestamp,
            errorCorrectionLevel = errorCorrectionLevel,
            country = country
        )
    }

    fun parseSchema(format: BarcodeFormat, text: String): Schema {
        if (format != BarcodeFormat.QR_CODE) {
            return BoardingPass.parse(text) ?: Other(text)
        }
        return App.parse(text) ?: Youtube.parse(text) ?: GoogleMaps.parse(text) ?: Url.parse(text)
        ?: Phone.parse(text) ?: Geo.parse(text) ?: Bookmark.parse(text) ?: Sms.parse(text)
        ?: Mms.parse(text) ?: Wifi.parse(text) ?: Email.parse(text) ?: Cryptocurrency.parse(text)
        ?: VEvent.parse(text)
        ?: MeCard.parse(text) ?: VCard.parse(text) ?: OtpAuth.parse(text) ?: NZCovidTracer.parse(
            text
        ) ?: BoardingPass.parse(text) ?: Other(text)
    }
}