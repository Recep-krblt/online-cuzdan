package com.onlinecuzdan.mainapp;

public class FaturaOdeme extends Islem {
    private String kurumAdi;

    public FaturaOdeme(double miktar, String aciklama, String kurumAdi) {
        super(miktar, aciklama);
        this.kurumAdi = kurumAdi;
    }

    @Override
    public void gerceklestir(Kullanici yapan) throws Exception {
        // Fatura ödemesinde komisyon yok ama bakiye kontrolü var
        yapan.bakiyeDus(miktar);

        yapan.islemEkle("Fatura Ödendi (" + kurumAdi + "): -" + miktar + " TL");
    }

    @Override
    public String logMetniOlustur() {
        return "FATURA - " + islemZamani + " - Kurum: " + kurumAdi + " - Tutar: " + miktar;
    }

    @Override
    public String getLogTuru() {
        return "FATURA_ODEME";
    }
}