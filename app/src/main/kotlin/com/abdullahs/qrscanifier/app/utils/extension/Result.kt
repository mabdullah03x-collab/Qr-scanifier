package com.abdullahs.qrscanifier.app.utils.extension

import com.abdullahs.qrscanifier.app.model.Barcode
import com.google.zxing.Result

fun Result.equalTo(barcode: Barcode?): Boolean { // FIXME: Function "equalTo" is never used
    return barcodeFormat == barcode?.format && text == barcode.text
}