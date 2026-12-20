package com.example.perpusku.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.perpusku.DashboardActivity;
import com.example.perpusku.R;
import com.example.perpusku.adapter.FiturAdapter;
import com.example.perpusku.data.AkunRepository;
import com.example.perpusku.data.PerpusRepository;
import com.example.perpusku.model.Akun;
import com.example.perpusku.model.Fitur;
import com.example.perpusku.model.Peminjaman;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;
import java.util.List;

/**
 * Menu 1 – Beranda.
 * Menampilkan nama dan status pengguna, informasi hak akses, dan grid fitur.
 * Admin mendapat 6 fitur (akses penuh), User hanya 3 fitur (akses terbatas).
 */
public class BerandaFragment extends Fragment implements FiturAdapter.OnFiturListener {

    private static final String ARG_NAMA = "arg_nama";
    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    private String nama;
    private String username;
    private String status;
    private boolean admin;

    /** Membuat fragment dan menitipkan data pengguna lewat Bundle (arguments). */
    public static BerandaFragment newInstance(String nama, String username, String status) {
        BerandaFragment fragment = new BerandaFragment();
        Bundle args = new Bundle();
        args.putString(ARG_NAMA, nama);
        args.putString(ARG_USERNAME, username);
        args.putString(ARG_STATUS, status);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle args = requireArguments();
        nama = args.getString(ARG_NAMA);
        username = args.getString(ARG_USERNAME);
        status = args.getString(ARG_STATUS);
        admin = AkunRepository.isAdmin(status);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_beranda, container, false);

        // Kartu selamat datang: nama dan status pengguna yang login
        TextView tvNama = view.findViewById(R.id.tv_nama);
        TextView tvStatus = view.findViewById(R.id.tv_status);
        TextView tvAkses = view.findViewById(R.id.tv_akses);
        ImageView ivStatus = view.findViewById(R.id.iv_status);
        TextView tvInfoAkses = view.findViewById(R.id.tv_info_akses);
        TextView tvCatatanJudul = view.findViewById(R.id.tv_catatan_judul);
        TextView tvCatatanIsi = view.findViewById(R.id.tv_catatan_isi);

        tvNama.setText(nama);
        tvStatus.setText(status);

        if (admin) {
            ivStatus.setImageResource(R.drawable.ic_shield);
            tvAkses.setText(R.string.akses_penuh);
            tvAkses.setBackgroundResource(R.drawable.bg_chip_hijau);
            tvAkses.setTextColor(ContextCompat.getColor(requireContext(), R.color.hijau));
            tvInfoAkses.setText(R.string.info_akses_admin);
            tvCatatanJudul.setText(R.string.catatan_admin_judul);
            tvCatatanIsi.setText(R.string.catatan_admin_isi);
        } else {
            ivStatus.setImageResource(R.drawable.ic_group);
            tvAkses.setText(R.string.akses_terbatas);
            tvAkses.setBackgroundResource(R.drawable.bg_chip_kuning);
            tvAkses.setTextColor(ContextCompat.getColor(requireContext(), R.color.kuning_tua));
            tvInfoAkses.setText(R.string.info_akses_user);
            tvCatatanJudul.setText(R.string.catatan_user_judul);
            tvCatatanIsi.setText(R.string.catatan_user_isi);
        }

        // Grid fitur 3 kolom
        RecyclerView rvFitur = view.findViewById(R.id.rv_fitur);
        rvFitur.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        rvFitur.setAdapter(new FiturAdapter(daftarFitur(), this));

