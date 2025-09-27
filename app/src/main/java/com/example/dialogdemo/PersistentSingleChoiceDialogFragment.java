package com.example.dialogdemo;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class PersistentSingleChoiceDialogFragment extends DialogFragment {

    private static final String TAG = "PersistentSingleChoice";
    private final String[] items = {"Choice A", "Choice B", "Choice C", "Choice D"};
    private int currentChoice = 0; // Default to the first item
    private static final String KEY_CURRENT_CHOICE = "currentChoice";

    // 1. Define the interface that the host activity will implement
    public interface OnChoiceMadeListener {
        void onChoiceMade(String choice);
        void onDialogNegativeClick(DialogFragment dialog);
    }

    private OnChoiceMadeListener listener;

    public static PersistentSingleChoiceDialogFragment newInstance() {
        return new PersistentSingleChoiceDialogFragment();
    }

    // 2. Override onAttach to get a reference to the listener
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listener = (OnChoiceMadeListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement OnChoiceMadeListener");
        }
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            currentChoice = savedInstanceState.getInt(KEY_CURRENT_CHOICE, 0);
            Log.d(TAG, "onCreate: Restored currentChoice: " + currentChoice);
        }
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onCreateDialog: Creating persistent single choice dialog. Current choice: " + currentChoice);

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle("Select One (Persistent)")
                .setSingleChoiceItems(items, currentChoice, (dialog, which) -> {
                    currentChoice = which;
                    Log.d(TAG, "Item selected: " + items[which] + " at index " + which);
                })
                .setPositiveButton("OK", (dialog, which) -> {
                    String selectedItem = items[currentChoice];
                    Log.d(TAG, "OK clicked. Final selected item: " + selectedItem);
                    
                    // 3. Call the listener method to pass back the choice
                    if (listener != null) {
                        listener.onChoiceMade(selectedItem);
                    }
                    // Toast.makeText(getContext(), "You chose: " + selectedItem, Toast.LENGTH_SHORT).show(); // Optionally keep or remove
                    dismiss();
                })
                .setNegativeButton("Cancel", (dialog, which) -> {
                    Log.d(TAG, "Cancel clicked.");
                    if (listener != null) {
                        listener.onDialogNegativeClick(PersistentSingleChoiceDialogFragment.this);
                    }
                    dismiss();
                });

        return builder.create();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_CURRENT_CHOICE, currentChoice);
        Log.d(TAG, "onSaveInstanceState: Saved currentChoice: " + currentChoice);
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

    @Override
    public void onDetach() {
        super.onDetach();
        // 4. Clean up the listener reference
        listener = null;
        Log.d(TAG, "onDetach: Listener nulled.");
    }
}
