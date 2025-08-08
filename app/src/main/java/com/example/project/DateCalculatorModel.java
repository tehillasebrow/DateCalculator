package com.example.project;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/**
 * Model class for Date Calculator (MVC Pattern)
 * Handles all business logic and data management
 */
public class DateCalculatorModel {
    
    private Calendar selectedCalendar;
    private String selectedDateString = "";
    private long daysDifference = 0;
    private boolean autoSaveEnabled = false;
    
    // Date format for display
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
    
    public DateCalculatorModel() {
        // Initialize with default values
    }
    
    /**
     * Set the selected date and calculate difference
     */
    public void setSelectedDate(int year, int month, int dayOfMonth) {
        selectedCalendar = Calendar.getInstance();
        selectedCalendar.set(year, month, dayOfMonth);
        selectedDateString = DATE_FORMAT.format(selectedCalendar.getTime());
        calculateDaysDifference();
    }
    
    /**
     * Calculate days difference between selected date and today
     */
    private void calculateDaysDifference() {
        if (selectedCalendar != null) {
            Calendar today = Calendar.getInstance();
            today.set(Calendar.HOUR_OF_DAY, 0);
            today.set(Calendar.MINUTE, 0);
            today.set(Calendar.SECOND, 0);
            today.set(Calendar.MILLISECOND, 0);
            
            selectedCalendar.set(Calendar.HOUR_OF_DAY, 0);
            selectedCalendar.set(Calendar.MINUTE, 0);
            selectedCalendar.set(Calendar.SECOND, 0);
            selectedCalendar.set(Calendar.MILLISECOND, 0);
            
            long diffInMillis = selectedCalendar.getTimeInMillis() - today.getTimeInMillis();
            daysDifference = TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS);
        }
    }
    
    /**
     * Get formatted result text
     */
    public String getResultText() {
        if (selectedCalendar == null) {
            return "";
        }
        
        if (daysDifference > 0) {
            return daysDifference + " days to go!";
        } else if (daysDifference == 0) {
            return "Today!";
        } else {
            return Math.abs(daysDifference) + " days ago";
        }
    }
    
    /**
     * Clear all selected data
     */
    public void clearSelection() {
        selectedCalendar = null;
        selectedDateString = "";
        daysDifference = 0;
    }
    
    /**
     * Check if a date is selected
     */
    public boolean hasSelectedDate() {
        return selectedCalendar != null;
    }
    
    // Getters and Setters
    public String getSelectedDateString() {
        return selectedDateString.isEmpty() ? "No date selected" : selectedDateString;
    }
    
    public long getDaysDifference() {
        return daysDifference;
    }
    
    public boolean isAutoSaveEnabled() {
        return autoSaveEnabled;
    }
    
    public void setAutoSaveEnabled(boolean enabled) {
        this.autoSaveEnabled = enabled;
    }
    
    public Calendar getSelectedCalendar() {
        return selectedCalendar;
    }
    
    /**
     * Restore state from saved data
     */
    public void restoreState(String dateString, long daysDiff, boolean autoSave) {
        this.selectedDateString = dateString != null ? dateString : "";
        this.daysDifference = daysDiff;
        this.autoSaveEnabled = autoSave;
        
        // Reconstruct calendar if we have a valid date string
        if (!selectedDateString.isEmpty() && !selectedDateString.equals("No date selected")) {
            // Note: In a real app, you'd want to store the actual date values
            // For simplicity, we'll just restore the display values
            calculateDaysDifference();
        }
    }
    
    /**
     * Get state data for saving
     */
    public SavedState getSavedState() {
        return new SavedState(selectedDateString, daysDifference, autoSaveEnabled);
    }
    
    /**
     * Inner class to hold saved state data
     */
    public static class SavedState {
        public final String selectedDateString;
        public final long daysDifference;
        public final boolean autoSaveEnabled;
        
        public SavedState(String dateString, long daysDiff, boolean autoSave) {
            this.selectedDateString = dateString;
            this.daysDifference = daysDiff;
            this.autoSaveEnabled = autoSave;
        }
    }
}