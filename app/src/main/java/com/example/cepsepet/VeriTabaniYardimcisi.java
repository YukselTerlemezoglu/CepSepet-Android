package com.example.cepsepet;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class VeriTabaniYardimcisi extends SQLiteOpenHelper {

    private static final String VERITABANI_ADI = "cepsepet.db";
    private static final int VERITABANI_SURUMU = 1;

    public static final String TABLO_URUNLER = "urunler";

    public VeriTabaniYardimcisi(Context context) {
        super(context, VERITABANI_ADI, null, VERITABANI_SURUMU);
    }

    // Veritabanı ilk kez oluşturulduğunda çalışır
    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE " + TABLO_URUNLER + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "urun_adi TEXT NOT NULL, " +
                "adet INTEGER NOT NULL, " +
                "fiyat REAL NOT NULL, " +
                "kategori TEXT NOT NULL)";

        db.execSQL(sql);

        // Başlangıç için 10 örnek ürün
        ornekUrunleriEkle(db);
    }

    // İlk ürünleri veritabanına ekle
    private void ornekUrunleriEkle(SQLiteDatabase db) {

        urunEkleIlk(db, "Kablosuz Mouse", 20, 450.00, "Aksesuar");
        urunEkleIlk(db, "Mekanik Klavye", 15, 1200.00, "Aksesuar");
        urunEkleIlk(db, "Bluetooth Kulaklık", 12, 750.00, "Ses");
        urunEkleIlk(db, "Oyuncu Monitörü", 8, 5500.00, "Monitör");
        urunEkleIlk(db, "USB Bellek 64GB", 30, 250.00, "Depolama");
        urunEkleIlk(db, "Laptop Standı", 18, 400.00, "Aksesuar");
        urunEkleIlk(db, "Web Kamera", 10, 950.00, "Kamera");
        urunEkleIlk(db, "Harici SSD 1TB", 7, 2800.00, "Depolama");
        urunEkleIlk(db, "Gaming Mousepad", 25, 300.00, "Aksesuar");
        urunEkleIlk(db, "USB-C Hub", 14, 650.00, "Aksesuar");
    }

    // Başlangıç ürününü ekleyen yardımcı metot
    private void urunEkleIlk(SQLiteDatabase db,
                             String ad,
                             int adet,
                             double fiyat,
                             String kategori) {

        ContentValues values = new ContentValues();

        values.put("urun_adi", ad);
        values.put("adet", adet);
        values.put("fiyat", fiyat);
        values.put("kategori", kategori);

        db.insertOrThrow(TABLO_URUNLER, null, values);
    }

    // Veritabanında kaç ürün var?
    public int urunSayisiniGetir() {

        SQLiteDatabase db = getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + TABLO_URUNLER,
                null)) {

            if (cursor.moveToFirst()) {
                return cursor.getInt(0);
            }

            return 0;
        }
    }

    // Yeni ürün ekle
    public long urunEkle(String ad, int adet,
                         double fiyat, String kategori) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("urun_adi", ad);
        values.put("adet", adet);
        values.put("fiyat", fiyat);
        values.put("kategori", kategori);

        return db.insert(TABLO_URUNLER, null, values);
    }

    // Var olan ürünü güncelle
    public int urunGuncelle(int id, String ad, int adet,
                            double fiyat, String kategori) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("urun_adi", ad);
        values.put("adet", adet);
        values.put("fiyat", fiyat);
        values.put("kategori", kategori);

        return db.update(
                TABLO_URUNLER,
                values,
                "id = ?",
                new String[]{String.valueOf(id)}
        );
    }

    // Ürünü sil
    public int urunSil(int id) {

        SQLiteDatabase db = getWritableDatabase();

        return db.delete(
                TABLO_URUNLER,
                "id = ?",
                new String[]{String.valueOf(id)}
        );
    }

    // Veritabanı sürümü değişirse çalışır
    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLO_URUNLER);
        onCreate(db);
    }

    // SQLite'taki bütün ürünleri liste olarak getir
    public ArrayList<Urun> urunleriGetir() {

        ArrayList<Urun> urunListesi = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        String sql = "SELECT * FROM urunler ORDER BY id ASC";

        try (Cursor cursor = db.rawQuery(sql, null)) {

            int idIndex = cursor.getColumnIndexOrThrow("id");
            int adIndex = cursor.getColumnIndexOrThrow("urun_adi");
            int adetIndex = cursor.getColumnIndexOrThrow("adet");
            int fiyatIndex = cursor.getColumnIndexOrThrow("fiyat");
            int kategoriIndex = cursor.getColumnIndexOrThrow("kategori");

            while (cursor.moveToNext()) {

                int id = cursor.getInt(idIndex);
                String ad = cursor.getString(adIndex);
                int adet = cursor.getInt(adetIndex);
                double fiyat = cursor.getDouble(fiyatIndex);
                String kategori = cursor.getString(kategoriIndex);

                Urun urun = new Urun(
                        id, ad, adet, fiyat, kategori);

                urunListesi.add(urun);
            }
        }

        return urunListesi;
    }
}