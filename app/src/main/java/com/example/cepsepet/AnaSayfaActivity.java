package com.example.cepsepet;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Button;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

public class AnaSayfaActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ana_sayfa);

        drawerLayout = findViewById(R.id.drawerLayout);

        ImageButton btnMenuAc =
                findViewById(R.id.btnMenuAc);

        Button btnAnaSayfa =
                findViewById(R.id.btnMenuAnaSayfa);

        Button btnHesabim =
                findViewById(R.id.btnMenuHesabim);

        Button btnIletisim =
                findViewById(R.id.btnMenuIletisim);

        Button btnKvkk =
                findViewById(R.id.btnMenuKvkk);

        Button btnCikis =
                findViewById(R.id.btnMenuCikis);

        // Menü açma
        btnMenuAc.setOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START));

        // Ana Sayfa
        btnAnaSayfa.setOnClickListener(v ->
                sayfaAc(new AnaSayfaFragment()));

        // Hesabım
        btnHesabim.setOnClickListener(v ->
                sayfaAc(BilgiFragment.yeni(
                        BilgiFragment.HESABIM)));

        // İletişim
        btnIletisim.setOnClickListener(v ->
                sayfaAc(BilgiFragment.yeni(
                        BilgiFragment.ILETISIM)));

        // KVKK
        btnKvkk.setOnClickListener(v ->
                sayfaAc(BilgiFragment.yeni(
                        BilgiFragment.KVKK)));

        // Çıkış Yap
        btnCikis.setOnClickListener(v -> cikisYap());

        // Uygulama ilk açıldığında Ana Sayfa
        if (savedInstanceState == null) {
            sayfaAc(new AnaSayfaFragment());
        }

        // Telefonun geri tuşu davranışı
        getOnBackPressedDispatcher().addCallback(
                this,
                new OnBackPressedCallback(true) {

                    @Override
                    public void handleOnBackPressed() {

                        if (drawerLayout.isDrawerOpen(
                                GravityCompat.START)) {

                            drawerLayout.closeDrawer(
                                    GravityCompat.START);

                        } else {

                            Fragment aktifSayfa =
                                    getSupportFragmentManager()
                                            .findFragmentById(
                                                    R.id.fragmentKapsayici);

                            if (!(aktifSayfa
                                    instanceof AnaSayfaFragment)) {

                                sayfaAc(new AnaSayfaFragment());

                            } else {
                                setEnabled(false);
                                getOnBackPressedDispatcher()
                                        .onBackPressed();
                            }
                        }
                    }
                });
    }

    // Fragment değiştir
    private void sayfaAc(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(
                        R.id.fragmentKapsayici,
                        fragment)
                .commit();

        drawerLayout.closeDrawer(GravityCompat.START);
    }

    // Çıkış yap
    private void cikisYap() {

        Intent intent = new Intent(
                AnaSayfaActivity.this,
                GirisActivity.class);

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK);

        startActivity(intent);
    }
}