package com.abdullahs.qrscanifier.app.utils.extension

import android.content.pm.PackageManager
import androidx.fragment.app.Fragment
import com.abdullahs.qrscanifier.app.ui.components.dialogs.ErrorDialogFragment

val Fragment.packageManager: PackageManager get() = requireContext().packageManager // FIXME: Property "packageManager" is never used
fun Fragment.showError(error: Throwable?) {
    val errorDialog = ErrorDialogFragment.newInstance(requireContext(), error)
    errorDialog.show(childFragmentManager, "")
}