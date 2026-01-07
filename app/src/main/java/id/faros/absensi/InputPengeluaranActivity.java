package id.faros.absensi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class InputPengeluaranActivity extends AppCompatActivity {

    EditText edtTanggalPengeluaran, edtNominalPengeluaran, edtKeterangan;
    Button btnSimpanPengeluaran;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_pengeluaran);

        edtTanggalPengeluaran = findViewById(R.id.edtTanggalPengeluaran);
        edtNominalPengeluaran = findViewById(R.id.edtNominalPengeluaran);
        edtKeterangan = findViewById(R.id.edtKeterangan);
        btnSimpanPengeluaran = findViewById(R.id.btnSimpanPengeluaran);

        db = new DatabaseHelper(this);

        btnSimpanPengeluaran.setOnClickListener(v -> {
            String tanggal = edtTanggalPengeluaran.getText().toString().trim();
            String nominalStr = edtNominalPengeluaran.getText().toString().trim();
            String keterangan = edtKeterangan.getText().toString().trim();

            if (tanggal.isEmpty() || nominalStr.isEmpty() || keterangan.isEmpty()) {
                Toast.makeText(this, "Isi semua data!", Toast.LENGTH_SHORT).show();
            } else {
                try {
                    int nominal = Integer.parseInt(nominalStr);
                    boolean insert = db.insertPengeluaran(tanggal, nominal, keterangan);
                    if (insert) {
                        Toast.makeText(this, "Pengeluaran disimpan!", Toast.LENGTH_SHORT).show();
                        edtTanggalPengeluaran.setText("");
                        edtNominalPengeluaran.setText("");
                        edtKeterangan.setText("");
                    } else {
                        Toast.makeText(this, "Gagal menyimpan!", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Nominal harus berupa angka!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
