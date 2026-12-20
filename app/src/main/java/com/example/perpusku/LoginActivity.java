package com.example.perpusku;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.perpusku.data.AkunRepository;
import com.example.perpusku.model.Akun;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * Soal no. 2 & 3 – Halaman Login.
 * Berisi 3 input: username, password, dan status (Spinner: Admin / User).
 * Ada akses ke halaman Register lewat teks "Buat disini".
 */
public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilUsername;
    private TextInputLayout tilPassword;
    private TextInputEditText etUsername;
    private TextInputEditText etPassword;
    private Spinner spinnerStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tilUsername = findViewById(R.id.til_username);
        tilPassword = findViewById(R.id.til_password);
        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        spinnerStatus = findViewById(R.id.spinner_status);

        // Spinner status berisi 2 item dari res/values/arrays.xml: Admin dan User
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.daftar_status, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        MaterialButton btnLogin = findViewById(R.id.btn_login);
        MaterialButton btnReset = findViewById(R.id.btn_reset);
        TextView tvKeRegister = findViewById(R.id.tv_ke_register);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prosesLogin();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetForm();
            }
        });

        // Akses ke halaman Register
        tvKeRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            }
        });
    }

    private void prosesLogin() {
        tilUsername.setError(null);
        tilPassword.setError(null);

        String username = ambilTeks(etUsername);
        String password = ambilTeks(etPassword);
        String status = spinnerStatus.getSelectedItem().toString();

        int hasil = AkunRepository.cekLogin(username, password, status);

        if (hasil == AkunRepository.USERNAME_KOSONG) {
            tilUsername.setError(getString(R.string.error_username_kosong));
            etUsername.requestFocus();
        } else if (hasil == AkunRepository.PASSWORD_KOSONG) {
            tilPassword.setError(getString(R.string.error_password_kosong));
            etPassword.requestFocus();
        } else if (hasil == AkunRepository.AKUN_SALAH) {
            tilPassword.setError(getString(R.string.error_akun_salah));
        } else if (hasil == AkunRepository.STATUS_TIDAK_SESUAI) {
            Toast.makeText(this, getString(R.string.error_status, status), Toast.LENGTH_LONG).show();
        } else {
            // Login berhasil: kirim nama, username, dan status ke Dashboard lewat Intent
            Akun akun = AkunRepository.cariAkun(username, password);
            Intent intent = new Intent(this, DashboardActivity.class);
            intent.putExtra(DashboardActivity.EXTRA_NAMA, akun.getNama());
            intent.putExtra(DashboardActivity.EXTRA_USERNAME, akun.getUsername());
            intent.putExtra(DashboardActivity.EXTRA_STATUS, akun.getStatus());
            startActivity(intent);

            Toast.makeText(this, getString(R.string.pesan_login_berhasil, akun.getNama()), Toast.LENGTH_SHORT).show();
            finish(); // Login ditutup agar tombol Back dari Dashboard tidak kembali ke Login
        }
    }

    private void resetForm() {
        etUsername.setText("");
        etPassword.setText("");
        spinnerStatus.setSelection(0);
        tilUsername.setError(null);
        tilPassword.setError(null);
        etUsername.requestFocus();
    }

    private String ambilTeks(TextInputEditText editText) {
        Editable teks = editText.getText();
        return teks == null ? "" : teks.toString().trim();
    }
}
