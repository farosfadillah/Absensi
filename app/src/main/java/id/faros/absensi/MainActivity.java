package id.faros.absensi;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    CardView cardProfile, cardAbsenMasuk, cardAbsenPulang, cardHistory,
            cardCuaca, cardGemini, cardFintrack, cardTentang;
    MediaPlayer mediaPlayer;
    TextToSpeech tts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ================= MUSIK PEMBUKA =================
        mediaPlayer = MediaPlayer.create(this, R.raw.lofi); // Letakkan pulang.mp3 di res/raw
        mediaPlayer.setLooping(false);
        mediaPlayer.start();

        // ================= TTS SAMBUTAN =================
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(new Locale("id", "ID"));
                tts.setSpeechRate(1.0f);
                speakWelcomeMessage();
            }
        });

        // ================= INISIALISASI CARD VIEW =================
        cardProfile       = findViewById(R.id.cardProfile);
        cardAbsenMasuk    = findViewById(R.id.cardAbsenMasuk);
        cardAbsenPulang   = findViewById(R.id.cardAbsenPulang);
        cardHistory       = findViewById(R.id.cardHistory);
        cardCuaca         = findViewById(R.id.cardCuaca);
        cardGemini        = findViewById(R.id.cardGemini);
        cardFintrack      = findViewById(R.id.cardFintrack);
        cardTentang       = findViewById(R.id.cardTentang); // Menu Tentang Pembuat

        // ================= NAVIGASI CARD VIEW =================
        cardProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        cardAbsenMasuk.setOnClickListener(v ->
                startActivity(new Intent(this, AbsenMasukActivity.class)));

        cardAbsenPulang.setOnClickListener(v ->
                startActivity(new Intent(this, AbsenPulangActivity.class)));

        cardHistory.setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));

        cardCuaca.setOnClickListener(v ->
                startActivity(new Intent(this, CuacaActivity.class)));

        cardGemini.setOnClickListener(v ->
                startActivity(new Intent(this, GeminiActivity.class)));

        cardFintrack.setOnClickListener(v ->
                startActivity(new Intent(this, FintrackMenuActivity.class)));

        cardTentang.setOnClickListener(v ->
                startActivity(new Intent(this, TentangPembuatActivity.class)));
    }

    // ================= TTS MESSAGE =================
    private void speakWelcomeMessage() {
        String message = "Welcome Home Bro. Selamat datang di aplikasi absensi. Silakan pilih menu yang Anda inginkan.";
        tts.speak(message, TextToSpeech.QUEUE_FLUSH, null, null);
    }

    // ================= HENTIKAN RESAURCE SAAT KELUAR =================
    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }

        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
    }
}
