package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateCode93Binding

class CreateCode93Fragment :
    SingleTextBarcodeFragment<FragmentCreateCode93Binding>(FragmentCreateCode93Binding::inflate) {

    override fun getInputField(binding: FragmentCreateCode93Binding) = binding.editText
}
