package com.example.campuscomplaintapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etStudentId, etRegEmail, etPhone, etRegPassword;
    Button btnRegister;
    TextView tvLogin;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        databaseHelper = new DatabaseHelper(this);

        etName = findViewById(R.id.etName);
        etStudentId = findViewById(R.id.etStudentId);
        etRegEmail = findViewById(R.id.etRegEmail);
        etPhone = findViewById(R.id.etPhone);
        etRegPassword = findViewById(R.id.etRegPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);

        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String studentId = etStudentId.getText().toString().trim();
            String email = etRegEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String password = etRegPassword.getText().toString().trim();

            if (name.isEmpty() || studentId.isEmpty() ||
                    email.isEmpty() || phone.isEmpty() || password.isEmpty()) {

                Toast.makeText(this, "Please fill all details",
                        Toast.LENGTH_SHORT).show();

            } else {

                boolean inserted = databaseHelper.registerUser(
                        name, studentId, email, phone, password);

                if (inserted) {
                    Toast.makeText(this, "Registration Successful!",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(this, LoginActivity.class);
                    startActivity(intent);
                    finish();

                } else {
                    Toast.makeText(this, "Registration Failed. Email may already exist.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvLogin.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}