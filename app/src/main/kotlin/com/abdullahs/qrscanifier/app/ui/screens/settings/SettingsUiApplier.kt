package com.abdullahs.qrscanifier.app.ui.screens.settings

import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.abdullahs.qrscanifier.app.R

object SettingsUiApplier {
    fun apply(activity: AppCompatActivity, uiState: SettingsUiState) {
        AppCompatDelegate.setDefaultNightMode(uiState.themeMode)
        val languageTag = uiState.languageTag ?: activity.getString(R.string.default_value_language)
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(languageTag))
    }
}
