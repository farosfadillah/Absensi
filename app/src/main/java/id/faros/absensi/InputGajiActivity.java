package id.faros.absensi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class InputGajiActivity extends AppCompatActivity {

    EditText edtNominalGaji, edtBulanGaji;
    Button btnSimpanGaji;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_gaji);

        edtNominalGaji = findViewById(R.id.edtNominalGaji);
        edtBulanGaji = findViewById(R.id.edtBulanGaji);
        btnSimpanGaji = findViewById(R.id.btnSimpanGaji);

        db = new DatabaseHelper(this);

        btnSimpanGaji.setOnClickListener(v -> {
            String gajiStr = edtNominalGaji.getText().toString();
            String bulan = edtBulanGaji.getText().toString();

            if (gajiStr.isEmpty() || bulan.isEmpty()) {
                Toast.makeText(this, "Isi semua data!", Toast.LENGTH_SHORT).show();
            } else {
                try {
                    int gaji = Integer.parseInt(gajiStr); // Ubah ke int
                    boolean insert = db.insertGaji(bulan, gaji); // Sesuai method insertGaji
                    if (insert) {
                        Toast.makeText(this, "Gaji disimpan!", Toast.LENGTH_SHORT).show();
                        edtNominalGaji.setText("");
                        edtBulanGaji.setText("");
                    } else {
                        Toast.makeText(this, "Gagal menyimpan!", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Nominal gaji harus berupa angka!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
