package id.faros.absensi;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class GeminiActivity extends AppCompatActivity {

    private WebView webGemini;
    private EditText edtPertanyaan;
    private ImageButton btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gemini);

        // Inisialisasi komponen UI
        webGemini = findViewById(R.id.webGemini);
        edtPertanyaan = findViewById(R.id.edtPertanyaan);
        btnSend = findViewById(R.id.btnSend);

        // Konfigurasi WebView
        WebSettings webSettings = webGemini.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webGemini.setWebViewClient(new WebViewClient());
        webGemini.loadUrl("https://gemini.google.com/app"); // Ganti jika punya URL sendiri

        // Tombol Kirim ditekan
        btnSend.setOnClickListener(v -> {
            String pertanyaan = edtPertanyaan.getText().toString().trim();
            if (!pertanyaan.isEmpty()) {
                // Tampilkan ke user
                Toast.makeText(this, "Kirim: " + pertanyaan, Toast.LENGTH_SHORT).show();

                // Masukkan ke WebView sebagai pencarian di Google (opsional)
                String url = "https://www.google.com/search?q=" + pertanyaan.replace(" ", "+");
                webGemini.loadUrl(url);

                edtPertanyaan.setText(""); // Kosongkan input setelah dikirim
            } else {
                Toast.makeText(this, "Tulis pertanyaan terlebih dahulu", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {
        // Navigasi kembali di WebView jika memungkinkan
        if (webGemini.canGoBack()) {
            webGemini.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
