package com.example.campuscomplaintapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class DashboardActivity extends AppCompatActivity {

    Button btnSubmitComplaint, btnMyComplaints,
            btnTrackComplaint, btnContactAdmin, btnLogout;

    Switch switchDarkMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        SharedPreferences prefs = getSharedPreferences("CampusCare", MODE_PRIVATE);
        boolean isDark = prefs.getBoolean("dark_mode", false);

        AppCompatDelegate.setDefaultNightMode(
                isDark ? AppCompatDelegate.MODE_NIGHT_YES
                        : AppCompatDelegate.MODE_NIGHT_NO
        );

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnSubmitComplaint = findViewById(R.id.btnSubmitComplaint);
        btnMyComplaints = findViewById(R.id.btnMyComplaints);
        btnTrackComplaint = findViewById(R.id.btnTrackComplaint);
        btnContactAdmin = findViewById(R.id.btnContactAdmin);
        btnLogout = findViewById(R.id.btnLogout);

        switchDarkMode = findViewById(R.id.switchDarkMode);
        switchDarkMode.setChecked(isDark);

        switchDarkMode.setOnCheckedChangeListener((buttonView, checked) -> {
            prefs.edit().putBoolean("dark_mode", checked).apply();

            AppCompatDelegate.setDefaultNightMode(
                    checked ? AppCompatDelegate.MODE_NIGHT_YES
                            : AppCompatDelegate.MODE_NIGHT_NO
            );
        });

        btnSubmitComplaint.setOnClickListener(v ->
                startActivity(new Intent(this, SubmitComplaintActivity.class)));

        btnMyComplaints.setOnClickListener(v ->
                startActivity(new Intent(this, MyComplaintsActivity.class)));

        btnTrackComplaint.setOnClickListener(v ->
                startActivity(new Intent(this, TrackComplaintActivity.class)));

        btnContactAdmin.setOnClickListener(v ->
                startActivity(new Intent(this, ContactAdminActivity.class)));

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}