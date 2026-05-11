package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateUpcABinding

class CreateUpcAFragment :
    SingleTextBarcodeFragment<FragmentCreateUpcABinding>(FragmentCreateUpcABinding::inflate) {

    override fun getInputField(binding: FragmentCreateUpcABinding) = binding.editText
}
