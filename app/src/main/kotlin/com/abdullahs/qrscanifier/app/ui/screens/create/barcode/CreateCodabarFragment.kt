package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateCodabarBinding

class CreateCodabarFragment :
    SingleTextBarcodeFragment<FragmentCreateCodabarBinding>(FragmentCreateCodabarBinding::inflate) {

    override fun getInputField(binding: FragmentCreateCodabarBinding) = binding.editText
}
