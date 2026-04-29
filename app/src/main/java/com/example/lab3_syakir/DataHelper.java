package com.example.lab3_syakir;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DataHelper extends SQLiteOpenHelper {

    //Database name
    private static final String DATABASE_NAME = "personalbiodata.db";

    //Database version
    private static final int DATABASE_VERSION = 1;

    //Create Constructor for Data Helper
    public DataHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "create table biodate(no integer primary key, name text null, dob text null, gender text null, address text null);";
        Log.d("Data", "onCreate: "+sql);
        db.execSQL(sql) ;
    }

    @Override
    public void onUpgrade(SQLiteDatabase arg0, int arg1, int arg2) {
    }
}
