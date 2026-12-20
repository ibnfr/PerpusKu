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
import com.example.perpusku.model.Buku;

import java.util.ArrayList;
import java.util.List;

/** Adapter RecyclerView untuk daftar koleksi buku. */
public class BukuAdapter extends RecyclerView.Adapter<BukuAdapter.BukuViewHolder> {

    public interface OnBukuListener {
        void onBukuDiklik(Buku buku);
    }

    private final List<Buku> daftar = new ArrayList<>();
    private final OnBukuListener listener;

    public BukuAdapter(OnBukuListener listener) {
        this.listener = listener;
    }

    public void setData(List<Buku> dataBaru) {
        daftar.clear();
        daftar.addAll(dataBaru);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BukuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_buku, parent, false);
        return new BukuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BukuViewHolder holder, int position) {
        final Buku buku = daftar.get(position);
        Context context = holder.itemView.getContext();

        holder.tvJudul.setText(buku.getJudul());
        holder.tvPenulis.setText(buku.getPenulis());
        holder.tvKategori.setText(buku.getKategori());

        if (buku.getStok() > 0) {
            holder.tvStok.setText(context.getString(R.string.format_stok, buku.getStok()));
            holder.tvStok.setTextColor(ContextCompat.getColor(context, R.color.hijau));
        } else {
            holder.tvStok.setText(R.string.stok_habis);
            holder.tvStok.setTextColor(ContextCompat.getColor(context, R.color.merah));
        }

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onBukuDiklik(buku);
            }
        });
    }

    @Override
    public int getItemCount() {
        return daftar.size();
    }

    static class BukuViewHolder extends RecyclerView.ViewHolder {
        final TextView tvJudul;
        final TextView tvPenulis;
        final TextView tvKategori;
        final TextView tvStok;

        BukuViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tv_judul);
            tvPenulis = itemView.findViewById(R.id.tv_penulis);
            tvKategori = itemView.findViewById(R.id.tv_kategori);
            tvStok = itemView.findViewById(R.id.tv_stok);
        }
    }
}
