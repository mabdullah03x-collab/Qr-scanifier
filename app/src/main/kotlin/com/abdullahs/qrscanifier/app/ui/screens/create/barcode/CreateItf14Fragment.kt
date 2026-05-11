package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateItf14Binding

class CreateItf14Fragment :
    SingleTextBarcodeFragment<FragmentCreateItf14Binding>(FragmentCreateItf14Binding::inflate) {

    override fun getInputField(binding: FragmentCreateItf14Binding) = binding.editText
}
