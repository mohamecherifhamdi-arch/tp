package com.example.tp4.config;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.tp4.modeles.Etudient;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DB_DAO {
    private SQLiteDatabase dbo_perations;
    private DatababdManagert manager;
    private Context context;

    private EtudientUtils etudientUtils;

    public DB_DAO(Context context) {
        this.manager = new DatababdManagert(context);
        this.context = context;
        dbo_perations = this.manager.getWritableDatabase();
    }

    public long insert(Etudient etudient) {

        EtudientUtils etudientUtils = new EtudientUtils();
        ContentValues contentValues = etudientUtils.toConeteValues(etudient);
        return dbo_perations.insert("Etudient", null, contentValues);
    }


    public Object deleteAll() {


        return dbo_perations.delete("Etudient",null,null);
    }

    public List<Etudient> getAll() {
        List<Etudient> result = new ArrayList<>();
        Cursor cursor = this.dbo_perations.query("Etudient", null, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                result.add(new Etudient(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4)));

            } while (cursor.moveToNext());

        }
        return result;
    }

    public Etudient getEtudientByLogin(String email, String mdp) {
        //ContentValues contentValues = etudientUtils.toLoginConetent(email,mdp);
        dbo_perations = manager.getWritableDatabase();
        Cursor cursor = dbo_perations.query("Etudient", null, "email=? AND  mdp=?", new String[]{email, mdp}, null, null, null);
        if(cursor.moveToFirst())
        {
          return  new Etudient(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4));
        }
        return null;
    }

    public int DeleteEtudient(long matricule)
    {
        dbo_perations = manager.getWritableDatabase();
        int nbRows = this.dbo_perations.delete("Etudient","matricule=?",new String[]{String.valueOf(matricule)});
        return nbRows;
    }
}
