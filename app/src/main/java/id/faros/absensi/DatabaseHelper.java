package id.faros.absensi;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "absensi.db";
    private static final int DATABASE_VERSION = 2; // Naikkan versi jika struktur berubah

    // Table names
    private static final String TABLE_ABSENSI = "history";
    private static final String TABLE_GAJI = "gaji";
    private static final String TABLE_PENGELUARAN = "pengeluaran";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String queryAbsensi = "CREATE TABLE " + TABLE_ABSENSI + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tanggal TEXT, " +
                "waktu TEXT, " +
                "status TEXT, " +
                "lokasi TEXT, " +
                "foto BLOB)";
        db.execSQL(queryAbsensi);

        String queryGaji = "CREATE TABLE " + TABLE_GAJI + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tanggal TEXT, " +
                "nominal INTEGER)";
        db.execSQL(queryGaji);

        String queryPengeluaran = "CREATE TABLE " + TABLE_PENGELUARAN + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tanggal TEXT, " +
                "nominal INTEGER, " +
                "keterangan TEXT)";
        db.execSQL(queryPengeluaran);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ABSENSI);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GAJI);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PENGELUARAN);
        onCreate(db);
    }

    // ======================= ABSENSI =======================
    public void insertAbsensiLengkap(String tanggal, String waktu, String status, String lokasi, byte[] foto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tanggal", tanggal);
        values.put("waktu", waktu);
        values.put("status", status);
        values.put("lokasi", lokasi);
        values.put("foto", foto);
        db.insert(TABLE_ABSENSI, null, values);
    }

    public void insertAbsensi(String tanggal, String waktu, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tanggal", tanggal);
        values.put("waktu", waktu);
        values.put("status", status);
        db.insert(TABLE_ABSENSI, null, values);
    }

    public ArrayList<HistoryModel> getAllAbsensi() {
        ArrayList<HistoryModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ABSENSI + " ORDER BY id DESC", null);

        if (cursor.moveToFirst()) {
            do {
                String tanggal = cursor.getString(cursor.getColumnIndexOrThrow("tanggal"));
                String waktu = cursor.getString(cursor.getColumnIndexOrThrow("waktu"));
                String status = cursor.getString(cursor.getColumnIndexOrThrow("status"));
                String lokasi = cursor.getString(cursor.getColumnIndexOrThrow("lokasi"));
                byte[] foto = cursor.getBlob(cursor.getColumnIndexOrThrow("foto"));

                list.add(new HistoryModel(tanggal, waktu, status, lokasi, foto));
            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }

    // ======================= GAJI =======================
    public boolean insertGaji(String tanggal, int nominal) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tanggal", tanggal);
        values.put("nominal", nominal);
        long result = db.insert(TABLE_GAJI, null, values);
        return result != -1;
    }

    public int getTotalGaji() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(nominal) FROM " + TABLE_GAJI, null);
        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();
        return total;
    }

    // ======================= PENGELUARAN =======================
    public boolean insertPengeluaran(String tanggal, int nominal, String keterangan) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tanggal", tanggal);
        values.put("nominal", nominal);
        values.put("keterangan", keterangan);
        long result = db.insert(TABLE_PENGELUARAN, null, values);
        return result != -1;
    }

    public int getTotalPengeluaran() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(nominal) FROM " + TABLE_PENGELUARAN, null);
        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();
        return total;
    }
}