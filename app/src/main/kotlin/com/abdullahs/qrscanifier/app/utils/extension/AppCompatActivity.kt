package com.abdullahs.qrscanifier.app.utils.extension

import androidx.appcompat.app.AppCompatActivity
import com.abdullahs.qrscanifier.app.ui.components.dialogs.ErrorDialogFragment

fun AppCompatActivity.showError(error: Throwable?) {
    val errorDialog = ErrorDialogFragment.newInstance(this, error)
    errorDialog.show(supportFragmentManager, "")
}