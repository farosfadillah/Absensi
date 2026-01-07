package id.faros.absensi;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AbsenPulangActivity extends AppCompatActivity {

    ImageView imgPulang;
    TextView txtLokasi;
    Button btnAmbilPulang;

    private static final int REQUEST_CAMERA = 1;
    private static final int REQUEST_PERMISSIONS = 100;
    Bitmap photoBitmap;
    String lokasiStr = "Belum dapat lokasi";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_absen_pulang);

        imgPulang = findViewById(R.id.imgPulang);
        txtLokasi = findViewById(R.id.txtLokasi);
        btnAmbilPulang = findViewById(R.id.btnAmbilPulang);

        cekIzin();

        btnAmbilPulang.setOnClickListener(v -> {
            if (photoBitmap != null && !lokasiStr.contains("Belum")) {
                simpanAbsenPulang();
            } else {
                Toast.makeText(this, "Ambil foto dan lokasi dulu!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void cekIzin() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED ||
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA, Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_PERMISSIONS);
        } else {
            ambilFoto();
            ambilLokasi();
        }
    }

    private void ambilFoto() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        startActivityForResult(intent, REQUEST_CAMERA);
    }

    private void ambilLokasi() {
        LocationManager lm = (LocationManager) getSystemService(LOCATION_SERVICE);
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            txtLokasi.setText("Izin lokasi belum diberikan");
            return;
        }

        Location loc = lm.getLastKnownLocation(LocationManager.GPS_PROVIDER);
        if (loc != null) {
            double lat = loc.getLatitude();
            double lon = loc.getLongitude();
            lokasiStr = "Lat: " + lat + ", Lng: " + lon;
            txtLokasi.setText("Lokasi: " + lokasiStr);
        } else {
            txtLokasi.setText("Lokasi tidak ditemukan");
        }
    }

    private void simpanAbsenPulang() {
        String tanggal = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        String waktu = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
        String status = "Absen Pulang";

        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        photoBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] fotoBytes = stream.toByteArray();

        DatabaseHelper db = new DatabaseHelper(this);
        db.insertAbsensiLengkap(tanggal, waktu, status, lokasiStr, fotoBytes);

        Toast.makeText(this, "Absen Pulang berhasil!", Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CAMERA && resultCode == Activity.RESULT_OK && data != null) {
            photoBitmap = (Bitmap) data.getExtras().get("data");
            imgPulang.setImageBitmap(photoBitmap);
            ambilLokasi();
        }
    }
}
