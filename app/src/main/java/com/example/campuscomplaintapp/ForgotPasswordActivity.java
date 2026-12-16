package com.example.campuscomplaintapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText etForgotEmail, etNewPassword, etConfirmPassword;
    Button btnResetPassword;
    TextView tvBack;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        databaseHelper = new DatabaseHelper(this);

        etForgotEmail = findViewById(R.id.etForgotEmail);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnResetPassword = findViewById(R.id.btnResetPassword);
        tvBack = findViewById(R.id.tvBack);

        btnResetPassword.setOnClickListener(v -> {

            String email = etForgotEmail.getText().toString().trim();
            String newPassword = etNewPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (email.isEmpty() || newPassword.isEmpty()
                    || confirmPassword.isEmpty()) {

                Toast.makeText(this, "Please fill all details",
                        Toast.LENGTH_SHORT).show();

            } else if (!newPassword.equals(confirmPassword)) {

                Toast.makeText(this, "Passwords do not match",
                        Toast.LENGTH_SHORT).show();

            } else if (newPassword.length() < 6) {

                Toast.makeText(this, "Password must be at least 6 characters",
                        Toast.LENGTH_SHORT).show();

            } else {

                boolean updated = databaseHelper.updatePassword(email, newPassword);

                if (updated) {
                    Toast.makeText(this, "Password reset successful!",
                            Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(this, "Email not registered",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvBack.setOnClickListener(v -> finish());
    }
}