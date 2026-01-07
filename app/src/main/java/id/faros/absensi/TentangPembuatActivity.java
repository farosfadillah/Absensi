package id.faros.absensi;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.bumptech.glide.Glide;
import com.google.android.material.button.MaterialButton;

public class TentangPembuatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tentang_pembuat);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        // Inisialisasi Views
        ImageView imgFaros = findViewById(R.id.imgFaros);
        ImageView imgAlimron = findViewById(R.id.imgAlimron);
        MaterialButton btnWhatsappFaros = findViewById(R.id.btnWhatsappFaros);
        MaterialButton btnInstagramFaros = findViewById(R.id.btnInstagramFaros);
        MaterialButton btnWhatsappAlimron = findViewById(R.id.btnWhatsappAlimron);
        MaterialButton btnInstagramAlimron = findViewById(R.id.btnInstagramAlimron);

        // Load Images
        Glide.with(this).load(R.drawable.faros).circleCrop().into(imgFaros);
        // FIX: Replaced missing 'alimron' drawable with an existing placeholder 'ic_user1'
        Glide.with(this).load(R.drawable.ic_user1).circleCrop().into(imgAlimron);

        // Set OnClick Listeners
        btnWhatsappFaros.setOnClickListener(this::hubungiFaros);
        btnInstagramFaros.setOnClickListener(this::bukaInstagramFaros);
        btnWhatsappAlimron.setOnClickListener(this::hubungiAlimron);
        btnInstagramAlimron.setOnClickListener(this::bukaInstagramAlimron);
    }

    // --- OnClick Handler Methods ---

    public void hubungiFaros(View view) {
        String phoneNumber = "6289604154132";
        String message = "Halo Faros, saya tertarik dengan aplikasi Absensi kamu!";
        startActivity(new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://wa.me/" + phoneNumber + "?text=" + Uri.encode(message))));
    }

    public void hubungiAlimron(View view) {
        String phoneNumber = "6283895102382";
        String message = "Halo Alimron, saya ingin berdiskusi tentang backend aplikasi Absensi.";
        startActivity(new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://wa.me/" + phoneNumber + "?text=" + Uri.encode(message))));
    }

    public void bukaInstagramFaros(View view) {
        startActivity(new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.instagram.com/faros_fadillah")));
    }

    public void bukaInstagramAlimron(View view) {
        startActivity(new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.instagram.com/imron.gp")));
    }

    // No need for onDestroy for TTS as it has been removed
}
