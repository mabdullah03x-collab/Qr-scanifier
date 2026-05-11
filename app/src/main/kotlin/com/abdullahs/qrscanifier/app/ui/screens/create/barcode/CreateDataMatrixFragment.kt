package com.abdullahs.qrscanifier.app.ui.screens.create.barcode

import com.abdullahs.qrscanifier.app.databinding.FragmentCreateDataMatrixBinding

class CreateDataMatrixFragment :
    SingleTextBarcodeFragment<FragmentCreateDataMatrixBinding>(FragmentCreateDataMatrixBinding::inflate) {

    override fun getInputField(binding: FragmentCreateDataMatrixBinding) = binding.editText
}
