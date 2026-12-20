package com.example.perpusku.data;

import com.example.perpusku.model.Akun;

import java.util.ArrayList;
import java.util.List;

/**
 * Daftar akun yang boleh login dan logika pengecekan login.
 * Username & password ditentukan sendiri (sesuai soal UTS nomor 3):
 *   - admin / admin123  -> status Admin (semua fitur)
 *   - user  / user123   -> status User  (sebagian fitur)
 */
public final class AkunRepository {

    public static final String STATUS_ADMIN = "Admin";
    public static final String STATUS_USER = "User";

    // Kode hasil pengecekan login
    public static final int LOGIN_BERHASIL = 0;
    public static final int USERNAME_KOSONG = 1;
    public static final int PASSWORD_KOSONG = 2;
    public static final int AKUN_SALAH = 3;
    public static final int STATUS_TIDAK_SESUAI = 4;

    private static final List<Akun> DAFTAR_AKUN = new ArrayList<>();

    static {
        DAFTAR_AKUN.add(new Akun("admin", "admin123", "Pustakawan Kampus", STATUS_ADMIN));
        DAFTAR_AKUN.add(new Akun("user", "user123", "Ibnu Farhan Ramadhan", STATUS_USER));
    }

    private AkunRepository() {
    }

    /**
     * Mengecek username, password, dan status yang dipilih di Spinner.
     * Login berhasil hanya jika ketiganya cocok dengan salah satu akun.
     */
    public static int cekLogin(String username, String password, String status) {
        String u = username == null ? "" : username.trim();
        String p = password == null ? "" : password;

        if (u.isEmpty()) return USERNAME_KOSONG;
        if (p.isEmpty()) return PASSWORD_KOSONG;

        Akun akun = cariAkun(u, p);
        if (akun == null) return AKUN_SALAH;
        if (!akun.getStatus().equals(status)) return STATUS_TIDAK_SESUAI;
        return LOGIN_BERHASIL;
    }

    /** Mengembalikan akun yang cocok, atau null jika tidak ada. */
    public static Akun cariAkun(String username, String password) {
        for (Akun akun : DAFTAR_AKUN) {
            if (akun.getUsername().equals(username) && akun.getPassword().equals(password)) {
                return akun;
            }
        }
        return null;
    }

    public static List<Akun> getSemuaAkun() {
        return new ArrayList<>(DAFTAR_AKUN);
    }

    public static boolean isAdmin(String status) {
        return STATUS_ADMIN.equals(status);
    }
}
