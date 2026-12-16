package com.example.campuscomplaintapp;

import android.database.Cursor;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MyComplaintsActivity extends AppCompatActivity {

    LinearLayout complaintsContainer;
    Button btnNewComplaint;
    TextView tvBack;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_complaints);

        databaseHelper = new DatabaseHelper(this);

        complaintsContainer = findViewById(R.id.complaintsContainer);
        btnNewComplaint = findViewById(R.id.btnNewComplaint);
        tvBack = findViewById(R.id.tvBack);

        loadComplaints();

        btnNewComplaint.setOnClickListener(v -> finish());

        tvBack.setOnClickListener(v -> finish());
    }

    private void loadComplaints() {

        String email = getSharedPreferences("CampusCare", MODE_PRIVATE)
                .getString("email", "");

        Cursor cursor = databaseHelper.getComplaints(email);

        complaintsContainer.removeAllViews();

        if (cursor.getCount() == 0) {

            TextView emptyMessage = new TextView(this);
            emptyMessage.setText("No complaints submitted yet.");
            emptyMessage.setTextSize(16);
            emptyMessage.setGravity(Gravity.CENTER);
            emptyMessage.setPadding(20, 40, 20, 40);

            complaintsContainer.addView(emptyMessage);

        } else {

            while (cursor.moveToNext()) {

                String id = cursor.getString(cursor.getColumnIndexOrThrow("id"));
                String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
                String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                String location = cursor.getString(cursor.getColumnIndexOrThrow("location"));
                String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));
                String status = cursor.getString(cursor.getColumnIndexOrThrow("status"));
                String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));

                TextView complaintCard = new TextView(this);

                complaintCard.setText(
                        "Complaint ID: " + id +
                                "\nTitle: " + title +
                                "\nCategory: " + category +
                                "\nLocation: " + location +
                                "\nDescription: " + description +
                                "\nStatus: " + status +
                                "\nDate: " + date
                );

                complaintCard.setTextSize(15);
                complaintCard.setPadding(25, 25, 25, 25);
                complaintCard.setBackgroundResource(
                        android.R.drawable.dialog_holo_light_frame
                );

                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );

                params.setMargins(12, 12, 12, 12);

                complaintsContainer.addView(complaintCard, params);
            }
        }

        cursor.close();
    }
}