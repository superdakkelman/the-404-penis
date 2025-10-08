package com.example.sidebar

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import androidx.fragment.app.DialogFragment

class LogoutDialogFragment(private val onConfirm: () -> Unit) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        // Inflate your custom layout for the dialog
        val view = requireActivity().layoutInflater.inflate(R.layout.dialog_logout, null)

        // Initialize buttons from the layout
        val confirmButton = view.findViewById<Button>(R.id.btnConfirm)
        val cancelButton = view.findViewById<Button>(R.id.btnCancel)

        // Build the dialog
        val dialog = AlertDialog.Builder(requireContext())
            .setView(view)
            .create()

        // Set what happens when user clicks "Yes"
        confirmButton.setOnClickListener {
            onConfirm()
            dialog.dismiss()
        }

        // Set what happens when user clicks "Cancel"
        cancelButton.setOnClickListener {
            dialog.dismiss()
        }

        return dialog
    }
}
