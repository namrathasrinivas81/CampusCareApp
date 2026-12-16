package com.example.campuscomplaintapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminLoginActivity extends AppCompatActivity {

    EditText etAdminEmail, etAdminPassword;
    Button btnSecureAdminLogin;
    TextView tvAdminBack;

    private static final String ADMIN_EMAIL = "admin@campuscare.com";
    private static final String ADMIN_PASSWORD = "Admin@123";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        etAdminEmail = findViewById(R.id.etAdminEmail);
        etAdminPassword = findViewById(R.id.etAdminPassword);
        btnSecureAdminLogin = findViewById(R.id.btnSecureAdminLogin);
        tvAdminBack = findViewById(R.id.tvAdminBack);

        btnSecureAdminLogin.setOnClickListener(v -> {

            String email = etAdminEmail.getText().toString().trim();
            String password = etAdminPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {

                Toast.makeText(this, "Enter all details",
                        Toast.LENGTH_SHORT).show();

            } else if (email.equals(ADMIN_EMAIL)
                    && password.equals(ADMIN_PASSWORD)) {

                Toast.makeText(this, "Admin Login Successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        AdminLoginActivity.this,
                        AdminDashboardActivity.class
                );

                startActivity(intent);
                finish();

            } else {

                Toast.makeText(this, "Invalid Admin Credentials",
                        Toast.LENGTH_SHORT).show();
            }
        });

        tvAdminBack.setOnClickListener(v -> finish());
    }
}