        return view;
    }

    /** Fitur yang tampil tergantung status: Admin semua fitur, User sebagian. */
    private List<Fitur> daftarFitur() {
        List<Fitur> daftar = new ArrayList<>();
        if (admin) {
            daftar.add(new Fitur(Fitur.KELOLA_BUKU, R.drawable.ic_library_books, R.string.fitur_kelola_buku, R.string.ket_kelola_buku));
            daftar.add(new Fitur(Fitur.PEMINJAMAN, R.drawable.ic_assignment, R.string.fitur_peminjaman, R.string.ket_peminjaman));
            daftar.add(new Fitur(Fitur.ANGGOTA, R.drawable.ic_group, R.string.fitur_anggota, R.string.ket_anggota));
            daftar.add(new Fitur(Fitur.LAPORAN, R.drawable.ic_chart, R.string.fitur_laporan, R.string.ket_laporan));
            daftar.add(new Fitur(Fitur.PENGATURAN, R.drawable.ic_settings, R.string.fitur_pengaturan, R.string.ket_pengaturan));
            daftar.add(new Fitur(Fitur.NOTIFIKASI, R.drawable.ic_notifications, R.string.fitur_notifikasi, R.string.ket_notifikasi));
        } else {
            daftar.add(new Fitur(Fitur.CARI_BUKU, R.drawable.ic_search, R.string.fitur_cari_buku, R.string.ket_cari_buku));
            daftar.add(new Fitur(Fitur.PINJAMAN_SAYA, R.drawable.ic_assignment, R.string.fitur_pinjaman_saya, R.string.ket_pinjaman_saya));
            daftar.add(new Fitur(Fitur.PROFIL, R.drawable.ic_person, R.string.fitur_profil, R.string.ket_profil));
        }
        return daftar;
    }

    @Override
    public void onFiturDiklik(Fitur fitur) {
        DashboardActivity dashboard = (DashboardActivity) requireActivity();
        int kode = fitur.getKode();

        if (kode == Fitur.KELOLA_BUKU || kode == Fitur.CARI_BUKU) {
            dashboard.bukaMenu(R.id.menu_koleksi);
        } else if (kode == Fitur.PEMINJAMAN || kode == Fitur.PINJAMAN_SAYA) {
            dashboard.bukaMenu(R.id.menu_peminjaman);
        } else if (kode == Fitur.ANGGOTA) {
            tampilkanAnggota();
        } else if (kode == Fitur.LAPORAN) {
            tampilkanLaporan();
        } else if (kode == Fitur.NOTIFIKASI) {
            tampilkanNotifikasi();
        } else if (kode == Fitur.PROFIL) {
            tampilkanProfil();
        } else {
            Toast.makeText(requireContext(), R.string.pesan_pengaturan, Toast.LENGTH_SHORT).show();
        }
    }

    private void tampilkanAnggota() {
        StringBuilder isi = new StringBuilder();
        for (Akun akun : AkunRepository.getSemuaAkun()) {
            isi.append("• ").append(akun.getNama())
                    .append(" (").append(akun.getUsername()).append(") – ")
                    .append(akun.getStatus()).append('\n');
        }
        tampilkanDialog(R.string.fitur_anggota, isi.toString().trim());
    }

    private void tampilkanLaporan() {
        PerpusRepository repo = PerpusRepository.getInstance();
        List<Peminjaman> semua = repo.getPeminjaman(null);
        String isi = getString(R.string.format_laporan,
                repo.jumlahJudul(),
                repo.totalStok(),
                semua.size(),
                repo.jumlahAktif(semua),
                repo.jumlahTerlambat(semua, System.currentTimeMillis()));
        tampilkanDialog(R.string.fitur_laporan, isi);
    }

    private void tampilkanNotifikasi() {
        PerpusRepository repo = PerpusRepository.getInstance();
        int terlambat = repo.jumlahTerlambat(repo.getPeminjaman(null), System.currentTimeMillis());
        tampilkanDialog(R.string.fitur_notifikasi, getString(R.string.format_notifikasi, terlambat));
    }

    private void tampilkanProfil() {
        tampilkanDialog(R.string.fitur_profil, getString(R.string.format_profil, nama, username, status));
    }

    private void tampilkanDialog(int judul, String isi) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(judul)
                .setMessage(isi)
                .setPositiveButton(R.string.tutup, null)
                .show();
    }
}
