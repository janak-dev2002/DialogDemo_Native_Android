package com.example.dialogdemo;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import java.util.ArrayList;
import java.util.List;

public class PersistentMultiChoiceDialogFragment extends DialogFragment {

    private static final String TAG = "PersistentMultiChoice";
    private final String[] items = {"Option Alpha", "Option Beta", "Option Gamma", "Option Delta"};
    private boolean[] checkedItems;
    private static final String KEY_CHECKED_ITEMS = "checkedItems";

    public static PersistentMultiChoiceDialogFragment newInstance() {
        return new PersistentMultiChoiceDialogFragment();
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            checkedItems = savedInstanceState.getBooleanArray(KEY_CHECKED_ITEMS);
            Log.d(TAG, "onCreate: Restored checkedItems.");
        } else {
            checkedItems = new boolean[items.length]; // Initialize if no saved state
            // Optionally, set some defaults e.g. checkedItems[0] = true;
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onCreateDialog: Creating persistent multi-choice dialog.");

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle("Select Multiple (Persistent)")
                .setMultiChoiceItems(items, checkedItems, (dialog, which, isChecked) -> {
                    // 'which' is the index of the item, 'isChecked' is its new state
                    checkedItems[which] = isChecked;
                    String currentItem = items[which];
                    Log.d(TAG, "Item " + currentItem + " at index " + which + (isChecked ? " checked" : " unchecked"));
                    // The dialog does not dismiss automatically.
                })
                .setPositiveButton("Confirm", (dialog, which) -> {
                    List<String> selectedItemsList = new ArrayList<>();
                    for (int i = 0; i < checkedItems.length; i++) {
                        if (checkedItems[i]) {
                            selectedItemsList.add(items[i]);
                        }
                    }
                    Log.d(TAG, "Confirm clicked. Selected items: " + selectedItemsList.toString());
                    Toast.makeText(getContext(), "You confirmed: " + selectedItemsList.toString(), Toast.LENGTH_LONG).show();
                    dismiss();
                })
                .setNegativeButton("Dismiss", (dialog, which) -> {
                    Log.d(TAG, "Dismiss clicked.");
                    dismiss();
                });

        return builder.create();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBooleanArray(KEY_CHECKED_ITEMS, checkedItems);
        Log.d(TAG, "onSaveInstanceState: Saved checkedItems.");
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
