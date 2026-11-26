package com.example.cepsepet;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import android.widget.ImageButton;
import android.text.method.PasswordTransformationMethod;

import androidx.appcompat.app.AppCompatActivity;

import java.security.GeneralSecurityException;

public class GirisActivity extends AppCompatActivity {

    private EditText edtKullaniciAdi, edtSifre;
    private Button btnGirisYap, btnKayitOl;
    private ImageButton btnSifreGoster;
    private boolean sifreGorunur = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtKullaniciAdi = findViewById(R.id.edtKullaniciAdi);
        edtSifre = findViewById(R.id.edtSifre);
        btnGirisYap = findViewById(R.id.btnGirisYap);
        btnKayitOl = findViewById(R.id.btnKayitOl);
        btnSifreGoster = findViewById(R.id.btnSifreGoster);

        // Giriş Yap butonu
        btnGirisYap.setOnClickListener(v -> girisYap());

        // Kayıt Ol butonu
        btnKayitOl.setOnClickListener(v -> {
            Intent intent = new Intent(
                    GirisActivity.this,
                    KayitActivity.class);

            startActivity(intent);
        });

        // Şifre göster/gizle
        btnSifreGoster.setOnClickListener(v -> {

            sifreGorunur = !sifreGorunur;

            if (sifreGorunur) {

                // Şifreyi göster
                edtSifre.setTransformationMethod(null);

                btnSifreGoster.setImageResource(
                        R.drawable.ic_goz_kapali);

                btnSifreGoster.setContentDescription(
                        getString(R.string.sifre_gizle));

            } else {

                // Şifreyi gizle
                edtSifre.setTransformationMethod(
                        PasswordTransformationMethod.getInstance());

                btnSifreGoster.setImageResource(
                        R.drawable.ic_goz_acik);

                btnSifreGoster.setContentDescription(
                        getString(R.string.sifre_goster));
            }

            // İmleç şifrenin sonunda kalsın
            edtSifre.setSelection(edtSifre.length());
        });
    }

    private void girisYap() {

        String kullaniciAdi = edtKullaniciAdi
                .getText().toString().trim();

        String sifre = edtSifre
                .getText().toString();

        // Boş alan kontrolü
        if (kullaniciAdi.isEmpty() || sifre.isEmpty()) {
            Toast.makeText(this,
                    R.string.bos_alan,
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // SharedPreferences ile kontrol
            boolean dogru = KullaniciDeposu.girisDogrula(
                    this, kullaniciAdi, sifre);

            if (dogru) {
                // Başarılı giriş
                Intent intent = new Intent(
                        GirisActivity.this,
                        AnaSayfaActivity.class);

                startActivity(intent);
                finish();

            } else {
                // Hatalı giriş
                Toast.makeText(this,
                        R.string.giris_hatali,
                        Toast.LENGTH_SHORT).show();
            }

        } catch (GeneralSecurityException e) {
            Toast.makeText(this,
                    R.string.giris_sistem_hatasi,
                    Toast.LENGTH_SHORT).show();
        }
    }
}