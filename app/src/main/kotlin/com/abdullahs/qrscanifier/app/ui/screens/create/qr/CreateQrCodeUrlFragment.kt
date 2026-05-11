package com.abdullahs.qrscanifier.app.ui.screens.create.qr

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.abdullahs.qrscanifier.app.databinding.FragmentCreateQrCodeUrlBinding
import com.abdullahs.qrscanifier.app.model.schema.Schema
import com.abdullahs.qrscanifier.app.model.schema.Url
import com.abdullahs.qrscanifier.app.ui.screens.create.BaseCreateBarcodeFragment
import com.abdullahs.qrscanifier.app.ui.screens.create.CreateButtonStateController
import com.abdullahs.qrscanifier.app.utils.extension.isNotBlank
import com.abdullahs.qrscanifier.app.utils.extension.textString

class CreateQrCodeUrlFragment : BaseCreateBarcodeFragment() {
    private lateinit var binding: FragmentCreateQrCodeUrlBinding
    private lateinit var buttonStateController: CreateButtonStateController
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCreateQrCodeUrlBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        showUrlPrefix()
        initButtonStateController()
    }

    override fun getBarcodeSchema(): Schema {
        return Url(binding.editText.textString)
    }

    private fun showUrlPrefix() {
        val prefix = "https://"
        binding.editText.apply {
            setText(prefix)
            setSelection(prefix.length)
            requestFocus()
        }
    }

    private fun initButtonStateController() {
        buttonStateController = CreateButtonStateController(this) { fields ->
            fields.any { it.isNotBlank() }
        }
        buttonStateController.bind(viewLifecycleOwner, binding.editText)
    }
}