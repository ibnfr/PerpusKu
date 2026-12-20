package com.example.perpusku.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.perpusku.R;
import com.example.perpusku.adapter.BukuAdapter;
import com.example.perpusku.data.AkunRepository;
import com.example.perpusku.data.PerpusRepository;
import com.example.perpusku.model.Buku;
import com.example.perpusku.model.Peminjaman;
import com.example.perpusku.util.TanggalUtil;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

/**
 * Menu 2 – Koleksi Buku.
 * Semua pengguna bisa mencari buku.
 * Admin: tambah buku (FAB), tambah stok, dan hapus buku.
 * User : meminjam buku yang stoknya masih ada.
 */
public class KoleksiFragment extends Fragment implements BukuAdapter.OnBukuListener {

    private static final String ARG_NAMA = "arg_nama";
    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    private String nama;
    private String username;
    private boolean admin;

    private PerpusRepository repo;
    private BukuAdapter adapter;
    private EditText etCari;
    private TextView tvJumlah;
    private TextView tvKosong;

    public static KoleksiFragment newInstance(String nama, String username, String status) {
        KoleksiFragment fragment = new KoleksiFragment();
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
        admin = AkunRepository.isAdmin(args.getString(ARG_STATUS));
        repo = PerpusRepository.getInstance();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_koleksi, container, false);

        etCari = view.findViewById(R.id.et_cari);
        tvJumlah = view.findViewById(R.id.tv_jumlah);
        tvKosong = view.findViewById(R.id.tv_kosong);
        TextView tvPetunjuk = view.findViewById(R.id.tv_petunjuk);
        tvPetunjuk.setText(admin ? R.string.petunjuk_koleksi_admin : R.string.petunjuk_koleksi_user);

        RecyclerView rvBuku = view.findViewById(R.id.rv_buku);
        rvBuku.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new BukuAdapter(this);
        rvBuku.setAdapter(adapter);

        // Pencarian: daftar diperbarui setiap kali teks berubah
        etCari.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                muatData();
            }
        });

        // Tombol tambah buku hanya untuk Admin
        FloatingActionButton fabTambah = view.findViewById(R.id.fab_tambah);
        fabTambah.setVisibility(admin ? View.VISIBLE : View.GONE);
        fabTambah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogTambahBuku();
            }
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        muatData();
    }

    private void muatData() {
        List<Buku> data = repo.cariBuku(etCari.getText().toString());
        adapter.setData(data);
        tvJumlah.setText(getString(R.string.format_jumlah_buku, data.size()));
        tvKosong.setVisibility(data.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onBukuDiklik(Buku buku) {
        if (admin) {
            dialogAdmin(buku);
        } else {
            dialogPinjam(buku);
        }
    }

    // ===================== Aksi Admin =====================

    private void dialogAdmin(final Buku buku) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(buku.getJudul())
                .setMessage(getString(R.string.format_detail_buku, buku.getPenulis(), buku.getKategori(), buku.getStok()))
                .setPositiveButton(R.string.tambah_stok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        buku.setStok(buku.getStok() + 1);
                        muatData();
                    }
                })
                .setNeutralButton(R.string.hapus, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        konfirmasiHapus(buku);
                    }
                })
                .setNegativeButton(R.string.tutup, null)
                .show();
    }

    private void konfirmasiHapus(final Buku buku) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.dialog_hapus_judul)
                .setMessage(getString(R.string.dialog_hapus_pesan, buku.getJudul()))
                .setPositiveButton(R.string.hapus, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        repo.hapusBuku(buku.getId());
                        Toast.makeText(requireContext(), R.string.pesan_buku_dihapus, Toast.LENGTH_SHORT).show();
                        muatData();
                    }
                })
                .setNegativeButton(R.string.batal, null)
                .show();
    }

    private void dialogTambahBuku() {
        View form = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_tambah_buku, null);
        final EditText etJudul = form.findViewById(R.id.et_judul);
        final EditText etPenulis = form.findViewById(R.id.et_penulis);
        final EditText etKategori = form.findViewById(R.id.et_kategori);
        final EditText etStok = form.findViewById(R.id.et_stok);

        final AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.dialog_tambah_judul)
                .setView(form)
                .setPositiveButton(R.string.simpan, null) // diatur di bawah agar dialog tidak tertutup saat input salah
                .setNegativeButton(R.string.batal, null)
                .create();

        dialog.setOnShowListener(new DialogInterface.OnShowListener() {
            @Override
            public void onShow(DialogInterface d) {
                dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String judul = etJudul.getText().toString().trim();
                        String penulis = etPenulis.getText().toString().trim();
                        String kategori = etKategori.getText().toString().trim();
                        String teksStok = etStok.getText().toString().trim();

                        if (judul.isEmpty()) {
                            etJudul.setError(getString(R.string.error_wajib_diisi));
                            return;
                        }
                        if (penulis.isEmpty()) {
                            etPenulis.setError(getString(R.string.error_wajib_diisi));
                            return;
                        }
                        int stok = teksStok.isEmpty() ? 1 : Integer.parseInt(teksStok);
                        repo.tambahBuku(judul, penulis, kategori.isEmpty() ? "Umum" : kategori, stok);

                        Toast.makeText(requireContext(), R.string.pesan_buku_ditambah, Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                        muatData();
                    }
                });
            }
        });
        dialog.show();
    }

    // ===================== Aksi User =====================

    private void dialogPinjam(final Buku buku) {
        if (buku.getStok() <= 0) {
            Toast.makeText(requireContext(), R.string.pesan_stok_habis, Toast.LENGTH_SHORT).show();
            return;
        }
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(buku.getJudul())
                .setMessage(getString(R.string.format_konfirmasi_pinjam, buku.getPenulis(),
                        buku.getStok(), PerpusRepository.LAMA_PINJAM_HARI))
                .setPositiveButton(R.string.pinjam, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Peminjaman p = repo.pinjam(buku, username, nama, System.currentTimeMillis());
                        if (p != null) {
                            Toast.makeText(requireContext(),
                                    getString(R.string.format_pinjam_berhasil, TanggalUtil.format(p.getBatasKembali())),
                                    Toast.LENGTH_LONG).show();
                        }
                        muatData();
                    }
                })
                .setNegativeButton(R.string.batal, null)
                .show();
    }
}
