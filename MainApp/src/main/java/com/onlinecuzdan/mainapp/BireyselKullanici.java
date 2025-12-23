package com.onlinecuzdan.mainapp;

public class BireyselKullanici extends Kullanici implements IKimlikDogrulama {
    private String tcNo;

    public BireyselKullanici(String ad, String soyad, String sifre, double bakiye, String tcNo) {
        super(ad, soyad, sifre, bakiye);
        this.tcNo = tcNo;
    }

    @Override
    public double komisyonHesapla(double miktar) {
        // HATA BURADAYDI: Return ifadesi eksikti.
        // Bireysel kullanıcıdan %1 komisyon alalım.
        return miktar * 0.01;
    }

    // --- EKLENEN METOT ---
    public String getTcNo() {
        return tcNo;
    }

    // IKimlikDogrulama interface implementasyonu
    @Override
    public boolean girisYap(String kullaniciAdi, String sifre) {
        return this.tcNo.equals(kullaniciAdi) && this.getSifre().equals(sifre);
    }

    @Override
    public void cikisYap() {
        // Çıkış işlemi
    }

    @Override
    public boolean kimlikDogrula(String kimlikNo) {
        // Gerçek TC kimlik doğrulama algoritması
        return TcKimlikDogrulayici.tcKimlikDogrula(kimlikNo);
    }
}