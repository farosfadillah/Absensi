package id.faros.absensi;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;

import org.json.JSONObject;

import java.util.Locale;

public class CuacaActivity extends AppCompatActivity {

    private TextView txtKota, txtSuhu, txtDeskripsi;
    private FusedLocationProviderClient fusedLocationClient;
    private static final int LOCATION_PERMISSION_REQUEST = 1001;
    private final String API_KEY = "34ecab9039c68b4f0be0481da6ac72f3";

    private TextToSpeech textToSpeech;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuaca);

        txtKota = findViewById(R.id.txtKota);
        txtSuhu = findViewById(R.id.txtSuhu);
        txtDeskripsi = findViewById(R.id.txtDeskripsi);
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // Inisialisasi TextToSpeech
        textToSpeech = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                int lang = textToSpeech.setLanguage(new Locale("id", "ID"));
                if (lang == TextToSpeech.LANG_MISSING_DATA || lang == TextToSpeech.LANG_NOT_SUPPORTED) {
                    Toast.makeText(this, "Bahasa tidak didukung di perangkat ini", Toast.LENGTH_SHORT).show();
                }
            }
        });

        checkLocationPermissions();
    }

    private void checkLocationPermissions() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
                ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION},
                    LOCATION_PERMISSION_REQUEST);
        } else {
            getLocationAndFetchWeather();
        }
    }

    @RequiresPermission(anyOf = {Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION})
    private void getLocationAndFetchWeather() {
        if (!isNetworkAvailable()) {
            Toast.makeText(this, "Tidak ada koneksi internet.", Toast.LENGTH_LONG).show();
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, location -> {
                    if (location != null) {
                        fetchWeather(location);
                    } else {
                        Toast.makeText(this, "Lokasi tidak ditemukan.", Toast.LENGTH_LONG).show();
                    }
                })
                .addOnFailureListener(this, e -> {
                    Toast.makeText(this, "Gagal mendapatkan lokasi: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }

    private void fetchWeather(Location location) {
        double lat = location.getLatitude();
        double lon = location.getLongitude();
        String url = "https://api.openweathermap.org/data/2.5/weather?lat=" +
                lat + "&lon=" + lon + "&units=metric&appid=" + API_KEY + "&lang=id";

        RequestQueue queue = Volley.newRequestQueue(this);
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        String kota = response.getString("name");
                        String deskripsi = response.getJSONArray("weather")
                                .getJSONObject(0).getString("description");
                        double suhu = response.getJSONObject("main").getDouble("temp");

                        txtKota.setText(kota);
                        txtDeskripsi.setText(capitalizeFirstLetter(deskripsi));
                        txtSuhu.setText(String.format("%.1f°C", suhu));

                        speakWeather(kota, suhu, deskripsi);

                    } catch (Exception e) {
                        Toast.makeText(this, "Gagal parsing data: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    String msg = "Gagal mengambil data cuaca.";
                    if (error.networkResponse != null) {
                        msg += " Kode Error: " + error.networkResponse.statusCode;
                    }
                    Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
                }
        );

        queue.add(request);
    }

    private void speakWeather(String kota, double suhu, String deskripsi) {
        String teks = "Cuaca di " + kota + ". " +
                "Suhu " + String.format("%.1f", suhu) + " derajat celcius. " +
                capitalizeFirstLetter(deskripsi) + ".";
        textToSpeech.speak(teks, TextToSpeech.QUEUE_FLUSH, null, null);
    }

    private boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager != null) {
            NetworkInfo active = connectivityManager.getActiveNetworkInfo();
            return active != null && active.isConnected();
        }
        return false;
    }

    private String capitalizeFirstLetter(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    @Override
    protected void onDestroy() {
        if (textToSpeech != null) {
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
        super.onDestroy();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST) {
            boolean allGranted = true;
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    allGranted = false;
                    break;
                }
            }

            if (allGranted) {
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                    // TODO: Consider calling
                    //    ActivityCompat#requestPermissions
                    // here to request the missing permissions, and then overriding
                    //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                    //                                          int[] grantResults)
                    // to handle the case where the user grants the permission. See the documentation
                    // for ActivityCompat#requestPermissions for more details.
                    return;
                }
                getLocationAndFetchWeather();
            } else {
                Toast.makeText(this, "Izin lokasi diperlukan.", Toast.LENGTH_LONG).show();
            }
        }
    }
}
