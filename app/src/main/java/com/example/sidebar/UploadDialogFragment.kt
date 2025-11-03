package com.example.sidebar

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.DialogFragment

class UploadDialogFragment(
    private val onPickFromDevice: () -> Unit,
    private val onTakePhoto: () -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val view: View = requireActivity().layoutInflater.inflate(R.layout.dialog_upload, null)

        val fromDevice = view.findViewById<LinearLayout>(R.id.optionFromDevice)
        val takePhoto = view.findViewById<LinearLayout>(R.id.optionTakePhoto)
        val btnCancel = view.findViewById<TextView>(R.id.btnCancel)

        val dialog = AlertDialog.Builder(requireContext())
            .setView(view)
            .create()

        fromDevice.setOnClickListener {
            onPickFromDevice()
            dialog.dismiss()
        }

        takePhoto.setOnClickListener {
            onTakePhoto()
            dialog.dismiss()
        }

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        return dialog
    }
}