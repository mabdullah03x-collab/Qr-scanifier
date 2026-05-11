package com.abdullahs.qrscanifier.app.ui.screens.settings

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.preference.PreferenceFragmentCompat
import com.abdullahs.qrscanifier.app.R
import com.abdullahs.qrscanifier.app.databinding.ActivitySettingsBinding
import com.abdullahs.qrscanifier.app.domain.main.MainPreferencesRepository
import com.abdullahs.qrscanifier.app.utils.helpers.EdgeToEdgeHelper
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject

abstract class BasePreferenceActivity : AppCompatActivity() {
    protected lateinit var binding: ActivitySettingsBinding
    private val preferencesRepository: MainPreferencesRepository by inject()
    private val settingsViewModel: SettingsViewModel by viewModels {
        SettingsViewModelFactory(preferencesRepository)
    }

    protected open val toolbarTitleResId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        EdgeToEdgeHelper.applyEdgeToEdge(window = window, view = binding.root)
        setContentView(binding.root)
        if (supportFragmentManager.findFragmentByTag(FRAGMENT_TAG) == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.settings, createPreferenceFragment(), FRAGMENT_TAG)
                .commit()
        }
        toolbarTitleResId?.let(::setTitle)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        observeViewModel()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                settingsViewModel.uiState.collect { uiState ->
                    SettingsUiApplier.apply(this@BasePreferenceActivity, uiState)
                }
            }
        }
    }

    protected abstract fun createPreferenceFragment(): PreferenceFragmentCompat

    private companion object {
        private const val FRAGMENT_TAG = "settings_fragment"
    }
}
