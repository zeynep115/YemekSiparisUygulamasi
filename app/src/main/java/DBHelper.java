package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "siparisler.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_NAME = "siparis";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_DETAY = "detay";
    private static final String COLUMN_FIYAT = "fiyat";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_DETAY + " TEXT, " +
                COLUMN_FIYAT + " INTEGER)";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // ✅ BURASI ÖNEMLİ – HATAYI ÇÖZEN METOT
    public void siparisEkle(String detay, int fiyat) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_DETAY, detay);
        values.put(COLUMN_FIYAT, fiyat);

        db.insert(TABLE_NAME, null, values);
        db.close();
    }
}
