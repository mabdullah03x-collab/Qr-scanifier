package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateUpcEBinding

class CreateUpcEFragment :
    SingleTextBarcodeFragment<FragmentCreateUpcEBinding>(FragmentCreateUpcEBinding::inflate) {

    override fun getInputField(binding: FragmentCreateUpcEBinding) = binding.editText
}
