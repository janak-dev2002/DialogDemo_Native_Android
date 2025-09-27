package com.example.dialogdemo;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class MyCustomDialogFragment extends DialogFragment {

    private static final String TAG = "MyCustomDialogFragment";

    // Factory method to create a new instance of this fragment using the provided parameters.
    public static MyCustomDialogFragment newInstance(String title) {
        MyCustomDialogFragment frag = new MyCustomDialogFragment();
        Bundle args = new Bundle();
        args.putString("title", title);
        frag.setArguments(args);
        return frag;
    }

    // Called when the fragment is first attached to its context (Activity).
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        Log.d(TAG, "onAttach: Fragment attached to context (Activity).");
        // Use Case: Obtain a reference to the hosting Activity if you need to communicate with it,
        // for example, by casting the context to an interface type that the Activity implements.
        // if (context instanceof OnDialogInteractionListener) {
        //     mListener = (OnDialogInteractionListener) context;
        // } else {
        //     throw new RuntimeException(context.toString() + " must implement OnDialogInteractionListener");
        // }
    }

    // Called to do initial creation of the fragment.
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate: Fragment instance created.");
        // Use Case: Initialize non-view related members, retrieve arguments passed via newInstance().
        // If savedInstanceState is not null, fragment is being re-created from a previous state.
        if (getArguments() != null) {
            String title = getArguments().getString("title", "Default Title");
            Log.d(TAG, "onCreate: Title from arguments: " + title);
        }
        // Use Case: Set setRetainInstance(true) if you want this fragment instance to be retained
        // across Activity re-creation (e.g., on configuration change). Handle with care for DialogFragments.
        // setRetainInstance(true); // Often not needed or desired for simple dialogs that reconstruct easily.
    }

    // This is the core method for DialogFragment where you create your Dialog.
    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onCreateDialog: Creating the Dialog object.");
        // Use Case: Construct and return the Dialog. This can be an AlertDialog, DatePickerDialog,
        // TimePickerDialog, or a custom Dialog subclass.
        // Arguments passed via newInstance() are available here to customize the dialog.
        String title = getArguments() != null ? getArguments().getString("title") : "Sample Dialog";

        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(getActivity());
        alertDialogBuilder.setTitle(title);
        alertDialogBuilder.setMessage("This is the body of the dialog constructed in onCreateDialog.");
        alertDialogBuilder.setPositiveButton("OK", (dialog, which) -> {
            Log.d(TAG, "onCreateDialog: Positive button clicked.");
            // Use Case: Handle positive action, e.g., save data, proceed with an operation.
            // Often followed by dismiss() to close the dialog.
            dismiss();
        });
        alertDialogBuilder.setNegativeButton("Cancel", (dialog, which) -> {
            Log.d(TAG, "onCreateDialog: Negative button clicked.");
            // Use Case: Handle negative action or cancellation.
            // Often followed by dismiss() or onCancel() will be called if cancelable.
            dismiss();
        });
        // This creates the AlertDialog instance.
        return alertDialogBuilder.create();
        // Note: If you override onCreateView to provide a custom layout, you might not override this method,
        // or return a basic Dialog that will host the custom view.
    }

    // Called to have the fragment instantiate its user interface view.
    // Optional for DialogFragment if using onCreateDialog for standard dialogs.
    // If you return a View from here, it will be displayed in a default Dialog provided by the system.
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onCreateView: Creating and returning the fragment's view (if custom).");
        // Use Case: Inflate a custom XML layout for your dialog's content if not using AlertDialog.Builder directly.
        // If you use this, you might not implement onCreateDialog(), or onCreateDialog() would return a simple Dialog.
        // Example: return inflater.inflate(R.layout.custom_dialog_layout, container, false);
        // For this demo, since we use AlertDialog in onCreateDialog, we let the base class handle this.
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    // Called immediately after onCreateView() has returned, but before any saved state has been restored into the view.
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.d(TAG, "onViewCreated: Fragment's view has been created.");
        // Use Case: Initialize views if you inflated a custom layout in onCreateView.
        // E.g., setup RecyclerView, listeners for buttons inside your custom layout.
        // Button customButton = view.findViewById(R.id.my_custom_button);
        // customButton.setOnClickListener(v -> { /* ... */ });
    }

    // Called when the fragment's dialog and its view are visible to the user.
    @Override
    public void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: Dialog is now visible.");
        // Use Case: Start animations, register listeners that need the UI to be visible.
        // For Dialogs, you might adjust window properties here if needed, though often done in onCreateDialog.
        // if (getDialog() != null && getDialog().getWindow() != null) {
        //     getDialog().getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        // }
    }

    // Called when the fragment is visible and actively interacting with the user (dialog has focus).
    @Override
    public void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: Dialog is in the foreground and has focus.");
        // Use Case: Refresh data in the dialog if it might have changed while paused.
        // Resume tasks that were paused in onPause().
    }

    // Called when the system is about to pause the fragment (e.g., another dialog/activity comes to front).
    @Override
    public void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: Dialog is losing focus or being paused.");
        // Use Case: Release resources that should not be held while not interacting (e.g., stop animations, release camera).
        // Save any persistent state.
    }

    // Called when the fragment is no longer visible to the user.
    @Override
    public void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: Dialog is no longer visible.");
        // Use Case: Perform more significant resource cleanup than in onPause().
        // Unregister listeners registered in onStart().
    }

    // Called when the view previously created by onCreateView() has been detached from the fragment.
    // The dialog's view hierarchy is being destroyed.
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        Log.d(TAG, "onDestroyView: Dialog's view is being destroyed.");
        // Use Case: Crucial for cleaning up any references to views to prevent memory leaks,
        // especially if you inflated a custom layout in onCreateView and used ViewBinding or findViewById.
        // E.g., if you have a ViewBinding instance: binding = null;
        // This is called when the dialog is dismissed and its view is torn down.
        // If getDialog() is not null and setRetainInstance(true) has been called, the DialogFragment instance
        // itself is not destroyed, but its view is.
        Dialog dialog = getDialog();
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null); // Prevents issues with retained DialogFragments
        }
    }

    // Called to do final cleanup of the fragment's state.
    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: Fragment instance is being destroyed.");
        // Use Case: Release any remaining resources that were initialized in onCreate().
        // Clean up background threads or other long-running operations.
    }

    // Called when the fragment is being disassociated from its hosting activity.
    @Override
    public void onDetach() {
        super.onDetach();
        Log.d(TAG, "onDetach: Fragment detached from context (Activity).");
        // Use Case: Nullify references to the activity or listeners to prevent memory leaks.
        // mListener = null;
    }

    // This method is called when the dialog is canceled.
    @Override
    public void onCancel(@NonNull android.content.DialogInterface dialog) {
        super.onCancel(dialog);
        Log.d(TAG, "onCancel: Dialog was canceled (e.g., back button or tap outside).");
        // Use Case: Handle specific actions when the user explicitly cancels the dialog
        // without choosing an option (e.g., log cancellation event, revert temporary state).
        // This is called before onDismiss() if the dialog is canceled.
    }

    // This method is called when the dialog is dismissed, regardless of the reason.
    @Override
    public void onDismiss(@NonNull android.content.DialogInterface dialog) {
        super.onDismiss(dialog);
        Log.d(TAG, "onDismiss: Dialog was dismissed.");
        // Use Case: Perform cleanup or notify the host that the dialog is closed.
        // This is the final callback after the dialog is gone.
        // If you need to pass data back to the activity, this is a common place to trigger a callback.
        // if (mListener != null) {
        //     mListener.onDialogDismissed();
        // }
    }

    // Example of an interface to communicate back to the host Activity (not used in current setup)
    // public interface OnDialogInteractionListener {
    //     void onDialogPositiveClick(DialogFragment dialog);
    //     void onDialogNegativeClick(DialogFragment dialog);
    //     void onDialogDismissed();
    // }
    // private OnDialogInteractionListener mListener;
}
