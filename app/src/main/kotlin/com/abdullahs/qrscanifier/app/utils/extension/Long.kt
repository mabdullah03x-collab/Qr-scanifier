package com.abdullahs.qrscanifier.app.utils.extension

fun Long?.orZero(): Long {
    return this ?: 0L
}