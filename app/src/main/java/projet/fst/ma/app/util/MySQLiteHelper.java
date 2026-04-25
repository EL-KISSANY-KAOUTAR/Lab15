package projet.fst.ma.app.util;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class MySQLiteHelper extends SQLiteOpenHelper {

    private static final int DataBasee_Versionn = 1;
    private static final String Db_Namee = "ecole";

    private static final String Tablee_Namee = "etudiants";

    private static final String KeyIdenti = "ident";
    private static final String KeyNommm = "nomm";
    private static final String KeyPrenommm = "prenomm";

    private static final String CREATE_TABLE_ETUDIANT =
            "create table " + Tablee_Namee + "(" +
                    KeyIdenti + " INTEGER primary key autoincrement," +
                    KeyNommm + " TEXT," +
                    KeyPrenommm + " TEXT)";

    public MySQLiteHelper(Context contextoo) {
        super(contextoo, Db_Namee, null, DataBasee_Versionn);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_ETUDIANT);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP table if exists " + Tablee_Namee);
        this.onCreate(db);
    }
}
