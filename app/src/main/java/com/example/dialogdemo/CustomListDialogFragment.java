package com.example.dialogdemo;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CustomListDialogFragment extends DialogFragment {

    private static final String TAG = "CustomListDialogFrag";
    private RecyclerView recyclerView;
    private CustomListAdapter adapter;
    private List<SampleData> sampleDataList;

    public static CustomListDialogFragment newInstance() {
        return new CustomListDialogFragment();
    }

    // Optional: Override onCreateDialog if you want to customize the Dialog container itself
    // before onCreateView is called (e.g., to remove the title bar for a fully custom dialog).
    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        Log.d(TAG, "onCreateDialog: Dialog container created.");
        // Use Case: Request no title bar if your custom layout already includes a title area
        // or if you want a completely custom-shaped dialog.
        // dialog.getWindow().requestFeature(Window.FEATURE_NO_TITLE);
        return dialog;
    }

    // Called to have the fragment instantiate its user interface view.
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Log.d(TAG, "onCreateView: Inflating custom dialog layout.");
        // Use Case: This is the primary method to inflate your custom layout for the dialog.
        return inflater.inflate(R.layout.dialog_custom_list, container, false);
    }

    // Called immediately after onCreateView() has returned, but before any saved state has been restored into the view.
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Log.d(TAG, "onViewCreated: Custom dialog view created, setting up UI.");

        recyclerView = view.findViewById(R.id.custom_list_recycler_view);
        Button closeButton = view.findViewById(R.id.close_button);
        TextView dialogTitle = view.findViewById(R.id.dialog_title);

        //dialogTitle.setText("Items List"); // Example of setting title dynamically

        // Setup RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        sampleDataList = new ArrayList<>();
        // Use Case: Populate data for the RecyclerView. This could come from arguments, ViewModel, or be static.
        for (int i = 1; i <= 20; i++) {
            sampleDataList.add(new SampleData("Sample Item #" + i));
        }
        adapter = new CustomListAdapter(sampleDataList);
        recyclerView.setAdapter(adapter);

        // Use Case: Set up listeners for interactive elements within your custom dialog view.
        closeButton.setOnClickListener(v -> {
            Log.d(TAG, "Close button clicked.");
            dismiss(); // Dismisses the dialog.
        });
    }

    // Called when the fragment's dialog and its view are visible to the user.
    @Override
    public void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: Custom dialog is now visible.");
        // Use Case: Adjust dialog dimensions after it's created and shown.
        // For example, make the dialog take up a certain percentage of the screen width or height.
        Dialog dialog = getDialog();
        if (dialog != null && dialog.getWindow() != null) {
            // Make the dialog wider, for example 90% of screen width
             int width = (int) (getResources().getDisplayMetrics().widthPixels * 0.90);
             int height = ViewGroup.LayoutParams.WRAP_CONTENT; // Or a fixed height or percentage
             dialog.getWindow().setLayout(width, height);

            // If you want the dialog to not have a default title bar provided by the system 
            // (especially if you have your own title in the layout), you can do it in onCreateDialog
            // or ensure your dialog theme handles it.
            // dialog.getWindow().requestFeature(Window.FEATURE_NO_TITLE); // More common in onCreateDialog or via theme
        }
    }

    @Override
    public void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: Custom dialog is no longer visible.");
        // Use Case: Release resources that are tied to the UI visibility if necessary.
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        Log.d(TAG, "onDestroyView: Custom dialog's view is being destroyed.");
        // Use Case: Clean up references to views to prevent memory leaks.
        // If you had ViewBinding: binding = null;
        // Since we are not using view binding here, just nullifying explicit view references isn't strictly necessary
        // as they are part of the view hierarchy being destroyed, but it's good practice for complex views.
        recyclerView = null; 
    }

    // Other lifecycle methods (onAttach, onCreate, onResume, onPause, onDestroy, onDetach, onCancel, onDismiss)
    // would be similar to MyCustomDialogFragment, logging their respective events.
    // Add them with Log.d(TAG, "LifecycleEvent: ...") if you want to trace them for this dialog too.
}
