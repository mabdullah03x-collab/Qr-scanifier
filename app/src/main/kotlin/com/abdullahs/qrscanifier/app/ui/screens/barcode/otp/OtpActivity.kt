package com.abdullahs.qrscanifier.app.ui.screens.barcode.otp

import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.viewModels
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.abdullahs.qrscanifier.app.R
import com.abdullahs.qrscanifier.app.databinding.ActivityBarcodeOtpBinding
import com.abdullahs.qrscanifier.app.domain.create.OTPGenerator
import com.abdullahs.qrscanifier.app.model.schema.OtpAuth
import com.abdullahs.qrscanifier.app.ui.components.navigation.UpNavigationActivity
import com.abdullahs.qrscanifier.app.ui.components.navigation.setupToolbarWithUpNavigation
import com.abdullahs.qrscanifier.app.utils.extension.orZero
import com.abdullahs.qrscanifier.app.utils.helpers.EdgeToEdgeHelper
import kotlinx.coroutines.launch
import me.zhanghai.android.fastscroll.FastScrollerBuilder
import org.koin.android.ext.android.inject

class OtpActivity : UpNavigationActivity() {
    private lateinit var binding: ActivityBarcodeOtpBinding
    private val otpGenerator: OTPGenerator by inject()

    companion object {
        private const val OTP_KEY = "OTP_KEY"
        fun start(context: Context, opt: OtpAuth) {
            val intent = Intent(context, OtpActivity::class.java).apply {
                putExtra(OTP_KEY, opt)
            }
            context.startActivity(intent)
        }
    }

    private var resolvedOtpArgs: OtpAuth? = null

    private val viewModel: OtpViewModel by viewModels {
        val otp = requireNotNull(resolvedOtpArgs) { "OtpActivity requires an OtpAuth argument" }
        OtpViewModelFactory(otp, otpGenerator)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        resolvedOtpArgs = savedInstanceState?.let(::restoreOtpFromBundle)
            ?: extractOtpFromIntent(intent)

        if (resolvedOtpArgs == null) {
            handleMissingOtpArgs()
            return
        }

        binding = ActivityBarcodeOtpBinding.inflate(layoutInflater)
        EdgeToEdgeHelper.applyEdgeToEdge(window = window, view = binding.root)
        setContentView(binding.root)
        setupToolbarWithUpNavigation()
        enableSecurity()
        handleRefreshOtpClicked()
        collectUiState()
        FastScrollerBuilder(binding.scrollView).useMd2Style().build()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        resolvedOtpArgs?.let { otp ->
            outState.putSerializable(OTP_KEY, otp)
        }
    }

    private fun enableSecurity() {
        window.setFlags(
            WindowManager.LayoutParams.FLAG_SECURE,
            WindowManager.LayoutParams.FLAG_SECURE
        )
    }

    private fun handleRefreshOtpClicked() {
        binding.buttonRefresh.setOnClickListener {
            viewModel.refreshOtp()
        }
    }

    private fun collectUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { uiState ->
                    renderUiState(uiState)
                }
            }
        }
    }

    private fun renderUiState(uiState: OtpUiState) {
        binding.buttonRefresh.isVisible = uiState.isHotp
        binding.textViewCounter.isVisible = uiState.isHotp
        if (uiState.isHotp) {
            binding.textViewCounter.text =
                getString(R.string.counter, uiState.counter.orZero().toString())
        }

        val timerVisible = uiState.isTotp && uiState.timerState is TimerUiState.Visible
        binding.textViewTimer.isVisible = timerVisible
        if (timerVisible) {
            val timerState = uiState.timerState
            binding.textViewTimer.text = getString(
                R.string.timer_left,
                timerState.minutes.toTimeComponent(),
                timerState.seconds.toTimeComponent()
            )
        }

        binding.textViewPassword.text =
            uiState.password ?: getString(R.string.unable_to_generate_password)
    }

    private fun Long.toTimeComponent(): String {
        return if (this >= 10) {
            toString()
        } else {
            "0$this"
        }
    }

    @Suppress("DEPRECATION")
    private fun extractOtpFromIntent(source: Intent?): OtpAuth? {
        if (source == null) return null
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            source.getSerializableExtra(OTP_KEY, OtpAuth::class.java)
        } else {
            source.getSerializableExtra(OTP_KEY) as? OtpAuth
        }
    }

    @Suppress("DEPRECATION")
    private fun restoreOtpFromBundle(bundle: Bundle): OtpAuth? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            bundle.getSerializable(OTP_KEY, OtpAuth::class.java)
        } else {
            bundle.getSerializable(OTP_KEY) as? OtpAuth
        }
    }

    private fun handleMissingOtpArgs() {
        Toast.makeText(this, R.string.error_missing_otp_data, Toast.LENGTH_SHORT).show()
        finish()
    }
}
