package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateCode39Binding

class CreateCode39Fragment :
    SingleTextBarcodeFragment<FragmentCreateCode39Binding>(FragmentCreateCode39Binding::inflate) {

    override fun getInputField(binding: FragmentCreateCode39Binding) = binding.editText
}
