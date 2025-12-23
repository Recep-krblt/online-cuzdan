package com.onlinecuzdan.mainapp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Kullanici {
    // YENİ: Static alan
    private static int toplamKullaniciSayisi = 0;
    
    private String ad;
    private String soyad;
    private String sifre;
    protected double bakiye;
    private LocalDate kayitTarihi;
    private List<String> islemGecmisi;

    // Listeler
    private List<String> bankaHesaplari;
    private List<String> planliOdemeler;
    private List<String> kriptoVarliklar;

    // YENİ: Profil Fotoğrafı Yolu
    private String profilFotoYolu;

    public Kullanici(String ad, String soyad, String sifre, double bakiye) {
        this.ad = ad;
        this.soyad = soyad;
        this.sifre = sifre;
        this.bakiye = bakiye;
        this.kayitTarihi = LocalDate.now();
        this.islemGecmisi = new ArrayList<>();
        this.bankaHesaplari = new ArrayList<>();
        this.planliOdemeler = new ArrayList<>();
        this.kriptoVarliklar = new ArrayList<>();
        this.profilFotoYolu = null; // Başlangıçta boş
        toplamKullaniciSayisi++; // Static alan kullanımı
    }

    // YENİ: Static metot
    public static int getToplamKullaniciSayisi() {
        return toplamKullaniciSayisi;
    }

    public abstract double komisyonHesapla(double miktar);

    public void bakiyeEkle(double miktar) {
        this.bakiye += miktar;
    }

    public void bakiyeDus(double miktar) throws YetersizBakiyeException {
        if (miktar > this.bakiye) {
            throw new YetersizBakiyeException("Bakiye yetersiz! Mevcut: " + this.bakiye);
        }
        this.bakiye -= miktar;
    }

    public void islemEkle(String aciklama) {
        this.islemGecmisi.add(aciklama);
    }

    public void bankaEkle(String bankaAdi, String iban, double bakiye) {
        this.bankaHesaplari.add(bankaAdi + "|" + iban + "|" + bakiye);
    }

    public void bankaSil(int index) {
        if(index >= 0 && index < bankaHesaplari.size()) {
            bankaHesaplari.remove(index);
        }
    }

    public void planliOdemeEkle(String tarih, String aciklama, double tutar) {
        this.planliOdemeler.add(tarih + "|" + aciklama + "|" + tutar);
    }

    public void kriptoGuncelle(String sembol, double miktar) {
        for(int i=0; i<kriptoVarliklar.size(); i++) {
            String[] parts = kriptoVarliklar.get(i).split("\\|");
            if(parts[0].equals(sembol)) {
                double mevcut = Double.parseDouble(parts[1]);
                double yeniMiktar = mevcut + miktar;
                if(yeniMiktar < 0) yeniMiktar = 0;
                kriptoVarliklar.set(i, sembol + "|" + yeniMiktar);
                return;
            }
        }
        if(miktar > 0) kriptoVarliklar.add(sembol + "|" + miktar);
    }

    public double getKriptoVarlik(String sembol) {
        for(String k : kriptoVarliklar) {
            String[] parts = k.split("\\|");
            if(parts[0].equals(sembol)) return Double.parseDouble(parts[1]);
        }
        return 0.0;
    }

    public double getToplamGelir() {
        double toplam = 0;

        // 1. İşlem geçmişinden gelen gelirleri topla
        for (String islem : islemGecmisi) {
            if (Formatlayici.isGelirIslemi(islem)) {
                toplam += Math.abs(Formatlayici.tutarOku(islem));
            }
        }

        // 2. Banka hesaplarındaki paraları da 'Gelir/Varlık' olarak grafiğe ekle
        for (String banka : bankaHesaplari) {
            try {
                // Format: BankaAdı|IBAN|Bakiye
                String[] parts = banka.split("\\|");
                if (parts.length >= 3) {
                    toplam += Double.parseDouble(parts[2]);
                }
            } catch (Exception e) {
                // Hata olursa bu bankayı atla
            }
        }

        return toplam;
    }

    public double getToplamGider() {
        double toplam = 0;
        for (String islem : islemGecmisi) {
            if (!Formatlayici.isGelirIslemi(islem)) {
                toplam += Math.abs(Formatlayici.tutarOku(islem));
            }
        }
        return toplam;
    }

    public double getToplamKomisyon() {
        double toplam = 0;
        for (String islem : islemGecmisi) {
            toplam += Formatlayici.komisyonOku(islem);
        }
        return toplam;
    }

    public String getAd() { return ad; }
    public String getSoyad() { return soyad; }
    public String getSifre() { return sifre; }
    public double getBakiye() { return bakiye; }
    public List<String> getIslemGecmisi() { return islemGecmisi; }
    public List<String> getBankaHesaplari() { return bankaHesaplari; }
    public List<String> getPlanliOdemeler() { return planliOdemeler; }
    public List<String> getKriptoVarliklar() { return kriptoVarliklar; }

    // Profil Fotoğrafı Metotları
    public String getProfilFotoYolu() { return profilFotoYolu; }
    public void setProfilFotoYolu(String yol) { this.profilFotoYolu = yol; }

    // Profil güncelleme simülasyonu için setterlar
    public void setAd(String ad) { this.ad = ad; }
    public void setSifre(String sifre) { this.sifre = sifre; }
}