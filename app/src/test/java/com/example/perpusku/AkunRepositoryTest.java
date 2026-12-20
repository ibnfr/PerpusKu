package com.example.perpusku;

import static org.junit.Assert.assertEquals;

import com.example.perpusku.data.AkunRepository;

import org.junit.Test;

/** Unit test untuk logika login (username, password, status). */
public class AkunRepositoryTest {

    @Test
    public void loginAdmin_berhasil() {
        assertEquals(AkunRepository.LOGIN_BERHASIL, AkunRepository.cekLogin("admin", "admin123", "Admin"));
    }

    @Test
    public void loginUser_berhasil() {
        assertEquals(AkunRepository.LOGIN_BERHASIL, AkunRepository.cekLogin("user", "user123", "User"));
    }

    @Test
    public void usernameKosong_ditolak() {
        assertEquals(AkunRepository.USERNAME_KOSONG, AkunRepository.cekLogin("  ", "admin123", "Admin"));
    }

    @Test
    public void passwordSalah_ditolak() {
        assertEquals(AkunRepository.AKUN_SALAH, AkunRepository.cekLogin("admin", "salah", "Admin"));
    }

    @Test
    public void userMemilihStatusAdmin_ditolak() {
        assertEquals(AkunRepository.STATUS_TIDAK_SESUAI, AkunRepository.cekLogin("user", "user123", "Admin"));
    }
}
