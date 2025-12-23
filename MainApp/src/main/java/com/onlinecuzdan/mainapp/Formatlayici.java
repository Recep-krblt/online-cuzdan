package com.onlinecuzdan.mainapp;

import java.io.*;
import java.text.DecimalFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.util.List;

public class Formatlayici {

    // YENİ: Static alanlar (Primitive tipler: byte, short, char)
    private static final byte MAX_LOG_BOYUTU = 100; // byte kullanımı
    private static final short MAX_ISLEM_SAYISI = 1000; // short kullanımı
    private static final char PARA_BIRIMI_SEMBOL = '₺'; // char kullanımı
    
    private static final String DOSYA_YOLU = "loglar.txt";

    // Regex Desenleri
    private static final Pattern PATTERN_TUTAR = Pattern.compile(":\\s*([+-]?[\\d\\.]+)\\s*TL");
    private static final Pattern PATTERN_KOMISYON = Pattern.compile("Komisyon:\\s*([\\d\\.]+)");

    public static String paraFormatla(double miktar) {
        DecimalFormat df = new DecimalFormat("#,##0.00 TL");
        return df.format(miktar);
    }

    public static double tutarOku(String islemSatiri) {
        try {
            Matcher matcher = PATTERN_TUTAR.matcher(islemSatiri);
            if (matcher.find()) {
                return Double.parseDouble(matcher.group(1));
            }
        } catch (Exception e) {}
        return 0;
    }

    public static double komisyonOku(String islemSatiri) {
        try {
            Matcher matcher = PATTERN_KOMISYON.matcher(islemSatiri);
            if (matcher.find()) {
                return Double.parseDouble(matcher.group(1));
            }
        } catch (Exception e) {}
        return 0;
    }

    public static boolean isGelirIslemi(String islemSatiri) {
        if (islemSatiri == null) return false;
        String kucukHarf = islemSatiri.toLowerCase();
        return islemSatiri.contains("+")
                || kucukHarf.contains("gelen")
                || kucukHarf.contains("yükleme")
                || kucukHarf.contains("satış")
                || kucukHarf.contains("maaş");
    }

    public static String baslikGetir(String islemSatiri) {
        if (islemSatiri.contains(":")) {
            return islemSatiri.split(":")[0];
        }
        return "İşlem";
    }

    public static void logYaz(String mesaj) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DOSYA_YOLU, true))) {
            writer.write(mesaj);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Dosya yazma hatası: " + e.getMessage());
        }
    }

    // --- YENİ EKLENEN: DOSYA OKUMA VE WHILE DÖNGÜSÜ ---
    // (Proje şartnamesindeki BufferedReader ve while döngüsü şartını sağlar)
    public static List<String> loglariOku() {
        List<String> kayitlar = new ArrayList<>();
        File dosya = new File(DOSYA_YOLU);

        if (!dosya.exists()) return kayitlar;

        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(dosya));
            String satir;
            // while döngüsü kullanımı
            while ((satir = reader.readLine()) != null) {
                kayitlar.add(satir);
            }
        } catch (IOException e) {
            System.err.println("Okuma hatası: " + e.getMessage());
        } finally {
            // YENİ: Finally bloğu kullanımı
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Dosya kapatma hatası: " + e.getMessage());
                }
            }
        }
        return kayitlar;
    }

    // YENİ: Generic metot 1 - Wildcard kullanımı ile
    public static void tumKayitlariYazdir(List<?> liste) {
        System.out.println("=== TÜM KAYITLAR ===");
        for (Object item : liste) {
            System.out.println(item.toString());
        }
    }

    // YENİ: Generic metot 2 - Number extends wildcard
    public static <T extends Number> double sayilariTopla(List<T> sayilar) {
        double toplam = 0.0;
        for (T sayi : sayilar) {
            toplam += sayi.doubleValue();
        }
        return toplam;
    }

    // YENİ: Generic metot 3 - Super wildcard
    public static void sayilariEkle(List<? super Integer> liste, Integer deger) {
        liste.add(deger);
    }

    // YENİ: Switch-case kullanımı (4+ case)
    public static String islemTuruGetir(String islemSatiri) {
        if (islemSatiri == null || islemSatiri.isEmpty()) {
            return "Bilinmeyen";
        }
        
        String kucuk = islemSatiri.toLowerCase();
        String tur;
        
        // Koşullu işleç (?:) kullanımı
        tur = kucuk.contains("transfer") ? "TRANSFER" :
              kucuk.contains("fatura") ? "FATURA" :
              kucuk.contains("kripto") ? "KRIPTO" :
              kucuk.contains("banka") ? "BANKA" : "DIGER";
        
        // Switch-case kullanımı
        switch (tur) {
            case "TRANSFER":
                return "Para Transferi";
            case "FATURA":
                return "Fatura Ödemesi";
            case "KRIPTO":
                return "Kripto İşlemi";
            case "BANKA":
                return "Banka İşlemi";
            default:
                return "Diğer İşlem";
        }
    }

    // YENİ: Do-while döngüsü kullanımı
    public static List<String> loglariOkuDoWhile() {
        List<String> kayitlar = new ArrayList<>();
        File dosya = new File(DOSYA_YOLU);
        
        if (!dosya.exists()) return kayitlar;
        
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(dosya));
            String satir;
            // do-while döngüsü kullanımı
            do {
                satir = reader.readLine();
                if (satir != null) {
                    kayitlar.add(satir);
                }
            } while (satir != null);
        } catch (IOException e) {
            System.err.println("Okuma hatası: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.err.println("Dosya kapatma hatası: " + e.getMessage());
                }
            }
        }
        return kayitlar;
    }

    // YENİ: Çoklu catch yapısı
    public static Double stringToDouble(String deger) {
        try {
            return Double.parseDouble(deger);
        } catch (NumberFormatException e) {
            System.err.println("Sayı formatı hatası: " + e.getMessage());
            return 0.0;
        } catch (NullPointerException e) {
            System.err.println("Null değer hatası: " + e.getMessage());
            return 0.0;
        } catch (Exception e) {
            System.err.println("Genel hata: " + e.getMessage());
            return 0.0;
        }
    }

    // YENİ: Wrapper sınıfları kullanımı
    public static Boolean pozitifMi(Double deger) {
        if (deger == null) {
            return Boolean.FALSE;
        }
        return deger > 0 ? Boolean.TRUE : Boolean.FALSE;
    }

    // YENİ: Wrapper sınıf kullanımı - Integer
    public static Integer yasHesapla(java.time.LocalDate dogumTarihi) {
        if (dogumTarihi == null) {
            return Integer.valueOf(0);
        }
        return Integer.valueOf((int) java.time.temporal.ChronoUnit.YEARS.between(dogumTarihi, java.time.LocalDate.now()));
    }
}