package com.abdullahs.qrscanifier.app.ui.screens.settings

import com.abdullahs.qrscanifier.app.R

class AdvancedSettingsActivity : BasePreferenceActivity() {
    override val toolbarTitleResId: Int = R.string.advanced

    override fun createPreferenceFragment() = AdvancedSettingsFragment()

    class AdvancedSettingsFragment : BasePreferenceFragment(R.xml.preferences_advanced)
}
