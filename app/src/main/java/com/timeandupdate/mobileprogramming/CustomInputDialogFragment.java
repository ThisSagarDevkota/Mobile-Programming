package com.timeandupdate.mobileprogramming;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

/**
 * DialogFragment with custom XML layout content (dialog_custom_input.xml).
 */
public class CustomInputDialogFragment extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View customView = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_custom_input, null);
        EditText etNote = customView.findViewById(R.id.et_dialog_note);

        return new AlertDialog.Builder(requireActivity())
                .setTitle(R.string.dialog_custom_title)
                .setView(customView)
                .setPositiveButton(R.string.dialog_save, (dialog, which) -> {
                    String note = etNote.getText().toString().trim();
                    String message = note.isEmpty()
                            ? getString(R.string.dialog_note_empty)
                            : note;
                    Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.dialog_cancel, (dialog, which) ->
                        dialog.dismiss())
                .create();
    }
}
