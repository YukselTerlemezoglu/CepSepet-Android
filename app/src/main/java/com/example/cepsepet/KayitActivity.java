package com.example.cepsepet;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.ImageButton;
import android.text.method.PasswordTransformationMethod;

import androidx.appcompat.app.AppCompatActivity;

import java.security.GeneralSecurityException;

public class KayitActivity extends AppCompatActivity {

    private EditText edtAdSoyad;
    private EditText edtKullaniciAdi;
    private EditText edtSifre;
    private EditText edtEposta;

    private Button btnKaydiTamamla;
    private Button btnKayitGeri;

    private ImageButton btnKayitSifreGoster;
    private boolean kayitSifreGorunur = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kayit);

        edtAdSoyad = findViewById(R.id.edtAdSoyad);
        edtKullaniciAdi = findViewById(R.id.edtKayitKullaniciAdi);
        edtSifre = findViewById(R.id.edtKayitSifre);
        edtEposta = findViewById(R.id.edtEposta);
        btnKayitSifreGoster =
                findViewById(R.id.btnKayitSifreGoster);

        btnKaydiTamamla = findViewById(R.id.btnKaydiTamamla);
        btnKayitGeri = findViewById(R.id.btnKayitGeri);

        btnKaydiTamamla.setOnClickListener(v -> kayitYap());
        btnKayitGeri.setOnClickListener(v -> finish());

        // Kayıt ekranı şifre göster/gizle
        btnKayitSifreGoster.setOnClickListener(v -> {

            kayitSifreGorunur = !kayitSifreGorunur;

            if (kayitSifreGorunur) {

                // Şifreyi göster
                edtSifre.setTransformationMethod(null);

                btnKayitSifreGoster.setImageResource(
                        R.drawable.ic_goz_kapali);

                btnKayitSifreGoster.setContentDescription(
                        getString(R.string.sifre_gizle));

            } else {

                // Şifreyi gizle
                edtSifre.setTransformationMethod(
                        PasswordTransformationMethod.getInstance());

                btnKayitSifreGoster.setImageResource(
                        R.drawable.ic_goz_acik);

                btnKayitSifreGoster.setContentDescription(
                        getString(R.string.sifre_goster));
            }

            // İmleç yazının sonunda kalsın
            edtSifre.setSelection(edtSifre.length());
        });
    }

    private void kayitYap() {

        String adSoyad = edtAdSoyad.getText().toString().trim();
        String kullaniciAdi = edtKullaniciAdi.getText().toString().trim();
        String sifre = edtSifre.getText().toString();
        String eposta = edtEposta.getText().toString().trim();

        if (adSoyad.isEmpty() || kullaniciAdi.isEmpty()
                || sifre.isEmpty() || eposta.isEmpty()) {

            mesajGoster(R.string.tum_alanlar);
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(eposta).matches()) {
            mesajGoster(R.string.gecersiz_eposta);
            return;
        }

        if (sifre.length() < 6) {
            mesajGoster(R.string.kisa_sifre);
            return;
        }

        if (KullaniciDeposu.kayitVar(this)) {
            mesajGoster(R.string.zaten_kayitli);
            return;
        }

        try {
            KullaniciDeposu.kaydet(
                    this, adSoyad, kullaniciAdi, sifre, eposta);

            mesajGoster(R.string.kayit_basarili);
            finish();

        } catch (GeneralSecurityException e) {
            mesajGoster(R.string.kayit_hatasi);
        }
    }

    private void mesajGoster(int mesajId) {
        Toast.makeText(this, mesajId, Toast.LENGTH_LONG).show();
    }
}