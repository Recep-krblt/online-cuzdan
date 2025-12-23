package com.onlinecuzdan.mainapp;

public class KurumsalKullanici extends Kullanici implements IKimlikDogrulama {
    private String vergiNo;

    public KurumsalKullanici(String ad, String soyad, String sifre, double bakiye, String vergiNo) {
        super(ad, soyad, sifre, bakiye);
        this.vergiNo = vergiNo;
    }

    @Override
    public double komisyonHesapla(double miktar) {
        return 0; // Kurumsal için komisyon yok
    }

    // --- EKLENEN METOT ---
    public String getVergiNo() {
        return vergiNo;
    }

    // IKimlikDogrulama interface implementasyonu
    @Override
    public boolean girisYap(String kullaniciAdi, String sifre) {
        return this.vergiNo.equals(kullaniciAdi) && this.getSifre().equals(sifre);
    }

    @Override
    public void cikisYap() {
        // Çıkış işlemi
    }

    @Override
    public boolean kimlikDogrula(String kimlikNo) {
        // Vergi No doğrulama (10 haneli, sadece rakam)
        return kimlikNo != null && kimlikNo.length() == 10 && kimlikNo.matches("\\d+");
    }
}