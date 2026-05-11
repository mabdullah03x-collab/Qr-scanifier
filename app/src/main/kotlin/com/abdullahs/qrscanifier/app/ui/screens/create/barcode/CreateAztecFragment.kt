package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateAztecBinding

class CreateAztecFragment :
    SingleTextBarcodeFragment<FragmentCreateAztecBinding>(FragmentCreateAztecBinding::inflate) {

    override fun getInputField(binding: FragmentCreateAztecBinding) = binding.editText
}
