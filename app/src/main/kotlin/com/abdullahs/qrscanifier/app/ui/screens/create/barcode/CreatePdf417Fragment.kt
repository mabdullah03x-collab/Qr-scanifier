package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreatePdf417Binding

class CreatePdf417Fragment :
    SingleTextBarcodeFragment<FragmentCreatePdf417Binding>(FragmentCreatePdf417Binding::inflate) {

    override fun getInputField(binding: FragmentCreatePdf417Binding) = binding.editText
}
