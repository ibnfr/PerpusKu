# PerpusKu – Aplikasi Perpustakaan Kampus

UTS **Pemrograman Bergerak (IF702)** – PJJ Informatika, Universitas Siber Asia.

> Nama: **Ibnu Farhan Ramadhan** · NIM: **230401010323** · Video: **https://youtu.be/ZMJgJvNn7yw**

Studi kasus: mahasiswa sering kesulitan mengetahui buku apa saja yang tersedia di perpustakaan kampus dan kapan batas pengembalian buku yang dipinjam. PerpusKu membantu **pustakawan (Admin)** mengelola koleksi dan peminjaman, serta membantu **mahasiswa (User)** mencari dan meminjam buku.

## Akun Login

| Username | Password | Status | Akses |
|---|---|---|---|
| `admin` | `admin123` | Admin | Semua fitur (6 fitur) |
| `user` | `user123` | User | Sebagian fitur (3 fitur) |

Login hanya berhasil jika username, password, **dan status yang dipilih di Spinner** cocok.

## Pemenuhan Soal

| No | Ketentuan | Implementasi |
|---|---|---|
| 1 | SplashScreen 3 detik (10%) | `SplashActivity` – logo, nama, tagline, `Handler.postDelayed(…, 3000)` |
| 2 | Login ⇄ Register, tombol Register tanpa aksi (10%) | `LoginActivity` "Buat disini" → `RegisterActivity` "Masuk disini" → Login. Tombol Register tidak diberi listener |
| 3 | Username, password, status Spinner (Admin/User) (15%) | `LoginActivity` + `AkunRepository.cekLogin()`; Spinner dari `arrays.xml` |
| 4 | Dashboard: nama + status, 3 menu bottom dengan fragment (60%) | `DashboardActivity` + `BottomNavigationView` → `BerandaFragment`, `KoleksiFragment`, `PeminjamanFragment` |
| 5 | Tombol Logout (5%) | Tombol di toolbar Dashboard → dialog konfirmasi → kembali ke Login |

## Perbedaan Admin dan User

| Menu | Admin | User |
|---|---|---|
| Beranda | Nama, status "Akses Penuh", 6 fitur: Kelola Buku, Peminjaman, Anggota, Laporan, Pengaturan, Notifikasi | Nama, status "Akses Terbatas", 3 fitur: Cari Buku, Pinjaman Saya, Profil |
| Koleksi | Cari, tambah buku (+), tambah stok, hapus buku | Cari dan pinjam buku |
| Peminjaman | Semua peminjaman + tombol "Tandai dikembalikan" | Hanya pinjaman milik sendiri (lihat saja) |

## Struktur Kode

```
app/src/main/java/com/example/perpusku/
├── SplashActivity.java        # soal 1
├── LoginActivity.java         # soal 2 & 3
├── RegisterActivity.java      # soal 2
├── DashboardActivity.java     # soal 4 & 5
├── fragment/                  # BerandaFragment, KoleksiFragment, PeminjamanFragment
├── adapter/                   # adapter RecyclerView: Fitur, Buku, Peminjaman
├── data/                      # AkunRepository (akun & login), PerpusRepository (buku & peminjaman)
├── model/                     # Akun, Buku, Peminjaman, Fitur
└── util/TanggalUtil.java
```

## Cara Menjalankan

1. Android Studio → **File › Open** → pilih folder `PerpusKu`, tunggu Gradle Sync.
2. Pilih emulator lalu klik **Run**.
3. Unit test: klik kanan package `com.example.perpusku (test)` → **Run**.

Data buku dan peminjaman disimpan di memori, jadi kembali ke data contoh setiap aplikasi dibuka ulang.
