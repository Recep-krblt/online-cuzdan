package com.onlinecuzdan.mainapp;

import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {
        // Konsol menüsü için argüman kontrolü
        if (args.length > 0 && args[0].equals("--console")) {
            // Konsol modu
            VeriYoneticisi<Kullanici> veriYoneticisi = new VeriYoneticisi<>();
            yukleOrnekVeriler(veriYoneticisi);
            KonsolMenusu menu = new KonsolMenusu(veriYoneticisi);
            menu.anaMenu();
        } else {
            // GUI modu (varsayılan)
            Application.launch(HelloApplication.class, args);
        }
    }

    private static void yukleOrnekVeriler(VeriYoneticisi<Kullanici> veriYoneticisi) {
        Kullanici k1 = new BireyselKullanici("Ahmet", "Yilmaz", "1234", 5000.50, "11111111111");
        veriYoneticisi.ekle(k1);

        Kullanici k2 = new KurumsalKullanici("Teknoloji Ltd.", "Sirket", "0000", 20000.0, "999000");
        veriYoneticisi.ekle(k2);
    }
}