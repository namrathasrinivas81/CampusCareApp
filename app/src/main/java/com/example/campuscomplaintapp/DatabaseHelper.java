package com.example.campuscomplaintapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "CampusCare.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "student_id TEXT, " +
                "email TEXT UNIQUE, " +
                "phone TEXT, " +
                "password TEXT)");

        db.execSQL("CREATE TABLE complaints (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "email TEXT, " +
                "title TEXT, " +
                "category TEXT, " +
                "location TEXT, " +
                "description TEXT, " +
                "status TEXT DEFAULT 'Pending', " +
                "date TEXT)");

        db.execSQL("CREATE TABLE messages (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "subject TEXT, " +
                "message TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS complaints");
        db.execSQL("DROP TABLE IF EXISTS messages");
        onCreate(db);
    }

    public boolean registerUser(String name, String studentId,
                                String email, String phone, String password) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("student_id", studentId);
        values.put("email", email);
        values.put("phone", phone);
        values.put("password", password);

        long result = db.insert("users", null, values);

        return result != -1;
    }

    public boolean checkUser(String email, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email, password});

        boolean result = cursor.getCount() > 0;
        cursor.close();

        return result;
    }

    public long addComplaint(String email, String title, String category,
                             String location, String description, String date) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("email", email);
        values.put("title", title);
        values.put("category", category);
        values.put("location", location);
        values.put("description", description);
        values.put("status", "Pending");
        values.put("date", date);

        return db.insert("complaints", null, values);
    }

    public Cursor getComplaints(String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM complaints WHERE email=? ORDER BY id DESC",
                new String[]{email});
    }

    public boolean updateComplaintStatus(int id, String status) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("status", status);

        int result = db.update(
                "complaints",
                values,
                "id=?",
                new String[]{String.valueOf(id)});

        return result > 0;
    }

    public boolean addMessage(String subject, String message) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("subject", subject);
        values.put("message", message);

        return db.insert("messages", null, values) != -1;
    }
    public Cursor getComplaintById(String complaintId) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM complaints WHERE id=?",
                new String[]{complaintId}
        );
    }
    public Cursor getAllComplaints() {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM complaints ORDER BY id DESC",
                null
        );
    }
    public boolean updatePassword(String email, String newPassword) {

        SQLiteDatabase db = this.getWritableDatabase();

        android.content.ContentValues values =
                new android.content.ContentValues();

        values.put("password", newPassword);

        int result = db.update(
                "users",
                values,
                "email=?",
                new String[]{email}
        );

        return result > 0;
    }
}