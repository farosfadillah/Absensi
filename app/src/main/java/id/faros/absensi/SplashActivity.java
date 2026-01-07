package id.faros.absensi;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    MediaPlayer mediaPlayer;
    private static final int SPLASH_TIME = 3000; // 3 detik

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Jalankan musik pembuka
        mediaPlayer = MediaPlayer.create(this, R.raw.bukasuara);
        mediaPlayer.setLooping(false);
        mediaPlayer.start();

        // Delay ke MainActivity
        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, MainActivity.class));
            finish(); // tutup splash agar tidak bisa kembali ke sini
        }, SPLASH_TIME);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
