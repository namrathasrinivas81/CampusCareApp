package com.example.campuscomplaintapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;

public class TrackComplaintActivity extends AppCompatActivity {

    EditText etComplaintId;
    Button btnTrack;
    TextView tvBack;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_track_complaint);

        databaseHelper = new DatabaseHelper(this);

        etComplaintId = findViewById(R.id.etComplaintId);
        btnTrack = findViewById(R.id.btnTrack);
        tvBack = findViewById(R.id.tvBack);

        btnTrack.setOnClickListener(v -> {

            String complaintId = etComplaintId.getText().toString().trim();

            if (complaintId.isEmpty()) {
                Toast.makeText(this, "Please enter Complaint ID",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Cursor cursor = databaseHelper.getComplaintById(complaintId);

            if (cursor.moveToFirst()) {

                String title = cursor.getString(
                        cursor.getColumnIndexOrThrow("title"));

                String category = cursor.getString(
                        cursor.getColumnIndexOrThrow("category"));

                String status = cursor.getString(
                        cursor.getColumnIndexOrThrow("status"));

                String date = cursor.getString(
                        cursor.getColumnIndexOrThrow("date"));

                new AlertDialog.Builder(this)
                        .setTitle("Complaint Details")
                        .setMessage(
                                "Complaint ID: " + complaintId +
                                        "\nTitle: " + title +
                                        "\nCategory: " + category +
                                        "\nStatus: " + status +
                                        "\nDate: " + date
                        )
                        .setPositiveButton("OK", null)
                        .show();

            } else {

                Toast.makeText(this, "Complaint not found",
                        Toast.LENGTH_SHORT).show();
            }

            cursor.close();
        });

        tvBack.setOnClickListener(v -> finish());
    }
}