package com.example.cepsepet;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class KullaniciDeposu {

    private static final String DOSYA = "CepSepetKullanici";

    private static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(
                DOSYA, Context.MODE_PRIVATE);
    }

    // Kayıtlı kullanıcı var mı?
    public static boolean kayitVar(Context context) {
        return getPrefs(context).contains("kullanici_adi");
    }

    // Kullanıcı kaydı
    public static void kaydet(
            Context context,
            String adSoyad,
            String kullaniciAdi,
            String sifre,
            String eposta
    ) throws GeneralSecurityException {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        byte[] hash = sifreHashOlustur(sifre, salt);

        getPrefs(context).edit()
                .putString("ad_soyad", adSoyad)
                .putString("kullanici_adi", kullaniciAdi)
                .putString("eposta", eposta)
                .putString("sifre_salt",
                        Base64.encodeToString(salt, Base64.NO_WRAP))
                .putString("sifre_hash",
                        Base64.encodeToString(hash, Base64.NO_WRAP))
                .apply();
    }

    // Şifre hash hesaplama
    private static byte[] sifreHashOlustur(
            String sifre, byte[] salt
    ) throws GeneralSecurityException {

        PBEKeySpec spec = new PBEKeySpec(
                sifre.toCharArray(), salt, 120000, 256);

        try {
            return SecretKeyFactory
                    .getInstance("PBKDF2WithHmacSHA1")
                    .generateSecret(spec)
                    .getEncoded();
        } finally {
            spec.clearPassword();
        }
    }

    // Giriş doğrulama
    public static boolean girisDogrula(
            Context context,
            String kullaniciAdi,
            String sifre
    ) throws GeneralSecurityException {

        SharedPreferences prefs = getPrefs(context);

        String kayitliKullanici = prefs.getString(
                "kullanici_adi", "");

        String kayitliSalt = prefs.getString(
                "sifre_salt", "");

        String kayitliHash = prefs.getString(
                "sifre_hash", "");

        if (!kayitliKullanici.equals(kullaniciAdi)
                || kayitliSalt.isEmpty()
                || kayitliHash.isEmpty()) {
            return false;
        }

        try {
            byte[] salt = Base64.decode(
                    kayitliSalt, Base64.NO_WRAP);

            byte[] dogruHash = Base64.decode(
                    kayitliHash, Base64.NO_WRAP);

            byte[] girilenHash = sifreHashOlustur(sifre, salt);

            return MessageDigest.isEqual(
                    dogruHash, girilenHash);

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    // Kayıtlı kullanıcının adı
    public static String getAdSoyad(Context context) {
        return getPrefs(context).getString(
                "ad_soyad", "");
    }

    // Kayıtlı kullanıcı adını getir
    public static String getKullaniciAdi(Context context) {
        return getPrefs(context).getString(
                "kullanici_adi", "");
    }

    // Kayıtlı e-posta adresini getir
    public static String getEposta(Context context) {
        return getPrefs(context).getString(
                "eposta", "");
    }
}