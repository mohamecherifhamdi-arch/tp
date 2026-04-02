package com.example.tp4.config;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class DatababdManagert extends SQLiteOpenHelper {
    private static   final String dataBaseName ="Etudient";
    private static   final int databaseVersion =1 ;
    private  static final String TABLENAMEKEY ="Etudient";
    private static   final String MATRICULEKEY ="matricule";
    private static final String PRENOMKEY ="prenom";
    private  static final String NOMKEY ="nom";
    private static final String EMAILKEY ="email";
    private static final String MDPKEY ="mdp";

    public DatababdManagert(@Nullable Context context) {
        super(context, dataBaseName, null, databaseVersion);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE "+dataBaseName+" ("+
                MATRICULEKEY + " INTEGER PRIMARY KEY AUTOINCREMENT, "+
                PRENOMKEY+" TEXT, "+
                NOMKEY+" TEXT,"+
                EMAILKEY+" TEXT,"+
                MDPKEY+"  TEXT);"
                );

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS "+TABLENAMEKEY+";");
        this.onCreate(db);
    }
}
