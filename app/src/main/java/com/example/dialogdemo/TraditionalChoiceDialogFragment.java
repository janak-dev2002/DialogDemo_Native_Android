package com.example.dialogdemo;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class TraditionalChoiceDialogFragment extends DialogFragment {

    private static final String TAG = "TraditionalChoice";
    private final String[] items = {"Option 1", "Option 2", "Option 3", "Option 4"};

    public static TraditionalChoiceDialogFragment newInstance() {
        return new TraditionalChoiceDialogFragment();
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onCreateDialog: Creating traditional choice dialog.");

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle("Choose an Option")
                .setItems(items, (dialog, which) -> {
                    // 'which' is the index of the selected item
                    String selectedItem = items[which];
                    Log.d(TAG, "Selected item: " + selectedItem + " at index " + which);
                    Toast.makeText(getContext(), "You selected: " + selectedItem, Toast.LENGTH_SHORT).show();
                    // Dialog dismisses automatically when an item is clicked for .setItems()
                });

        // No explicit positive/negative buttons needed usually, as selection itself is the action.
        // If you add them, clicking an item will still dismiss the dialog before button click can be processed.

        return builder.create();
    }

    @Override
    public void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    public void onDismiss(@NonNull android.content.DialogInterface dialog) {
        super.onDismiss(dialog);
        Log.d(TAG, "onDismiss");
    }
}
