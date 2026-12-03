package com.timeandupdate.mobileprogramming;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

/**
 * Standard AlertDialog wrapped in a DialogFragment so it survives configuration changes.
 */
public class ConfirmExitDialogFragment extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        return new AlertDialog.Builder(requireActivity())
                .setTitle(R.string.dialog_exit_title)
                .setMessage(R.string.dialog_exit_message)
                .setPositiveButton(R.string.dialog_exit_confirm, (dialog, which) ->
                        requireActivity().finish())
                .setNegativeButton(R.string.dialog_cancel, (dialog, which) ->
                        dialog.dismiss())
                .create();
    }
}
