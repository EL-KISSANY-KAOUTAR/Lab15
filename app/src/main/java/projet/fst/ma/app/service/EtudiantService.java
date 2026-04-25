package projet.fst.ma.app.service;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import projet.fst.ma.app.classes.Etudiant;
import projet.fst.ma.app.util.MySQLiteHelper;

public class EtudiantService {

    private static final String Tablee_Namee = "etudiants";

    private static final String KeyId = "ident";
    private static final String KeyNom = "nomm";
    private static final String KeyPrenom = "prenomm";

    private static final String[] COLUMNS = {KeyId, KeyNom, KeyPrenom};

    private final MySQLiteHelper helper;

    public EtudiantService(Context context) {
        this.helper = new MySQLiteHelper(context);
    }

    public void create(Etudiant etuu) {
        SQLiteDatabase data_basee = this.helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KeyNom, etuu.getNom());
        values.put(KeyPrenom, etuu.getPrenom());

        data_basee.insert(Tablee_Namee, null, values);
        Log.d("insert", etuu.getNom());

        data_basee.close();
    }

    public void update(Etudiant etuu) {
        SQLiteDatabase db = this.helper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KeyId, etuu.getId());
        values.put(KeyNom, etuu.getNom());
        values.put(KeyPrenom, etuu.getPrenom());

        db.update(Tablee_Namee, values, KeyId + " = ?", new String[]{etuu.getId() + ""});
        db.close();
    }

    public Etudiant findById(int identif) {
        Etudiant etudiant = null;
        SQLiteDatabase d_b = this.helper.getReadableDatabase();

        Cursor curs = d_b.query(
                Tablee_Namee,
                COLUMNS,
                KeyId + " = ?",
                new String[]{String.valueOf(identif)},
                null,
                null,
                null,
                null
        );

        if (curs.moveToFirst()) {
            etudiant = new Etudiant();
            etudiant.setId(curs.getInt(0));
            etudiant.setNom(curs.getString(1));
            etudiant.setPrenom(curs.getString(2));
        }

        curs.close();
        d_b.close();
        return etudiant;
    }

    public void delete(Etudiant etu) {
        SQLiteDatabase database= this.helper.getWritableDatabase();
        database.delete(Tablee_Namee, KeyId + " = ?", new String[]{String.valueOf(etu.getId())});
        database.close();
    }

    public List<Etudiant> findAll() {
        List<Etudiant> listetu = new ArrayList<>();
        String req = "select * from " + Tablee_Namee;

        SQLiteDatabase data_basee = this.helper.getReadableDatabase();
        Cursor cursoor = data_basee.rawQuery(req, null);

        if (cursoor.moveToFirst()) {
            do {
                Etudiant etudiant = new Etudiant();
                etudiant.setId(cursoor.getInt(0));
                etudiant.setNom(cursoor.getString(1));
                etudiant.setPrenom(cursoor.getString(2));
                listetu.add(etudiant);
                Log.d("id = ", etudiant.getId() + "");
            } while (cursoor.moveToNext());
        }

        cursoor.close();
        data_basee.close();
        return listetu;
    }
}
