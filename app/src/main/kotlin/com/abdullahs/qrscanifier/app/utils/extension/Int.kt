package com.abdullahs.qrscanifier.app.utils.extension

fun Int?.orZero(): Int {
    return this ?: 0
}