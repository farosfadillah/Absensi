package id.faros.absensi;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import id.faros.absensi.R;

public class FintrackMenuActivity extends AppCompatActivity {

    Button btnInputGaji, btnInputPengeluaran, btnLaporan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fintrack_menu);

        btnInputGaji = findViewById(R.id.btnInputGaji);
        btnInputPengeluaran = findViewById(R.id.btnInputPengeluaran);
        btnLaporan = findViewById(R.id.btnLaporan);

        btnInputGaji.setOnClickListener(v ->
                startActivity(new Intent(this, InputGajiActivity.class)));

        btnInputPengeluaran.setOnClickListener(v ->
                startActivity(new Intent(this, InputPengeluaranActivity.class)));

        btnLaporan.setOnClickListener(v ->
                startActivity(new Intent(this, LaporanActivity.class)));
    }
}
