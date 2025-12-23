package com.onlinecuzdan.mainapp;

public interface IKimlikDogrulama {
    boolean girisYap(String kullaniciAdi, String sifre);
    void cikisYap();
    boolean kimlikDogrula(String kimlikNo); // TC veya Vergi No doğrulama
}