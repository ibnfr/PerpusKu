package com.example.perpusku.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.perpusku.R;
import com.example.perpusku.adapter.PeminjamanAdapter;
import com.example.perpusku.data.AkunRepository;
import com.example.perpusku.data.PerpusRepository;
import com.example.perpusku.model.Peminjaman;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;

/**
 * Menu 3 – Peminjaman.
 * Admin: melihat SEMUA peminjaman dan bisa menandai buku sudah dikembalikan.
 * User : hanya melihat peminjaman miliknya sendiri (read-only).
 */
public class PeminjamanFragment extends Fragment implements PeminjamanAdapter.OnKembalikanListener {

    private static final String ARG_NAMA = "arg_nama";
    private static final String ARG_USERNAME = "arg_username";
    private static final String ARG_STATUS = "arg_status";

    private String username;
    private boolean admin;

    private PerpusRepository repo;
    private PeminjamanAdapter adapter;
    private TextView tvRingkasan;
    private TextView tvKosong;

    public static PeminjamanFragment newInstance(String nama, String username, String status) {
        PeminjamanFragment fragment = new PeminjamanFragment();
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
        username = args.getString(ARG_USERNAME);
        admin = AkunRepository.isAdmin(args.getString(ARG_STATUS));
        repo = PerpusRepository.getInstance();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_peminjaman, container, false);

        TextView tvJudul = view.findViewById(R.id.tv_judul_halaman);
        tvJudul.setText(admin ? R.string.judul_semua_peminjaman : R.string.judul_pinjaman_saya);

        tvRingkasan = view.findViewById(R.id.tv_ringkasan);
        tvKosong = view.findViewById(R.id.tv_kosong);

        RecyclerView rv = view.findViewById(R.id.rv_peminjaman);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new PeminjamanAdapter(admin, this);
        rv.setAdapter(adapter);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        muatData();
    }

    private void muatData() {
        // Admin: semua data (null). User: hanya milik username-nya.
        List<Peminjaman> data = repo.getPeminjaman(admin ? null : username);
        adapter.setData(data);

        int aktif = repo.jumlahAktif(data);
        tvRingkasan.setText(getString(R.string.format_ringkasan_pinjam,
                aktif, data.size() - aktif, repo.jumlahTerlambat(data, System.currentTimeMillis())));
        tvKosong.setVisibility(data.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onKembalikanDiklik(final Peminjaman peminjaman) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.dialog_kembali_judul)
                .setMessage(getString(R.string.dialog_kembali_pesan,
                        peminjaman.getJudulBuku(), peminjaman.getNamaPeminjam()))
                .setPositiveButton(R.string.ya, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        repo.kembalikan(peminjaman);
                        Toast.makeText(requireContext(), R.string.pesan_dikembalikan, Toast.LENGTH_SHORT).show();
                        muatData();
                    }
                })
                .setNegativeButton(R.string.batal, null)
                .show();
    }
}
