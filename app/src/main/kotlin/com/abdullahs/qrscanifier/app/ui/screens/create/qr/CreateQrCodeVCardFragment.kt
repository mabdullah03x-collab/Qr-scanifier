package com.abdullahs.qrscanifier.app.ui.screens.create.qr

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.abdullahs.qrscanifier.app.databinding.FragmentCreateQrCodeVcardBinding
import com.abdullahs.qrscanifier.app.model.Contact
import com.abdullahs.qrscanifier.app.model.schema.Schema
import com.abdullahs.qrscanifier.app.model.schema.VCard
import com.abdullahs.qrscanifier.app.ui.screens.create.BaseCreateBarcodeFragment
import com.abdullahs.qrscanifier.app.utils.extension.textString

class CreateQrCodeVCardFragment : BaseCreateBarcodeFragment() {
    private lateinit var binding: FragmentCreateQrCodeVcardBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCreateQrCodeVcardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.editTextFirstName.requestFocus()
        parentActivity.isCreateBarcodeButtonEnabled = true
    }

    override fun getBarcodeSchema(): Schema {
        return VCard(
            firstName = binding.editTextFirstName.textString,
            lastName = binding.editTextLastName.textString,
            organization = binding.editTextOrganization.textString,
            title = binding.editTextJob.textString,
            email = binding.editTextEmail.textString,
            phone = binding.editTextPhone.textString,
            secondaryPhone = binding.editTextFax.textString,
            url = binding.editTextWebsite.textString
        )
    }

    override fun showContact(contact: Contact) {
        binding.editTextFirstName.setText(contact.firstName)
        binding.editTextLastName.setText(contact.lastName)
        binding.editTextEmail.setText(contact.email)
        binding.editTextPhone.setText(contact.phone)
    }
}