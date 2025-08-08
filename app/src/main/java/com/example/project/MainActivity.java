package com.example.project;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.DatePicker;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.project.DateCalculatorModel;
import com.example.project.R;
import com.google.android.material.snackbar.Snackbar;
import com.example.project.databinding.ActivityMainBinding;
import android.widget.TextView;
import android.widget.Button;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private TextView selectedDateText;
    private TextView resultText;
    private Button selectDateButton;
    private DateCalculatorModel model;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        // Initialize Model (MVC Pattern)
        model = new DateCalculatorModel();
        
        // Initialize views from included layout
        selectedDateText = findViewById(R.id.selectedDateText);
        resultText = findViewById(R.id.resultText);
        selectDateButton = findViewById(R.id.selectDateButton);

        // Restore state if available
        if (savedInstanceState != null) {
            String dateString = savedInstanceState.getString("selectedDateString", "");
            long daysDiff = savedInstanceState.getLong("daysDifference", 0);
            boolean autoSave = savedInstanceState.getBoolean("autoSaveEnabled", false);
            model.restoreState(dateString, daysDiff, autoSave);
            updateUI();
        }

        selectDateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (model.hasSelectedDate()) {
                    Snackbar.make(view, "Date calculation refreshed!", Snackbar.LENGTH_LONG)
                            .setAnchorView(R.id.fab)
                            .setAction("Clear", new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    model.clearSelection();
                                    updateUI();
                                }
                            }).show();
                } else {
                    Snackbar.make(view, "Select a date first", Snackbar.LENGTH_LONG)
                            .setAnchorView(R.id.fab).show();
                }
            }
        });
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        model.setSelectedDate(year, month, dayOfMonth);
                        updateUI();
                    }
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        
        datePickerDialog.show();
    }

    private void updateUI() {
        selectedDateText.setText(model.getSelectedDateString());
        resultText.setText(model.getResultText());
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        DateCalculatorModel.SavedState savedState = model.getSavedState();
        outState.putBoolean("autoSaveEnabled", savedState.autoSaveEnabled);
        outState.putString("selectedDateString", savedState.selectedDateString);
        outState.putLong("daysDifference", savedState.daysDifference);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            showSettingsDialog();
            return true;
        } else if (id == R.id.action_about) {
            showAboutDialog();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void showSettingsDialog() {
        // Create a simple settings dialog with checkable options
        boolean[] checkedItems = {model.isAutoSaveEnabled()};
        String[] settingsOptions = {"Auto-Save preferences"};
        
        new AlertDialog.Builder(this)
                .setTitle("Settings")
                .setMultiChoiceItems(settingsOptions, checkedItems, 
                    new DialogInterface.OnMultiChoiceClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which, boolean isChecked) {
                            if (which == 0) { // Auto-Save setting
                                model.setAutoSaveEnabled(isChecked);
                                String message = isChecked ? "Auto-Save enabled" : "Auto-Save disabled";
                                Snackbar.make(binding.getRoot(), message, Snackbar.LENGTH_SHORT).show();
                            }
                        }
                    })
                .setPositiveButton("OK", null)
                .setNeutralButton("App Info & Tips", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Launch SecondActivity for app information and tips
                        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                        startActivity(intent);
                    }
                })
                .show();
    }

    private void showAboutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("About Days Until")
                .setMessage("A simple app to calculate days until a target date.\n\nVersion 1.0\nBuilt with Android SDK")
                .setPositiveButton("OK", null)
                .show();
    }
}