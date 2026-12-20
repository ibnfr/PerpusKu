package com.example.perpusku.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.perpusku.R;
import com.example.perpusku.model.Fitur;

import java.util.List;

/** Adapter RecyclerView untuk grid "Fitur yang tersedia" di Beranda. */
public class FiturAdapter extends RecyclerView.Adapter<FiturAdapter.FiturViewHolder> {

    public interface OnFiturListener {
        void onFiturDiklik(Fitur fitur);
    }

    private final List<Fitur> daftar;
    private final OnFiturListener listener;

    public FiturAdapter(List<Fitur> daftar, OnFiturListener listener) {
        this.daftar = daftar;
        this.listener = listener;
    }

    @NonNull
    @Override
    public FiturViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_fitur, parent, false);
        return new FiturViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FiturViewHolder holder, int position) {
        final Fitur fitur = daftar.get(position);
        holder.ivIkon.setImageResource(fitur.getIkon());
        holder.tvJudul.setText(fitur.getJudul());
        holder.tvKeterangan.setText(fitur.getKeterangan());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onFiturDiklik(fitur);
            }
        });
    }

    @Override
    public int getItemCount() {
        return daftar.size();
    }

    static class FiturViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivIkon;
        final TextView tvJudul;
        final TextView tvKeterangan;

        FiturViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIkon = itemView.findViewById(R.id.iv_ikon);
            tvJudul = itemView.findViewById(R.id.tv_judul);
            tvKeterangan = itemView.findViewById(R.id.tv_keterangan);
        }
    }
}
