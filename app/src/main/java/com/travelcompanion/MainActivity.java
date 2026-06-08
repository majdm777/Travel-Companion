package com.travelcompanion;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.travelcompanion.fragments.AboutFragment;
import com.travelcompanion.fragments.HomeFragment;
import com.travelcompanion.fragments.SettingsFragment;
import com.travelcompanion.fragments.TripsFragment;
import com.travelcompanion.utils.PreferencesManager;

/**
 * MainActivity.java - Main Entry Point with Navigation Drawer
 * 
 * CONCEPTS DEMONSTRATED:
 * - Navigation Drawer (DrawerLayout + NavigationView)
 * - Toolbar/App Bar
 * - Fragment transactions
 * - FloatingActionButton
 * - Activity lifecycle
 * 
 * This activity hosts the navigation drawer and manages fragment navigation
 * for the main sections of the app.
 */
public class MainActivity extends AppCompatActivity 
        implements NavigationView.OnNavigationItemSelectedListener {
    
    // UI Components
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;
    private FloatingActionButton fabAddTrip;
    
    // State
    private int currentFragmentId = R.id.nav_home;
    private static final String KEY_CURRENT_FRAGMENT = "current_fragment";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Initialize UI components
        initializeViews();
        setupToolbar();
        setupNavigationDrawer();
        setupFab();
        
        // Restore state or show default fragment
        if (savedInstanceState != null) {
            currentFragmentId = savedInstanceState.getInt(KEY_CURRENT_FRAGMENT, R.id.nav_home);
        }
        
        // Load initial fragment
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment(), getString(R.string.nav_home));
            navigationView.setCheckedItem(R.id.nav_home);
        }
        
        // Update navigation header with user info
        updateNavigationHeader();
    }
    private void initializeViews() {
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        toolbar = findViewById(R.id.toolbar);
        fabAddTrip = findViewById(R.id.fab_add_trip);
    }
    private void setupToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeButtonEnabled(true);
        }
    }
    private void setupNavigationDrawer() {
        // Setup drawer toggle (hamburger icon)
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        
        // Set navigation item listener
        navigationView.setNavigationItemSelectedListener(this);
    }
    private void setupFab() {
        fabAddTrip.setOnClickListener(v -> {
            // Navigate to AddEditTripActivity
            Intent intent = new Intent(MainActivity.this, AddEditTripActivity.class);
            startActivity(intent);
        });
    }
    private void updateNavigationHeader() {
        View headerView = navigationView.getHeaderView(0);
        if (headerView != null) {
            TextView tvUserName = headerView.findViewById(R.id.tv_nav_header_name);
            TextView tvSubtitle = headerView.findViewById(R.id.tv_nav_header_subtitle);
            
            PreferencesManager prefs = PreferencesManager.getInstance(this);
            String userName = prefs.getUserName();
            
            if (tvUserName != null) {
                tvUserName.setText(userName.isEmpty() ? 
                        getString(R.string.nav_header_title) : userName);
            }
            if (tvSubtitle != null) {
                tvSubtitle.setText(R.string.nav_header_subtitle);
            }
        }
    }
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        Fragment fragment = null;
        String title = "";
        
        if (itemId == R.id.nav_home) {
            fragment = new HomeFragment();
            title = getString(R.string.nav_home);
            fabAddTrip.show();
        } else if (itemId == R.id.nav_my_trips) {
            fragment = new TripsFragment();
            title = getString(R.string.nav_my_trips);
            fabAddTrip.show();
        } else if (itemId == R.id.nav_settings) {
            fragment = new SettingsFragment();
            title = getString(R.string.nav_settings);
            fabAddTrip.hide();
        } else if (itemId == R.id.nav_about) {
            fragment = new AboutFragment();
            title = getString(R.string.nav_about);
            fabAddTrip.hide();
        }
        
        if (fragment != null) {
            currentFragmentId = itemId;
            loadFragment(fragment, title);
        }
        
        // Close the drawer
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
    private void loadFragment(Fragment fragment, String title) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.commit();
        
        // Update toolbar title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(title);
        }
    }
    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else if (currentFragmentId != R.id.nav_home) {
            // Navigate back to home
            navigationView.setCheckedItem(R.id.nav_home);
            onNavigationItemSelected(navigationView.getMenu().findItem(R.id.nav_home));
        } else {
            super.onBackPressed();
        }
    }
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_CURRENT_FRAGMENT, currentFragmentId);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh the current fragment if needed
        // The fragment will handle its own data refresh
    }
}
