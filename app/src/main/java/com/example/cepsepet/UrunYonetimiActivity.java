package com.example.cepsepet;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UrunYonetimiActivity extends AppCompatActivity {

    private Spinner spUrunSec;
    private EditText edtUrunAdi, edtUrunAdet;
    private EditText edtUrunFiyat, edtUrunKategori;
    private TextView txtUrunSayisi;

    private VeriTabaniYardimcisi veritabani;
    private final ExecutorService dbWorker =
            Executors.newSingleThreadExecutor();

    private ArrayList<Urun> urunler = new ArrayList<>();
    private int seciliUrunId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_urun_yonetimi);

        spUrunSec = findViewById(R.id.spUrunSec);
        edtUrunAdi = findViewById(R.id.edtUrunAdi);
        edtUrunAdet = findViewById(R.id.edtUrunAdet);
        edtUrunFiyat = findViewById(R.id.edtUrunFiyat);
        edtUrunKategori = findViewById(R.id.edtUrunKategori);
        txtUrunSayisi = findViewById(R.id.txtUrunSayisi);

        Button btnUrunEkle = findViewById(R.id.btnUrunEkle);
        Button btnUrunGuncelle = findViewById(R.id.btnUrunGuncelle);
        Button btnUrunSil = findViewById(R.id.btnUrunSil);
        Button btnUrunTemizle = findViewById(R.id.btnUrunTemizle);
        Button btnYonetimGeri = findViewById(R.id.btnYonetimGeri);

        veritabani = new VeriTabaniYardimcisi(this);

        // Ürün seçildiğinde formu doldur
        spUrunSec.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        if (position == 0 ||
                                position - 1 >= urunler.size()) {
                            seciliUrunId = -1;
                            alanlariTemizle();
                            return;
                        }

                        Urun urun = urunler.get(position - 1);
                        seciliUrunId = urun.getId();

                        edtUrunAdi.setText(urun.getAd());
                        edtUrunAdet.setText(
                                String.valueOf(urun.getAdet()));
                        edtUrunFiyat.setText(
                                String.valueOf(urun.getFiyat()));
                        edtUrunKategori.setText(urun.getKategori());
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

        btnUrunEkle.setOnClickListener(v -> urunEkle());
        btnUrunGuncelle.setOnClickListener(v -> urunGuncelle());
        btnUrunSil.setOnClickListener(v -> urunSil());

        btnUrunTemizle.setOnClickListener(v -> {
            seciliUrunId = -1;
            spUrunSec.setSelection(0);
            alanlariTemizle();
        });

        btnYonetimGeri.setOnClickListener(v -> finish());

        urunleriYukle(-1);
    }

    // SQLite ürünlerini seçim listesine yükle
    private void urunleriYukle(int secilecekId) {

        dbWorker.execute(() -> {
            try {
                ArrayList<Urun> bulunan =
                        veritabani.urunleriGetir();

                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) return;

                    urunler = bulunan;

                    ArrayList<String> adlar = new ArrayList<>();
                    adlar.add(getString(R.string.urun_yeni_sec));

                    int secim = 0;

                    for (int i = 0; i < urunler.size(); i++) {
                        Urun urun = urunler.get(i);
                        adlar.add(urun.getAd());

                        if (urun.getId() == secilecekId) {
                            secim = i + 1;
                        }
                    }

                    ArrayAdapter<String> adapter =
                            new ArrayAdapter<>(
                                    this,
                                    android.R.layout.simple_spinner_item,
                                    adlar);

                    adapter.setDropDownViewResource(
                            android.R.layout
                                    .simple_spinner_dropdown_item);

                    spUrunSec.setAdapter(adapter);
                    spUrunSec.setSelection(secim);

                    txtUrunSayisi.setText(
                            getString(
                                    R.string.urun_yonetim_sayisi,
                                    urunler.size()));
                });

            } catch (Exception e) {
                hataGoster(e);
            }
        });
    }

    // Formdaki bilgileri kontrol et
    private UrunFormu formuOku() {

        String ad = edtUrunAdi.getText().toString().trim();
        String adetMetni =
                edtUrunAdet.getText().toString().trim();
        String fiyatMetni =
                edtUrunFiyat.getText().toString().trim();
        String kategori =
                edtUrunKategori.getText().toString().trim();

        if (ad.isEmpty() || adetMetni.isEmpty()
                || fiyatMetni.isEmpty() || kategori.isEmpty()) {
            mesajGoster(R.string.urun_bos_alan);
            return null;
        }

        try {
            int adet = Integer.parseInt(adetMetni);
            double fiyat = Double.parseDouble(
                    fiyatMetni.replace(',', '.'));

            if (adet < 0 || fiyat <= 0
                    || Double.isNaN(fiyat)
                    || Double.isInfinite(fiyat)) {
                mesajGoster(R.string.urun_gecersiz_deger);
                return null;
            }

            return new UrunFormu(ad, adet, fiyat, kategori);

        } catch (NumberFormatException e) {
            mesajGoster(R.string.urun_gecersiz_deger);
            return null;
        }
    }

    // CREATE - Yeni ürün ekle
    private void urunEkle() {

        if (seciliUrunId != -1) {
            mesajGoster(R.string.urun_once_yeni);
            return;
        }

        UrunFormu form = formuOku();
        if (form == null) return;

        dbWorker.execute(() -> {
            try {
                long sonuc = veritabani.urunEkle(
                        form.ad, form.adet,
                        form.fiyat, form.kategori);

                if (sonuc != -1) {
                    islemBasarili(R.string.urun_eklendi, -1);
                } else {
                    mesajGosterUi(R.string.urun_islem_hatasi);
                }

            } catch (Exception e) {
                hataGoster(e);
            }
        });
    }

    // UPDATE - Seçilen ürünü güncelle
    private void urunGuncelle() {

        if (seciliUrunId == -1) {
            mesajGoster(R.string.urun_once_secin);
            return;
        }

        UrunFormu form = formuOku();
        if (form == null) return;

        int id = seciliUrunId;

        dbWorker.execute(() -> {
            try {
                int sonuc = veritabani.urunGuncelle(
                        id, form.ad, form.adet,
                        form.fiyat, form.kategori);

                if (sonuc > 0) {
                    islemBasarili(
                            R.string.urun_guncellendi, id);
                } else {
                    mesajGosterUi(R.string.urun_bulunamadi);
                }

            } catch (Exception e) {
                hataGoster(e);
            }
        });
    }

    // DELETE - Onay alarak ürünü sil
    private void urunSil() {

        if (seciliUrunId == -1) {
            mesajGoster(R.string.urun_once_secin);
            return;
        }

        final int id = seciliUrunId;
        final String ad = edtUrunAdi.getText().toString();

        new AlertDialog.Builder(this)
                .setTitle(R.string.urun_sil_onay_baslik)
                .setMessage(getString(
                        R.string.urun_sil_onay_mesaj, ad))
                .setPositiveButton(
                        R.string.urun_sil_onay_btn,
                        (dialog, which) -> {

                            dbWorker.execute(() -> {
                                try {
                                    int sonuc = veritabani.urunSil(id);

                                    if (sonuc > 0) {
                                        islemBasarili(
                                                R.string.urun_silindi, -1);
                                    } else {
                                        mesajGosterUi(
                                                R.string.urun_bulunamadi);
                                    }

                                } catch (Exception e) {
                                    hataGoster(e);
                                }
                            });
                        })
                .setNegativeButton(R.string.urun_iptal, null)
                .show();
    }

    private void alanlariTemizle() {
        edtUrunAdi.setText("");
        edtUrunAdet.setText("");
        edtUrunFiyat.setText("");
        edtUrunKategori.setText("");
    }

    private void islemBasarili(int mesajId, int secilecekId) {
        runOnUiThread(() -> {
            if (isFinishing() || isDestroyed()) return;

            mesajGoster(mesajId);
            urunleriYukle(secilecekId);
        });
    }

    private void mesajGoster(int mesajId) {
        Toast.makeText(
                this, mesajId, Toast.LENGTH_SHORT).show();
    }

    private void mesajGosterUi(int mesajId) {
        runOnUiThread(() -> {
            if (!isFinishing() && !isDestroyed()) {
                mesajGoster(mesajId);
            }
        });
    }

    private void hataGoster(Exception e) {
        Log.e("CepSepetDB", "Urun yonetim hatasi", e);
        mesajGosterUi(R.string.urun_islem_hatasi);
    }

    // Form bilgilerinin tutulduğu yardımcı sınıf
    private static class UrunFormu {
        final String ad;
        final int adet;
        final double fiyat;
        final String kategori;

        UrunFormu(String ad, int adet,
                  double fiyat, String kategori) {
            this.ad = ad;
            this.adet = adet;
            this.fiyat = fiyat;
            this.kategori = kategori;
        }
    }

    @Override
    protected void onDestroy() {
        dbWorker.execute(() -> veritabani.close());
        dbWorker.shutdown();
        super.onDestroy();
    }
}