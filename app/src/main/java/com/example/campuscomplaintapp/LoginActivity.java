package com.example.campuscomplaintapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnLogin, btnAdminLogin;
    TextView tvRegister, tvForgotPassword;

    DatabaseHelper databaseHelper;
    boolean passwordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        databaseHelper = new DatabaseHelper(this);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnAdminLogin = findViewById(R.id.btnAdminLogin);
        tvRegister = findViewById(R.id.tvRegister);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);

        // Show / Hide Password
        etPassword.setOnTouchListener((view, event) -> {

            if (event.getAction() == MotionEvent.ACTION_UP) {

                if (event.getX() >= etPassword.getWidth()
                        - etPassword.getPaddingEnd()
                        - 60) {

                    if (passwordVisible) {
                        etPassword.setTransformationMethod(
                                PasswordTransformationMethod.getInstance());
                        passwordVisible = false;
                    } else {
                        etPassword.setTransformationMethod(
                                HideReturnsTransformationMethod.getInstance());
                        passwordVisible = true;
                    }

                    etPassword.setSelection(etPassword.getText().length());
                    return true;
                }
            }

            return false;
        });

        // Login Button
        btnLogin.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this,
                        "Please enter all details",
                        Toast.LENGTH_SHORT).show();

            } else if (databaseHelper.checkUser(email, password)) {

                getSharedPreferences("CampusCare", MODE_PRIVATE)
                        .edit()
                        .putString("email", email)
                        .apply();

                Toast.makeText(this,
                        "Login Successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, DashboardActivity.class);
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(this,
                        "Invalid Email or Password",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Register
        tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(this, RegisterActivity.class);
            startActivity(intent);
        });

        // Forgot Password
        tvForgotPassword.setOnClickListener(v -> {
            Intent intent = new Intent(this, ForgotPasswordActivity.class);
            startActivity(intent);
        });

        // Admin Login
        btnAdminLogin.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, AdminLoginActivity.class);
            startActivity(intent);
        });

    }
}