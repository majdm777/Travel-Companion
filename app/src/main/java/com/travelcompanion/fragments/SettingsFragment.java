package com.travelcompanion.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;

import com.travelcompanion.R;
import com.travelcompanion.database.AppDatabase;
import com.travelcompanion.utils.PreferencesManager;

/**
 * SettingsFragment.java - App Settings
 * 
 * CONCEPTS DEMONSTRATED:
 * - SharedPreferences for settings
 * - Switch and Spinner controls
 * - Theme switching
 */
public class SettingsFragment extends Fragment {
    
    private Switch switchNotifications;
    private Spinner spinnerTheme;
    private Spinner spinnerCurrency;
    private View btnClearData;
    
    private PreferencesManager prefs;
    
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = PreferencesManager.getInstance(requireContext());
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                            @Nullable ViewGroup container,
                            @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_settings, container, false);
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        switchNotifications = view.findViewById(R.id.switch_notifications);
        spinnerTheme = view.findViewById(R.id.spinner_theme);
        spinnerCurrency = view.findViewById(R.id.spinner_currency);
        btnClearData = view.findViewById(R.id.btn_clear_data);
        
        setupNotificationSwitch();
        setupThemeSpinner();
        setupCurrencySpinner();
        setupClearData();
    }
    
    private void setupNotificationSwitch() {
        switchNotifications.setChecked(prefs.areNotificationsEnabled());
        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.setNotificationsEnabled(isChecked);
        });
    }
    
    private void setupThemeSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.theme_options,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTheme.setAdapter(adapter);
        
        // Set current selection
        String currentTheme = prefs.getTheme();
        int position = 2; // Default to system
        if ("light".equals(currentTheme)) position = 0;
        else if ("dark".equals(currentTheme)) position = 1;
        spinnerTheme.setSelection(position);
        
        spinnerTheme.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int pos, long id) {
                String theme="light";
                int nightMode  = AppCompatDelegate.MODE_NIGHT_NO;
//                switch (pos) {
//                    case 0:
//                        theme = "light";
//                        nightMode = AppCompatDelegate.MODE_NIGHT_NO;
//                        break;
//                    case 1:
//                        theme = "dark";
//                        nightMode = AppCompatDelegate.MODE_NIGHT_YES;
//                        break;
//                    default:
//                        theme = "system";
//                        nightMode = AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM;
//                        break;
//                }
                prefs.setTheme(theme);
                AppCompatDelegate.setDefaultNightMode(nightMode);
            }
            
            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }
    
    private void setupCurrencySpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.currency_options,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCurrency.setAdapter(adapter);
        
        // Set current selection based on saved currency
        String currentCurrency = prefs.getCurrency();
        String[] currencies = {"USD", "EUR", "GBP", "JPY", "CAD", "AUD"};
        for (int i = 0; i < currencies.length; i++) {
            if (currencies[i].equals(currentCurrency)) {
                spinnerCurrency.setSelection(i);
                break;
            }
        }
        
        spinnerCurrency.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int pos, long id) {
                String[] currencies = {"USD", "EUR", "GBP", "JPY", "CAD", "AUD"};
                if (pos < currencies.length) {
                    prefs.setCurrency(currencies[pos]);
                }
            }
            
            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }
    
    private void setupClearData() {
        btnClearData.setOnClickListener(v -> {
            new AlertDialog.Builder(requireContext())
                    .setTitle(R.string.clear_data)
                    .setMessage(R.string.clear_data_warning)
                    .setPositiveButton(R.string.yes_delete, (dialog, which) -> {
                        AppDatabase database = AppDatabase.getInstance(requireContext());
                        database.clearAllData();
                        Toast.makeText(requireContext(), R.string.data_cleared, Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton(R.string.cancel, null)
                    .show();
        });
    }
}
