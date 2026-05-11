package com.abdullahs.qrscanifier.app.ui.screens.barcode.save

import android.Manifest
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.abdullahs.qrscanifier.app.R
import com.abdullahs.qrscanifier.app.databinding.ActivitySaveBarcodeAsImageBinding
import com.abdullahs.qrscanifier.app.domain.barcode.BarcodeImageGenerator
import com.abdullahs.qrscanifier.app.domain.barcode.BarcodeImageSaver
import com.abdullahs.qrscanifier.app.model.Barcode
import com.abdullahs.qrscanifier.app.ui.components.navigation.BaseActivity
import com.abdullahs.qrscanifier.app.utils.extension.showError
import com.abdullahs.qrscanifier.app.utils.extension.unsafeLazy
import com.abdullahs.qrscanifier.app.utils.helpers.EdgeToEdgeHelper
import com.abdullahs.qrscanifier.app.utils.helpers.PermissionsHelper
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch
import me.zhanghai.android.fastscroll.FastScrollerBuilder
import org.koin.android.ext.android.inject

class SaveBarcodeAsImageActivity : BaseActivity() {
    private lateinit var binding: ActivitySaveBarcodeAsImageBinding
    private val barcodeImageGenerator: BarcodeImageGenerator by inject()
    private val barcodeImageSaver: BarcodeImageSaver by inject()
    private val permissionsHelper: PermissionsHelper by inject()
    private val viewModel: SaveBarcodeAsImageViewModel by viewModels {
        SaveBarcodeAsImageViewModelFactory(barcodeImageGenerator, barcodeImageSaver)
    }

    companion object {
        private const val REQUEST_PERMISSIONS_CODE = 101
        private val PERMISSIONS = arrayOf(Manifest.permission.WRITE_EXTERNAL_STORAGE)
        private const val BARCODE_KEY = "BARCODE_KEY"

        fun start(context: Context, barcode: Barcode) {
            val intent = Intent(context, SaveBarcodeAsImageActivity::class.java).apply {
                putExtra(BARCODE_KEY, barcode)
            }
            context.startActivity(intent)
        }
    }

    @Suppress("DEPRECATION")
    private val barcode by unsafeLazy {
        intent?.getSerializableExtra(BARCODE_KEY) as? Barcode
            ?: throw IllegalArgumentException("No barcode passed")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySaveBarcodeAsImageBinding.inflate(layoutInflater)
        EdgeToEdgeHelper.applyEdgeToEdge(window = window, view = binding.root)
        setContentView(binding.root)
        initFormatSpinner()
        initSaveButton()
        FastScrollerBuilder(binding.scrollView).useMd2Style().build()
        observeUiState()
        observeEvents()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_PERMISSIONS_CODE && permissionsHelper.areAllPermissionsGranted(
                grantResults
            )
        ) {
            saveBarcode()
        }
    }

    private fun initFormatSpinner() {
        binding.spinnerSaveAs.adapter = ArrayAdapter.createFromResource(
            this, R.array.activity_save_barcode_as_image_formats, R.layout.item_spinner
        ).apply {
            setDropDownViewResource(R.layout.item_spinner_dropdown)
        }
    }

    private fun initSaveButton() {
        binding.buttonSave.setOnClickListener {
            requestPermissions()
        }
    }

    private fun requestPermissions() {
        permissionsHelper.requestPermissions(this, PERMISSIONS, REQUEST_PERMISSIONS_CODE)
    }

    private fun saveBarcode() {
        val format =
            SaveBarcodeAsImageFormat.fromSpinnerIndex(binding.spinnerSaveAs.selectedItemPosition)
                ?: return
        viewModel.saveBarcode(applicationContext, barcode, format)
    }

    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    showLoading(state.isSaving)
                    binding.buttonSave.isEnabled = state.isSaving.not()
                }
            }
        }
    }

    private fun observeEvents() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.events.collect { event ->
                    when (event) {
                        SaveBarcodeAsImageEvent.Success -> showBarcodeSaved()
                        is SaveBarcodeAsImageEvent.Error -> showError(event.throwable)
                    }
                }
            }
        }
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBarLoading.isVisible = isLoading
        binding.scrollView.isVisible = !isLoading
    }

    private fun showBarcodeSaved() {
        Snackbar.make(binding.root, R.string.snack_saved_to_gallery, Snackbar.LENGTH_LONG).show()
        finish()
    }
}