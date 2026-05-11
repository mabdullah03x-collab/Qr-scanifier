package com.abdullahs.qrscanifier.app.ui.components.navigation


abstract class UpNavigationActivity : BaseActivity() {

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
