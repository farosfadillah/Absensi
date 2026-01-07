package id.faros.absensi;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<HistoryModel> dataList;
    HistoryAdapter adapter;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerView = findViewById(R.id.recyclerHistory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = new DatabaseHelper(this);
        dataList = db.getAllAbsensi();

        adapter = new HistoryAdapter(dataList);
        recyclerView.setAdapter(adapter);
    }
}

// Contoh integrasi ke AbsenActivity
// Tambahkan ke AbsenMasukActivity.java atau AbsenPulangActivity.java
// Pastikan variabel photoBitmap dan lokasiStr sudah tersedia

/*
String tanggal = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
String waktu = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
String status = "Absen Masuk"; // atau "Absen Pulang"

ByteArrayOutputStream stream = new ByteArrayOutputStream();
photoBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
byte[] fotoBytes = stream.toByteArray();

DatabaseHelper db = new DatabaseHelper(this);
db.insertAbsensiLengkap(tanggal, waktu, status, lokasiStr, fotoBytes);
*/
