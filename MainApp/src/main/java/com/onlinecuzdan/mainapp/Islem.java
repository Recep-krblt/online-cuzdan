package com.onlinecuzdan.mainapp;

import java.time.LocalDateTime;

public abstract class Islem implements ILoglanabilir {
    protected double miktar;
    protected String aciklama;
    protected LocalDateTime islemZamani;

    public Islem(double miktar, String aciklama) {
        this.miktar = miktar;
        this.aciklama = aciklama;
        this.islemZamani = LocalDateTime.now();
    }

    public abstract void gerceklestir(Kullanici yapan) throws Exception;

    @Override
    public void logKaydet() {
        Formatlayici.logYaz(logMetniOlustur());
    }

    @Override
    public String getLogTuru() {
        return aciklama.toUpperCase();
    }
}