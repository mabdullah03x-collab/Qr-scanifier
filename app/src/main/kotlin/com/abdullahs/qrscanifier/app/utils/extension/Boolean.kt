package com.abdullahs.qrscanifier.app.utils.extension

fun Boolean?.orFalse(): Boolean {
    return this == true
}