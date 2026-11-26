package com.example.cepsepet;

public class Urun {

    private int id;
    private String ad;
    private int adet;
    private double fiyat;
    private String kategori;

    public Urun(int id, String ad, int adet,
                double fiyat, String kategori) {

        this.id = id;
        this.ad = ad;
        this.adet = adet;
        this.fiyat = fiyat;
        this.kategori = kategori;
    }

    public int getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }

    public int getAdet() {
        return adet;
    }

    public double getFiyat() {
        return fiyat;
    }

    public String getKategori() {
        return kategori;
    }
}