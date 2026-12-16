package com.example.campuscomplaintapp;

import android.app.AlertDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

public class AdminDashboardActivity extends AppCompatActivity {

    LinearLayout adminContainer;
    Button btnAdminLogout;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        databaseHelper = new DatabaseHelper(this);

        adminContainer = findViewById(R.id.adminComplaintsContainer);
        btnAdminLogout = findViewById(R.id.btnAdminLogout);

        loadAllComplaints();

        btnAdminLogout.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void loadAllComplaints() {

        adminContainer.removeAllViews();

        Cursor cursor = databaseHelper.getAllComplaints();

        if (cursor.getCount() == 0) {
            TextView empty = new TextView(this);
            empty.setText("No complaints available.");
            empty.setTextSize(16);
            empty.setPadding(20, 30, 20, 30);
            adminContainer.addView(empty);
        } else {

            while (cursor.moveToNext()) {

                String id = cursor.getString(cursor.getColumnIndexOrThrow("id"));
                String title = cursor.getString(cursor.getColumnIndexOrThrow("title"));
                String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                String location = cursor.getString(cursor.getColumnIndexOrThrow("location"));
                String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));
                String status = cursor.getString(cursor.getColumnIndexOrThrow("status"));

                LinearLayout card = new LinearLayout(this);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setPadding(25, 25, 25, 25);
                card.setBackgroundResource(android.R.drawable.dialog_holo_light_frame);

                TextView details = new TextView(this);

                details.setText(
                        "Complaint ID: " + id +
                                "\nTitle: " + title +
                                "\nCategory: " + category +
                                "\nLocation: " + location +
                                "\nDescription: " + description +
                                "\nStatus: " + status
                );

                details.setTextSize(15);
                card.addView(details);

                Button updateButton = new Button(this);
                updateButton.setText("Update Status");
                card.addView(updateButton);

                updateButton.setOnClickListener(v -> {

                    String[] statuses = {"Pending", "In Progress", "Resolved"};

                    new AlertDialog.Builder(this)
                            .setTitle("Update Complaint Status")
                            .setItems(statuses, (dialog, which) -> {

                                String newStatus = statuses[which];

                                databaseHelper.updateComplaintStatus(
                                        Integer.parseInt(id), newStatus
                                );

                                Toast.makeText(this,
                                        "Status Updated!",
                                        Toast.LENGTH_SHORT).show();

                                loadAllComplaints();
                            })
                            .show();
                });

                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(
                                LinearLayout.LayoutParams.MATCH_PARENT,
                                LinearLayout.LayoutParams.WRAP_CONTENT
                        );

                params.setMargins(0, 12, 0, 12);

                adminContainer.addView(card, params);
            }
        }

        cursor.close();
    }
}