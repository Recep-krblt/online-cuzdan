package com.onlinecuzdan.mainapp;

public class ParaTransferi extends Islem {
    private Kullanici alici;

    public ParaTransferi(double miktar, String aciklama, Kullanici alici) {
        super(miktar, aciklama);
        this.alici = alici;
    }

    @Override
    public void gerceklestir(Kullanici gonderen) throws Exception {
        double komisyon = gonderen.komisyonHesapla(miktar);
        double toplamDusulecek = miktar + komisyon;

        gonderen.bakiyeDus(toplamDusulecek);
        alici.bakiyeEkle(miktar);

        gonderen.islemEkle("Giden: " + miktar + " TL (Komisyon: " + komisyon + ")");
        alici.islemEkle("Gelen: " + miktar + " TL (" + gonderen.getAd() + ")");
    }

    @Override
    public String logMetniOlustur() {
        return "TRANSFER - " + islemZamani + " - Tutar: " + miktar + " - Alıcı: " + alici.getAd();
    }

    @Override
    public String getLogTuru() {
        return "PARA_TRANSFERI";
    }
}