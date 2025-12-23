package com.onlinecuzdan.mainapp;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map;
import java.util.Set;

public class VeriYoneticisi<T> {
    // YENİ: Static alan
    private static int toplamKayitSayisi = 0;
    
    private List<T> veriListesi;
    // YENİ: TreeMap kullanımı (sıralı kullanıcı listesi için)
    private TreeMap<String, T> siralanmisVeriler;
    // YENİ: TreeSet kullanımı (benzersiz ID'ler için)
    private TreeSet<String> benzersizIdler;

    public VeriYoneticisi() {
        this.veriListesi = new ArrayList<>();
        this.siralanmisVeriler = new TreeMap<>();
        this.benzersizIdler = new TreeSet<>();
    }

    public void ekle(T veri) {
        veriListesi.add(veri);
        toplamKayitSayisi++; // Static alan kullanımı
        
        // TreeMap'e ekleme (String key ile)
        if (veri instanceof Kullanici) {
            Kullanici k = (Kullanici) veri;
            String key = k.getAd() + "_" + k.getSoyad();
            siralanmisVeriler.put(key, veri);
        }
    }

    public List<T> getListe() {
        return veriListesi;
    }

    // YENİ: TreeMap'ten sıralı veri getirme
    public TreeMap<String, T> getSiralanmisVeriler() {
        return siralanmisVeriler;
    }

    // YENİ: TreeSet'e ID ekleme
    public void benzersizIdEkle(String id) {
        benzersizIdler.add(id);
    }

    // YENİ: TreeSet'ten ID kontrolü
    public boolean idVarMi(String id) {
        return benzersizIdler.contains(id);
    }

    // YENİ: Static metot
    public static int getToplamKayitSayisi() {
        return toplamKayitSayisi;
    }

    public Kullanici kullaniciBul(String ad) {
        for (T t : veriListesi) {
            if (t instanceof Kullanici) {
                Kullanici k = (Kullanici) t;
                if (k.getAd().equalsIgnoreCase(ad)) {
                    return k;
                }
            }
        }
        return null;
    }
}