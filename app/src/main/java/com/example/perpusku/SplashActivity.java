package com.example.perpusku;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Soal no. 1 – SplashScreen.
 * Menampilkan logo dan nama aplikasi selama 3 detik, lalu pindah ke LoginActivity.
 */
public class SplashActivity extends AppCompatActivity {

    private static final long DURASI_SPLASH = 3000; // 3 detik (dalam milidetik)

    private final Handler handler = new Handler(Looper.getMainLooper());

    // Aksi yang dijalankan setelah 3 detik
    private final Runnable bukaLogin = new Runnable() {
        @Override
        public void run() {
            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            finish(); // splash ditutup agar tidak bisa kembali ke sini dengan tombol Back
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Animasi muncul perlahan (fade in) untuk logo dan teks
        View konten = findViewById(R.id.konten_splash);
        konten.setAlpha(0f);
        konten.animate().alpha(1f).setDuration(1000).start();

        handler.postDelayed(bukaLogin, DURASI_SPLASH);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Jika splash ditutup sebelum 3 detik, jangan buka Login
        handler.removeCallbacks(bukaLogin);
    }
}
