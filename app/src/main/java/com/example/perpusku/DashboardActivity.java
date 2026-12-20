package com.example.perpusku;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.perpusku.fragment.BerandaFragment;
import com.example.perpusku.fragment.KoleksiFragment;
import com.example.perpusku.fragment.PeminjamanFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.navigation.NavigationBarView;

/**
 * Soal no. 4 & 5 – Halaman Dashboard.
 * - Menerima nama dan status pengguna dari LoginActivity lewat Intent.
 * - Punya 3 menu bottom navigation yang masing-masing menampilkan Fragment.
 * - Punya tombol Logout untuk kembali ke halaman Login.
 */
public class DashboardActivity extends AppCompatActivity {

    public static final String EXTRA_NAMA = "com.example.perpusku.extra.NAMA";
    public static final String EXTRA_USERNAME = "com.example.perpusku.extra.USERNAME";
    public static final String EXTRA_STATUS = "com.example.perpusku.extra.STATUS";

    private String nama;
    private String username;
    private String status;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Data pengguna yang berhasil login, dikirim dari LoginActivity
        Intent intent = getIntent();
        nama = intent.getStringExtra(EXTRA_NAMA);
        username = intent.getStringExtra(EXTRA_USERNAME);
        status = intent.getStringExtra(EXTRA_STATUS);
        if (nama == null || status == null) {
            kembaliKeLogin(); // belum login, misalnya dibuka tanpa data
            return;
        }

        // Soal no. 5 – tombol Logout
        MaterialButton btnLogout = findViewById(R.id.btn_logout);
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                konfirmasiLogout();
            }
        });

        // Soal no. 4 – 3 menu bottom navigation, setiap menu menampilkan satu Fragment
        bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                tampilkanFragment(item.getItemId());
                return true;
            }
        });

        // Fragment pertama hanya dipasang saat Activity baru dibuat
        // (saat layar diputar, Fragment dipulihkan otomatis oleh sistem)
        if (savedInstanceState == null) {
            tampilkanFragment(R.id.menu_beranda);
        }
    }

    private void tampilkanFragment(int idMenu) {
        Fragment fragment;
        if (idMenu == R.id.menu_koleksi) {
            fragment = KoleksiFragment.newInstance(nama, username, status);
        } else if (idMenu == R.id.menu_peminjaman) {
            fragment = PeminjamanFragment.newInstance(nama, username, status);
        } else {
            fragment = BerandaFragment.newInstance(nama, username, status);
        }

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    /** Dipanggil dari BerandaFragment untuk pindah ke menu lain. */
    public void bukaMenu(int idMenu) {
        bottomNav.setSelectedItemId(idMenu);
    }

    private void konfirmasiLogout() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.dialog_logout_judul)
                .setMessage(R.string.dialog_logout_pesan)
                .setPositiveButton(R.string.logout, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(DashboardActivity.this, R.string.pesan_logout, Toast.LENGTH_SHORT).show();
                        kembaliKeLogin();
                    }
                })
                .setNegativeButton(R.string.batal, null)
                .show();
    }

    private void kembaliKeLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        // Hapus semua Activity sebelumnya agar tombol Back tidak kembali ke Dashboard
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
