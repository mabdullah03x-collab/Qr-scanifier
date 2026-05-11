package com.abdullahs.qrscanifier.app.ui.screens.create

import androidx.fragment.app.Fragment
import com.abdullahs.qrscanifier.app.model.Contact
import com.abdullahs.qrscanifier.app.model.schema.Other
import com.abdullahs.qrscanifier.app.model.schema.Schema
import com.abdullahs.qrscanifier.app.utils.extension.unsafeLazy

abstract class BaseCreateBarcodeFragment : Fragment() {
    val parentActivity by unsafeLazy { requireActivity() as CreateBarcodeActivity }
    open val latitude: Double? = null
    open val longitude: Double? = null
    open fun getBarcodeSchema(): Schema = Other("")
    open fun showPhone(phone: String) {}
    open fun showContact(contact: Contact) {}
    open fun showLocation(latitude: Double?, longitude: Double?) {}
}