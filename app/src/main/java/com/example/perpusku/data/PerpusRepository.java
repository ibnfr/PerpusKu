package com.example.perpusku.data;

import com.example.perpusku.model.Buku;
import com.example.perpusku.model.Peminjaman;
import com.example.perpusku.util.TanggalUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Penyimpanan data buku dan peminjaman di memori (pola Singleton).
 * Semua fragment mengambil dan mengubah data lewat kelas ini.
 */
public class PerpusRepository {

    public static final int LAMA_PINJAM_HARI = 7;

    private static PerpusRepository instance;

    private final List<Buku> daftarBuku = new ArrayList<>();
    private final List<Peminjaman> daftarPeminjaman = new ArrayList<>();
    private int idBukuBerikutnya = 1;
    private int idPinjamBerikutnya = 1;

    PerpusRepository() {
        isiDataContoh();
    }

    public static synchronized PerpusRepository getInstance() {
        if (instance == null) {
            instance = new PerpusRepository();
        }
        return instance;
    }

    // ===================== Buku =====================

    /** Mencari buku berdasarkan judul, penulis, atau kategori. Kata kosong = semua buku. */
    public List<Buku> cariBuku(String kata) {
        String kunci = kata == null ? "" : kata.trim().toLowerCase(Locale.ROOT);
        List<Buku> hasil = new ArrayList<>();
        for (Buku b : daftarBuku) {
            if (kunci.isEmpty()
                    || b.getJudul().toLowerCase(Locale.ROOT).contains(kunci)
                    || b.getPenulis().toLowerCase(Locale.ROOT).contains(kunci)
                    || b.getKategori().toLowerCase(Locale.ROOT).contains(kunci)) {
                hasil.add(b);
            }
        }
        return hasil;
    }

    public Buku getBuku(int id) {
        for (Buku b : daftarBuku) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    public Buku tambahBuku(String judul, String penulis, String kategori, int stok) {
        Buku buku = new Buku(idBukuBerikutnya++, judul, penulis, kategori, stok);
        daftarBuku.add(buku);
        return buku;
    }

    public void hapusBuku(int id) {
        for (int i = 0; i < daftarBuku.size(); i++) {
            if (daftarBuku.get(i).getId() == id) {
                daftarBuku.remove(i);
                return;
            }
        }
    }

    public int jumlahJudul() {
        return daftarBuku.size();
    }

    public int totalStok() {
        int total = 0;
        for (Buku b : daftarBuku) total += b.getStok();
        return total;
    }

    // ===================== Peminjaman =====================

    /**
     * Meminjam satu eksemplar buku. Stok berkurang 1.
     * @return data peminjaman baru, atau null jika stok habis
     */
    public Peminjaman pinjam(Buku buku, String username, String nama, long sekarang) {
        if (buku == null || buku.getStok() <= 0) return null;
        buku.setStok(buku.getStok() - 1);
        Peminjaman p = new Peminjaman(idPinjamBerikutnya++, buku.getId(), buku.getJudul(),
                username, nama, sekarang, sekarang + LAMA_PINJAM_HARI * TanggalUtil.SATU_HARI);
        daftarPeminjaman.add(0, p); // transaksi terbaru di paling atas
        return p;
    }

    /** Menandai buku sudah dikembalikan. Stok bertambah 1. */
    public void kembalikan(Peminjaman p) {
        if (p == null || p.isDikembalikan()) return;
        p.setDikembalikan(true);
        Buku buku = getBuku(p.getIdBuku());
        if (buku != null) buku.setStok(buku.getStok() + 1);
    }

    /**
     * @param username null = semua peminjaman (untuk Admin),
     *                 selain itu hanya milik username tersebut (untuk User)
     */
    public List<Peminjaman> getPeminjaman(String username) {
        List<Peminjaman> hasil = new ArrayList<>();
        for (Peminjaman p : daftarPeminjaman) {
            if (username == null || p.getUsername().equals(username)) hasil.add(p);
        }
        return hasil;
    }

    public int jumlahAktif(List<Peminjaman> daftar) {
        int n = 0;
        for (Peminjaman p : daftar) if (!p.isDikembalikan()) n++;
        return n;
    }

    public int jumlahTerlambat(List<Peminjaman> daftar, long sekarang) {
        int n = 0;
        for (Peminjaman p : daftar) if (p.isTerlambat(sekarang)) n++;
        return n;
    }

    // ===================== Data contoh =====================

    private void isiDataContoh() {
        Buku b1 = tambahBuku("Pemrograman Android dengan Java", "Abdul Kadir", "Pemrograman", 3);
        Buku b2 = tambahBuku("Basis Data", "Fathansyah", "Basis Data", 4);
        Buku b3 = tambahBuku("Rekayasa Perangkat Lunak", "Roger S. Pressman", "Rekayasa Perangkat Lunak", 2);
        tambahBuku("Jaringan Komputer", "Andrew S. Tanenbaum", "Jaringan", 3);
        Buku b5 = tambahBuku("Algoritma dan Struktur Data", "Rinaldi Munir", "Pemrograman", 5);
        tambahBuku("Kecerdasan Buatan", "Stuart Russell", "Kecerdasan Buatan", 1);
        tambahBuku("Statistika untuk Penelitian", "Sugiyono", "Statistika", 2);
        tambahBuku("Desain Antarmuka Pengguna", "Jakob Nielsen", "Desain", 0);

        long sekarang = System.currentTimeMillis();
        long hari = TanggalUtil.SATU_HARI;

        // Milik akun "user": satu aktif, satu sudah dikembalikan
        pinjam(b1, "user", "Ibnu Farhan Ramadhan", sekarang - 2 * hari);
        Peminjaman selesai = pinjam(b2, "user", "Ibnu Farhan Ramadhan", sekarang - 20 * hari);
        kembalikan(selesai);

        // Milik mahasiswa lain (hanya terlihat oleh Admin), satu terlambat
        pinjam(b3, "rina", "Rina Amelia", sekarang - 10 * hari);
        pinjam(b5, "budi", "Budi Santoso", sekarang - 1 * hari);
    }
}
