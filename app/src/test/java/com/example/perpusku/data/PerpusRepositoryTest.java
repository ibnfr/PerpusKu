package com.example.perpusku.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import com.example.perpusku.model.Buku;
import com.example.perpusku.model.Peminjaman;

import org.junit.Before;
import org.junit.Test;

/** Unit test untuk pinjam, kembalikan, dan pencarian buku. */
public class PerpusRepositoryTest {

    private PerpusRepository repo;

    @Before
    public void setUp() {
        repo = new PerpusRepository(); // data contoh baru untuk setiap test
    }

    @Test
    public void pinjam_mengurangiStok() {
        Buku buku = repo.tambahBuku("Buku Uji", "Penulis", "Umum", 2);
        repo.pinjam(buku, "user", "Mahasiswa", 0);
        assertEquals(1, buku.getStok());
    }

    @Test
    public void pinjam_stokHabis_gagal() {
        Buku buku = repo.tambahBuku("Buku Habis", "Penulis", "Umum", 0);
        assertNull(repo.pinjam(buku, "user", "Mahasiswa", 0));
    }

    @Test
    public void kembalikan_menambahStok() {
        Buku buku = repo.tambahBuku("Buku Uji", "Penulis", "Umum", 1);
        Peminjaman p = repo.pinjam(buku, "user", "Mahasiswa", 0);
        repo.kembalikan(p);
        assertEquals(1, buku.getStok());
    }

    @Test
    public void user_hanyaMelihatPinjamanSendiri() {
        for (Peminjaman p : repo.getPeminjaman("user")) {
            assertEquals("user", p.getUsername());
        }
        assertEquals(2, repo.getPeminjaman("user").size());
        assertEquals(4, repo.getPeminjaman(null).size());
    }

    @Test
    public void cariBuku_tidakPekaHurufBesarKecil() {
        assertEquals(1, repo.cariBuku("basis").size());
    }
}
