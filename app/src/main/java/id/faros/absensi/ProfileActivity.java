package id.faros.absensi;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView txtNama, txtEmail, txtNoHp, txtAlamat;
    ImageView imgProfile;
    Button btnEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Inisialisasi komponen UI
        txtNama = findViewById(R.id.txtNama);
        txtEmail = findViewById(R.id.txtEmail);
        txtNoHp = findViewById(R.id.txtNoHp);
        txtAlamat = findViewById(R.id.txtAlamat);
        imgProfile = findViewById(R.id.imgProfile);
        btnEdit = findViewById(R.id.btnEdit);

        // Ambil data dari SharedPreferences
        SharedPreferences pref = getSharedPreferences("profil", MODE_PRIVATE);
        String nama = pref.getString("nama", "Administrator");
        String email = pref.getString("email", "administrator@gmail.com");
        String hp = pref.getString("hp", "089604154132");
        String alamat = pref.getString("alamat", "Bintaro, Tangerang Selatan");

        // Tampilkan ke UI
        txtNama.setText(nama);
        txtEmail.setText(email);
        txtNoHp.setText(hp);
        txtAlamat.setText(alamat);
        imgProfile.setImageResource(R.drawable.ic_user1); // Ganti dengan gambar kamu di drawable

        // Aksi tombol edit
        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Update tampilan setiap kembali dari edit
        SharedPreferences pref = getSharedPreferences("profil", MODE_PRIVATE);
        txtNama.setText(pref.getString("nama", "Administrator"));
        txtEmail.setText(pref.getString("email", "administrator@gmail.com"));
        txtNoHp.setText(pref.getString("hp", "089604154132"));
        txtAlamat.setText(pref.getString("alamat", "Bintaro, Tangerang Selatan"));
    }
}
