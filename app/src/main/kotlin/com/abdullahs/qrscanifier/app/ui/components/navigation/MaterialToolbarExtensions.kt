package com.abdullahs.qrscanifier.app.ui.components.navigation

import androidx.appcompat.app.AppCompatActivity

fun AppCompatActivity.setupToolbarWithUpNavigation() {
    supportActionBar?.setDisplayHomeAsUpEnabled(true)
    supportActionBar?.setHomeButtonEnabled(true)
}
