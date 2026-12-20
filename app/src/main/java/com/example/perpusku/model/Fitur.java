package com.example.perpusku.model;

/** Satu kotak menu fitur di halaman Beranda. */
public class Fitur {

    // Kode fitur, dipakai untuk menentukan aksi saat diklik
    public static final int KELOLA_BUKU = 1;
    public static final int PEMINJAMAN = 2;
    public static final int ANGGOTA = 3;
    public static final int LAPORAN = 4;
    public static final int PENGATURAN = 5;
    public static final int NOTIFIKASI = 6;
    public static final int CARI_BUKU = 7;
    public static final int PINJAMAN_SAYA = 8;
    public static final int PROFIL = 9;

    private final int kode;
    private final int ikon;       // id drawable
    private final int judul;      // id string
    private final int keterangan; // id string

    public Fitur(int kode, int ikon, int judul, int keterangan) {
        this.kode = kode;
        this.ikon = ikon;
        this.judul = judul;
        this.keterangan = keterangan;
    }

    public int getKode() { return kode; }
    public int getIkon() { return ikon; }
    public int getJudul() { return judul; }
    public int getKeterangan() { return keterangan; }
}
