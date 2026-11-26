package com.example.cepsepet;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import java.text.NumberFormat;
import java.util.Locale;

public class UrunAdapter
        extends RecyclerView.Adapter<UrunAdapter.UrunViewHolder> {

    private final ArrayList<Urun> urunListesi;

    public UrunAdapter(List<Urun> urunler) {
        this.urunListesi = new ArrayList<>(urunler);
    }

    @NonNull
    @Override
    public UrunViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_urun, parent, false);

        return new UrunViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull UrunViewHolder holder,
            int position) {

        Urun urun = urunListesi.get(position);

        holder.txtUrunAdi.setText(urun.getAd());

        NumberFormat fiyatFormat =
                NumberFormat.getNumberInstance(
                        Locale.forLanguageTag("tr-TR"));

        fiyatFormat.setMinimumFractionDigits(2);
        fiyatFormat.setMaximumFractionDigits(2);

        String fiyat = fiyatFormat.format(urun.getFiyat());

        holder.txtUrunFiyat.setText(
                holder.itemView.getContext().getString(
                        R.string.urun_fiyat, fiyat));

        holder.txtUrunKategori.setText(
                holder.itemView.getContext().getString(
                        R.string.urun_kategori, urun.getKategori()));

        holder.txtUrunStok.setText(
                holder.itemView.getContext().getString(
                        R.string.urun_stok, urun.getAdet()));
    }

    @Override
    public int getItemCount() {
        return urunListesi.size();
    }

    public void listeyiGuncelle(List<Urun> yeniListe) {
        urunListesi.clear();
        urunListesi.addAll(yeniListe);
        notifyDataSetChanged();
    }

    public static class UrunViewHolder
            extends RecyclerView.ViewHolder {

        TextView txtUrunAdi;
        TextView txtUrunFiyat;
        TextView txtUrunKategori;
        TextView txtUrunStok;

        public UrunViewHolder(@NonNull View itemView) {
            super(itemView);

            txtUrunAdi = itemView.findViewById(R.id.txtUrunAdi);
            txtUrunFiyat = itemView.findViewById(R.id.txtUrunFiyat);
            txtUrunKategori = itemView.findViewById(R.id.txtUrunKategori);
            txtUrunStok = itemView.findViewById(R.id.txtUrunStok);
        }
    }
}