package com.abdullahs.qrscanifier.app.utils.extension

import java.util.Locale

val Locale?.isRussian: Boolean get() = this?.language == "ru" // FIXME: Property "isRussian" is never used