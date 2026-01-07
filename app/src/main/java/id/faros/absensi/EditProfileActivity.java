package id.faros.absensi;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    EditText edtNama, edtEmail, edtHp, edtAlamat;
    Button btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        edtNama = findViewById(R.id.edtNama);
        edtEmail = findViewById(R.id.edtEmail);
        edtHp = findViewById(R.id.edtHp);
        edtAlamat = findViewById(R.id.edtAlamat);
        btnSimpan = findViewById(R.id.btnSimpan);

        // Ambil data lama dari SharedPreferences
        edtNama.setText(getSharedPreferences("profil", MODE_PRIVATE).getString("nama", ""));
        edtEmail.setText(getSharedPreferences("profil", MODE_PRIVATE).getString("email", ""));
        edtHp.setText(getSharedPreferences("profil", MODE_PRIVATE).getString("hp", ""));
        edtAlamat.setText(getSharedPreferences("profil", MODE_PRIVATE).getString("alamat", ""));

        btnSimpan.setOnClickListener(v -> {
            String nama = edtNama.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String hp = edtHp.getText().toString().trim();
            String alamat = edtAlamat.getText().toString().trim();

            if (nama.isEmpty() || email.isEmpty() || hp.isEmpty() || alamat.isEmpty()) {
                Toast.makeText(this, "Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Simpan ke SharedPreferences
            getSharedPreferences("profil", MODE_PRIVATE).edit()
                    .putString("nama", nama)
                    .putString("email", email)
                    .putString("hp", hp)
                    .putString("alamat", alamat)
                    .apply();

            Toast.makeText(this, "Profil berhasil disimpan", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
