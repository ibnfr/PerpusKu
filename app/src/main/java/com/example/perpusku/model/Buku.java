package com.example.perpusku.model;

/** Data satu judul buku di koleksi perpustakaan. */
public class Buku {

    private final int id;
    private final String judul;
    private final String penulis;
    private final String kategori;
    private int stok; // jumlah eksemplar yang tersedia untuk dipinjam

    public Buku(int id, String judul, String penulis, String kategori, int stok) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
        this.kategori = kategori;
        this.stok = stok;
    }

    public int getId() { return id; }
    public String getJudul() { return judul; }
    public String getPenulis() { return penulis; }
    public String getKategori() { return kategori; }
    public int getStok() { return stok; }
    public void setStok(int stok) { this.stok = Math.max(0, stok); }
}
