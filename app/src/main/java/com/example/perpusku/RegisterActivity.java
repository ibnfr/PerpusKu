package com.example.perpusku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

/**
 * Soal no. 2 – Halaman Register.
 * Sesuai ketentuan soal, tombol Register TIDAK memiliki aksi apa pun.
 * Halaman ini hanya punya akses kembali ke halaman Login ("Masuk disini") dan tombol Reset.
 */
public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etUsername;
    private TextInputEditText etPassword;
    private Spinner spinnerStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        spinnerStatus = findViewById(R.id.spinner_status);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.daftar_status, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        // Tombol Register sengaja tidak diberi listener (tidak ada aksi saat diklik)
        MaterialButton btnRegister = findViewById(R.id.btn_register);

        MaterialButton btnReset = findViewById(R.id.btn_reset);
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etUsername.setText("");
                etPassword.setText("");
                spinnerStatus.setSelection(0);
                etUsername.requestFocus();
            }
        });

        // Akses kembali ke halaman Login
        TextView tvKeLogin = findViewById(R.id.tv_ke_login);
        tvKeLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                // CLEAR_TOP: pakai halaman Login yang sudah ada, bukan membuat yang baru
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });
    }
}
