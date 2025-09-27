package com.example.dialogdemo;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;

// 1. Implement the interface
public class MainActivity extends AppCompatActivity implements PersistentSingleChoiceDialogFragment.OnChoiceMadeListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); 

        Button showStandardDialogButton = findViewById(R.id.showDialogButton);
        showStandardDialogButton.setOnClickListener(v -> {
            MyCustomDialogFragment dialogFragment = MyCustomDialogFragment.newInstance("My Dialog Title From XML");
            dialogFragment.show(getSupportFragmentManager(), "my_custom_dialog");
        });

        Button showCustomListDialogButton = findViewById(R.id.showCustomListDialogButton);
        showCustomListDialogButton.setOnClickListener(v -> {
            CustomListDialogFragment customListDialogFragment = CustomListDialogFragment.newInstance();
            customListDialogFragment.show(getSupportFragmentManager(), "custom_list_dialog");
        });

        Button showTraditionalListDialogButton = findViewById(R.id.showTraditionalListDialogButton);
        showTraditionalListDialogButton.setOnClickListener(v -> {
            TraditionalChoiceDialogFragment traditionalChoiceDialogFragment = TraditionalChoiceDialogFragment.newInstance();
            traditionalChoiceDialogFragment.show(getSupportFragmentManager(), "traditional_choice_dialog");
        });

        Button showSingleChoiceDialogButton = findViewById(R.id.showSingleChoiceDialogButton);
        showSingleChoiceDialogButton.setOnClickListener(v -> {
            PersistentSingleChoiceDialogFragment singleChoiceDialogFragment = PersistentSingleChoiceDialogFragment.newInstance();
            // Note: The DialogFragment will automatically attach this Activity as a listener 
            // because the Activity implements the OnChoiceMadeListener interface.
            singleChoiceDialogFragment.show(getSupportFragmentManager(), "single_choice_dialog");
        });

        Button showMultiChoiceDialogButton = findViewById(R.id.showMultiChoiceDialogButton);
        showMultiChoiceDialogButton.setOnClickListener(v -> {
            PersistentMultiChoiceDialogFragment multiChoiceDialogFragment = PersistentMultiChoiceDialogFragment.newInstance();
            multiChoiceDialogFragment.show(getSupportFragmentManager(), "multi_choice_dialog");
        });
    }

    // 2. Implement the interface method
    @Override
    public void onChoiceMade(String choice) {
        // This method will be called when a choice is made in PersistentSingleChoiceDialogFragment
        Toast.makeText(this, "Choice received in Activity: " + choice, Toast.LENGTH_LONG).show();
        Log.d("MainActivity", "Choice received in Activity: " + choice);
        // You can now use this 'choice' string for any purpose in your Activity.
    }

    @Override
    public void onDialogNegativeClick(DialogFragment dialog) {
        Toast.makeText(this, "Dialog cancelled, Toast from Activity", Toast.LENGTH_LONG).show();
    }
}
