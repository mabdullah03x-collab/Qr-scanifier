package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateCode128Binding

class CreateCode128Fragment :
    SingleTextBarcodeFragment<FragmentCreateCode128Binding>(FragmentCreateCode128Binding::inflate) {

    override fun getInputField(binding: FragmentCreateCode128Binding) = binding.editText
}
