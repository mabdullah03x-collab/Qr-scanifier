package com.abdullahs.qrscanifier.app.ui.screens.settings

import com.abdullahs.qrscanifier.app.R

class SecurityPrivacySettingsActivity : BasePreferenceActivity() {
    override val toolbarTitleResId: Int = R.string.security_and_privacy

    override fun createPreferenceFragment() =
        SecurityPrivacySettingsFragment()

    class SecurityPrivacySettingsFragment :
        BasePreferenceFragment(R.xml.preferences_security_privacy)
}
