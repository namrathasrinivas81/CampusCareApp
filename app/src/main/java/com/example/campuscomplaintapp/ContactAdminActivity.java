package com.example.campuscomplaintapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ContactAdminActivity extends AppCompatActivity {

    EditText etAdminSubject, etAdminMessage;
    Button btnSendMessage;
    TextView tvBack;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_admin);

        databaseHelper = new DatabaseHelper(this);

        etAdminSubject = findViewById(R.id.etAdminSubject);
        etAdminMessage = findViewById(R.id.etAdminMessage);
        btnSendMessage = findViewById(R.id.btnSendMessage);
        tvBack = findViewById(R.id.tvBack);

        btnSendMessage.setOnClickListener(v -> {

            String subject = etAdminSubject.getText().toString().trim();
            String message = etAdminMessage.getText().toString().trim();

            if (subject.isEmpty() || message.isEmpty()) {

                Toast.makeText(this, "Please fill all details",
                        Toast.LENGTH_SHORT).show();

            } else {

                boolean inserted = databaseHelper.addMessage(subject, message);

                if (inserted) {

                    Toast.makeText(this, "Message sent successfully!",
                            Toast.LENGTH_SHORT).show();

                    etAdminSubject.setText("");
                    etAdminMessage.setText("");

                } else {

                    Toast.makeText(this, "Message sending failed",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvBack.setOnClickListener(v -> finish());
    }
}