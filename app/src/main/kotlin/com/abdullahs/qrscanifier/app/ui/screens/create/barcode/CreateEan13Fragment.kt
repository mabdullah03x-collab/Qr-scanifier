package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateEan13Binding

class CreateEan13Fragment :
    SingleTextBarcodeFragment<FragmentCreateEan13Binding>(FragmentCreateEan13Binding::inflate) {

    override fun getInputField(binding: FragmentCreateEan13Binding) = binding.editText
}
