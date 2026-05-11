package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateEan8Binding

class CreateEan8Fragment :
    SingleTextBarcodeFragment<FragmentCreateEan8Binding>(FragmentCreateEan8Binding::inflate) {

    override fun getInputField(binding: FragmentCreateEan8Binding) = binding.editText
}
