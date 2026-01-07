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

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class AbsenMasukActivity extends AppCompatActivity {

    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private static final int REQUEST_PERMISSION = 100;

    ImageView imgPreview;
    TextView txtLokasi;
    Button btnAmbilFoto, btnAbsen;
    Bitmap photoBitmap;

    FusedLocationProviderClient fusedLocationClient;
    String lokasiStr = "Lokasi belum didapatkan";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_absen_masuk);

        imgPreview = findViewById(R.id.imgPreview);
        txtLokasi = findViewById(R.id.txtLokasi);
        btnAmbilFoto = findViewById(R.id.btnAmbilFoto);
        btnAbsen = findViewById(R.id.btnAbsen);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        cekIzin();

        btnAmbilFoto.setOnClickListener(v -> {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(intent, REQUEST_IMAGE_CAPTURE);
        });

        btnAbsen.setOnClickListener(v -> {
            if (photoBitmap != null && !lokasiStr.contains("belum")) {
                simpanData();
            } else {
                Toast.makeText(this, "Lengkapi data absen: Foto & Lokasi", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void simpanData() {
        String tanggal = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        String waktu = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
        String status = "Absen Masuk";

        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        photoBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] fotoBytes = stream.toByteArray();

        DatabaseHelper db = new DatabaseHelper(this);
        db.insertAbsensiLengkap(tanggal, waktu, status, lokasiStr, fotoBytes);

        Toast.makeText(this, "Absen berhasil!", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void cekIzin() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED
                || ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{
                    Manifest.permission.CAMERA,
                    Manifest.permission.ACCESS_FINE_LOCATION
            }, REQUEST_PERMISSION);
        } else {
            ambilLokasi();
        }
    }

    private void ambilLokasi() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
                if (location != null) {
                    lokasiStr = "Lat: " + location.getLatitude() + ", Lng: " + location.getLongitude();
                    txtLokasi.setText("Lokasi: " + lokasiStr);
                } else {
                    txtLokasi.setText("Lokasi tidak tersedia");
                }
            });
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == Activity.RESULT_OK && data != null) {
            photoBitmap = (Bitmap) data.getExtras().get("data");
            imgPreview.setImageBitmap(photoBitmap);
        }
    }
}
