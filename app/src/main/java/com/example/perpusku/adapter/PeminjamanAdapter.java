package com.example.perpusku.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.perpusku.R;
import com.example.perpusku.model.Peminjaman;
import com.example.perpusku.util.TanggalUtil;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter RecyclerView untuk daftar peminjaman.
 * Admin melihat nama peminjam dan tombol "Kembalikan"; User tidak.
 */
public class PeminjamanAdapter extends RecyclerView.Adapter<PeminjamanAdapter.PeminjamanViewHolder> {

    public interface OnKembalikanListener {
        void onKembalikanDiklik(Peminjaman peminjaman);
    }

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final boolean modeAdmin;
    private final OnKembalikanListener listener;

    public PeminjamanAdapter(boolean modeAdmin, OnKembalikanListener listener) {
        this.modeAdmin = modeAdmin;
        this.listener = listener;
    }

    public void setData(List<Peminjaman> dataBaru) {
        daftar.clear();
        daftar.addAll(dataBaru);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PeminjamanViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_peminjaman, parent, false);
        return new PeminjamanViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PeminjamanViewHolder holder, int position) {
        final Peminjaman p = daftar.get(position);
        Context context = holder.itemView.getContext();
        long sekarang = System.currentTimeMillis();

        holder.tvJudul.setText(p.getJudulBuku());
        holder.tvTanggal.setText(context.getString(R.string.format_tanggal_pinjam,
                TanggalUtil.format(p.getTanggalPinjam()), TanggalUtil.format(p.getBatasKembali())));

        // Nama peminjam hanya ditampilkan untuk Admin
        if (modeAdmin) {
            holder.tvPeminjam.setVisibility(View.VISIBLE);
            holder.tvPeminjam.setText(context.getString(R.string.format_peminjam, p.getNamaPeminjam()));
        } else {
            holder.tvPeminjam.setVisibility(View.GONE);
        }

        // Label status: Dikembalikan / Terlambat / Dipinjam
        if (p.isDikembalikan()) {
            aturStatus(holder.tvStatus, R.string.status_dikembalikan, R.drawable.bg_chip_hijau, R.color.hijau);
        } else if (p.isTerlambat(sekarang)) {
            aturStatus(holder.tvStatus, R.string.status_terlambat, R.drawable.bg_chip_merah, R.color.merah);
        } else {
            aturStatus(holder.tvStatus, R.string.status_dipinjam, R.drawable.bg_chip_kuning, R.color.kuning_tua);
        }

        // Tombol Kembalikan hanya untuk Admin dan hanya jika buku belum dikembalikan
        boolean bisaDikembalikan = modeAdmin && !p.isDikembalikan();
        holder.btnKembalikan.setVisibility(bisaDikembalikan ? View.VISIBLE : View.GONE);
        holder.btnKembalikan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onKembalikanDiklik(p);
            }
        });
    }

    private void aturStatus(TextView tv, int teks, int latar, int warna) {
        tv.setText(teks);
        tv.setBackgroundResource(latar);
        tv.setTextColor(ContextCompat.getColor(tv.getContext(), warna));
    }

    @Override
    public int getItemCount() {
        return daftar.size();
    }

    static class PeminjamanViewHolder extends RecyclerView.ViewHolder {
        final TextView tvJudul;
        final TextView tvPeminjam;
        final TextView tvTanggal;
        final TextView tvStatus;
        final MaterialButton btnKembalikan;

        PeminjamanViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tv_judul);
            tvPeminjam = itemView.findViewById(R.id.tv_peminjam);
            tvTanggal = itemView.findViewById(R.id.tv_tanggal);
            tvStatus = itemView.findViewById(R.id.tv_status);
            btnKembalikan = itemView.findViewById(R.id.btn_kembalikan);
        }
    }
}
