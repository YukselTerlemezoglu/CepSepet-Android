package com.example.cepsepet;

import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AnaSayfaFragment extends Fragment {

    private TextView txtHosGeldin;
    private TextView txtUrunlerAciklama;
    private EditText edtUrunAra;
    private LinearLayout kategoriAlani;

    private UrunAdapter urunAdapter;
    private VeriTabaniYardimcisi veritabani;
    private ExecutorService dbWorker;

    // SQLite'tan gelen bütün ürünler
    private final ArrayList<Urun> tumUrunler =
            new ArrayList<>();

    // null değeri bütün kategoriler anlamına gelir
    private String seciliKategori = null;

    private final Locale turkce =
            Locale.forLanguageTag("tr-TR");

    private final Handler anaThread =
            new Handler(Looper.getMainLooper());

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        return inflater.inflate(
                R.layout.fragment_ana_sayfa,
                container,
                false);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        txtHosGeldin = view.findViewById(R.id.txtHosGeldin);
        txtUrunlerAciklama =
                view.findViewById(R.id.txtUrunlerAciklama);

        edtUrunAra = view.findViewById(R.id.edtUrunAra);
        kategoriAlani = view.findViewById(R.id.kategoriAlani);

        RecyclerView rvUrunler =
                view.findViewById(R.id.rvUrunler);

        Button btnUrunYonetimi =
                view.findViewById(R.id.btnUrunYonetimi);

        // Kullanıcı adını göster
        String adSoyad =
                KullaniciDeposu.getAdSoyad(requireContext());

        txtHosGeldin.setText(
                getString(R.string.hos_geldin_kisi, adSoyad));

        // RecyclerView
        rvUrunler.setLayoutManager(
                new LinearLayoutManager(requireContext()));

        urunAdapter = new UrunAdapter(new ArrayList<>());
        rvUrunler.setAdapter(urunAdapter);

        // SQLite
        veritabani = new VeriTabaniYardimcisi(
                requireContext().getApplicationContext());

        dbWorker = Executors.newSingleThreadExecutor();

        // Kullanıcı yazdıkça filtrele
        edtUrunAra.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start,
                    int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start,
                    int before, int count) {

                urunleriFiltrele();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Ürün Yönetimi
        btnUrunYonetimi.setOnClickListener(v -> {
            Intent intent = new Intent(
                    requireContext(),
                    UrunYonetimiActivity.class);

            startActivity(intent);
        });
    }

    @Override
    public void onResume() {
        super.onResume();

        if (dbWorker != null && !dbWorker.isShutdown()) {
            urunleriYukle();
        }
    }

    // SQLite'tan bütün ürünleri getir
    private void urunleriYukle() {

        txtUrunlerAciklama.setText(
                R.string.veritabani_hazirlaniyor);

        dbWorker.execute(() -> {

            try {
                ArrayList<Urun> liste =
                        veritabani.urunleriGetir();

                anaThread.post(() -> {

                    if (!isAdded() || getView() == null) {
                        return;
                    }

                    tumUrunler.clear();
                    tumUrunler.addAll(liste);

                    // Seçilen kategori artık yoksa sıfırla
                    if (seciliKategori != null) {

                        boolean kategoriVar = false;

                        for (Urun urun : tumUrunler) {
                            if (seciliKategori.equals(
                                    urun.getKategori())) {
                                kategoriVar = true;
                                break;
                            }
                        }

                        if (!kategoriVar) {
                            seciliKategori = null;
                        }
                    }

                    kategorileriCiz();
                    urunleriFiltrele();
                });

            } catch (Exception e) {

                Log.e("CepSepetDB",
                        "Urun yukleme hatasi", e);

                anaThread.post(() -> {

                    if (!isAdded() || getView() == null) {
                        return;
                    }

                    txtUrunlerAciklama.setText(
                            R.string.veritabani_hata);
                });
            }
        });
    }

    // SQLite'taki kategorilerden butonlar oluştur
    private void kategorileriCiz() {

        kategoriAlani.removeAllViews();

        // İlk seçenek: Tümü
        kategoriButonuEkle(
                null,
                getString(R.string.tum_kategoriler));

        // Aynı kategoriyi iki kez göstermemek için
        LinkedHashSet<String> kategoriler =
                new LinkedHashSet<>();

        for (Urun urun : tumUrunler) {
            String kategori = urun.getKategori();

            if (kategori != null && !kategori.isEmpty()) {
                kategoriler.add(kategori);
            }
        }

        for (String kategori : kategoriler) {
            kategoriButonuEkle(kategori, kategori);
        }
    }

    // Bir kategori butonunun görünümü
    private void kategoriButonuEkle(
            String kategori, String baslik) {

        TextView buton = new TextView(requireContext());

        buton.setText(baslik);
        buton.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        buton.setTypeface(null, Typeface.BOLD);
        buton.setGravity(Gravity.CENTER);
        buton.setPadding(
                dp(16), dp(8), dp(16), dp(8));

        boolean secili = kategori == null
                ? seciliKategori == null
                : kategori.equals(seciliKategori);

        int arkaplanRengi = ContextCompat.getColor(
                requireContext(),
                secili
                        ? R.color.urun_fiyat_renk
                        : R.color.magaza_ikon_arkaplan);

        int yaziRengi = ContextCompat.getColor(
                requireContext(),
                secili
                        ? R.color.white
                        : R.color.urun_metin_renk);

        buton.setTextColor(yaziRengi);

        GradientDrawable arkaplan =
                new GradientDrawable();

        arkaplan.setColor(arkaplanRengi);
        arkaplan.setCornerRadius(dp(24));

        buton.setBackground(arkaplan);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        dp(40));

        params.setMarginEnd(dp(8));

        kategoriAlani.addView(buton, params);

        buton.setOnClickListener(v -> {
            seciliKategori = kategori;
            kategorileriCiz();
            urunleriFiltrele();
        });
    }

    // Arama ve kategori filtresini birlikte uygula
    private void urunleriFiltrele() {

        if (urunAdapter == null || edtUrunAra == null) {
            return;
        }

        String arama = edtUrunAra.getText()
                .toString()
                .trim()
                .toLowerCase(turkce);

        ArrayList<Urun> sonuc = new ArrayList<>();

        for (Urun urun : tumUrunler) {

            boolean aramaUyuyor =
                    urun.getAd()
                            .toLowerCase(turkce)
                            .contains(arama);

            boolean kategoriUyuyor =
                    seciliKategori == null
                            || seciliKategori.equals(
                            urun.getKategori());

            if (aramaUyuyor && kategoriUyuyor) {
                sonuc.add(urun);
            }
        }

        urunAdapter.listeyiGuncelle(sonuc);

        if (sonuc.isEmpty()) {
            txtUrunlerAciklama.setText(
                    R.string.eslesen_urun_yok);
        } else {
            txtUrunlerAciklama.setText(
                    getString(
                            R.string.filtre_urun_sayisi,
                            sonuc.size()));
        }
    }

    // dp ölçüsünü piksele çevir
    private int dp(int deger) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                deger,
                getResources().getDisplayMetrics());
    }

    @Override
    public void onDestroyView() {

        anaThread.removeCallbacksAndMessages(null);

        if (dbWorker != null) {
            dbWorker.execute(() -> veritabani.close());
            dbWorker.shutdown();
        }

        super.onDestroyView();
    }
}