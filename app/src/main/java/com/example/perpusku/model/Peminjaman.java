package com.example.perpusku.model;

/** Data satu transaksi peminjaman buku. */
public class Peminjaman {

    private final int id;
    private final int idBuku;
    private final String judulBuku;
    private final String username;
    private final String namaPeminjam;
    private final long tanggalPinjam;  // milidetik
    private final long batasKembali;   // milidetik
    private boolean dikembalikan;

    public Peminjaman(int id, int idBuku, String judulBuku, String username, String namaPeminjam,
                      long tanggalPinjam, long batasKembali) {
        this.id = id;
        this.idBuku = idBuku;
        this.judulBuku = judulBuku;
        this.username = username;
        this.namaPeminjam = namaPeminjam;
        this.tanggalPinjam = tanggalPinjam;
        this.batasKembali = batasKembali;
    }

    /** Terlambat = belum dikembalikan dan sudah lewat batas waktu. */
    public boolean isTerlambat(long sekarang) {
        return !dikembalikan && sekarang > batasKembali;
    }

    public int getId() { return id; }
    public int getIdBuku() { return idBuku; }
    public String getJudulBuku() { return judulBuku; }
    public String getUsername() { return username; }
    public String getNamaPeminjam() { return namaPeminjam; }
    public long getTanggalPinjam() { return tanggalPinjam; }
    public long getBatasKembali() { return batasKembali; }
    public boolean isDikembalikan() { return dikembalikan; }
    public void setDikembalikan(boolean dikembalikan) { this.dikembalikan = dikembalikan; }
}
