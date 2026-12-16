package com.example.campuscomplaintapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SubmitComplaintActivity extends AppCompatActivity {

    EditText etComplaintTitle, etComplaintLocation, etComplaintDescription;
    Spinner spComplaintCategory;
    Button btnSubmit;
    TextView tvBack;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submit_complaint);

        databaseHelper = new DatabaseHelper(this);

        etComplaintTitle = findViewById(R.id.etComplaintTitle);
        etComplaintLocation = findViewById(R.id.etComplaintLocation);
        etComplaintDescription = findViewById(R.id.etComplaintDescription);
        spComplaintCategory = findViewById(R.id.spComplaintCategory);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvBack = findViewById(R.id.tvBack);

        String[] categories = {
                "Maintenance",
                "Electricity",
                "Water Supply",
                "Cleanliness",
                "Other"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spComplaintCategory.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {

            String title = etComplaintTitle.getText().toString().trim();
            String category = spComplaintCategory.getSelectedItem().toString();
            String location = etComplaintLocation.getText().toString().trim();
            String description = etComplaintDescription.getText().toString().trim();

            if (title.isEmpty() || location.isEmpty() || description.isEmpty()) {
                Toast.makeText(this, "Please fill all details",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String email = getSharedPreferences("CampusCare", MODE_PRIVATE)
                    .getString("email", "");

            if (email.isEmpty()) {
                Toast.makeText(this, "Please login again",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String date = new SimpleDateFormat(
                    "dd-MM-yyyy", Locale.getDefault()
            ).format(new Date());

            long result = databaseHelper.addComplaint(
                    email, title, category, location, description, date
            );

            if (result != -1) {

                Toast.makeText(this, "Complaint submitted successfully!",
                        Toast.LENGTH_SHORT).show();

                finish();

            } else {

                Toast.makeText(this, "Complaint submission failed",
                        Toast.LENGTH_SHORT).show();
            }
        });

        tvBack.setOnClickListener(v -> finish());
    }
}