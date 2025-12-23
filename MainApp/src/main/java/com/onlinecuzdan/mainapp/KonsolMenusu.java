package com.onlinecuzdan.mainapp;

import java.util.Scanner;

/**
 * Konsol tabanlı menü sistemi
 * Proje gereksinimlerindeki 8+ maddeli menü şartını karşılar
 */
public class KonsolMenusu {
    private VeriYoneticisi<Kullanici> veriYoneticisi;
    private Kullanici aktifKullanici;
    private Scanner scanner;

    public KonsolMenusu(VeriYoneticisi<Kullanici> veriYoneticisi) {
        this.veriYoneticisi = veriYoneticisi;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Ana menü döngüsü - do-while kullanımı
     */
    public void anaMenu() {
        int secim;
        do {
            System.out.println("\n=== ONLINE CÜZDAN - ANA MENÜ ===");
            System.out.println("1. Giriş Yap");
            System.out.println("2. Kayıt Ol");
            System.out.println("3. Para Transferi");
            System.out.println("4. Fatura Öde");
            System.out.println("5. Bakiye Sorgula");
            System.out.println("6. İşlem Geçmişi");
            System.out.println("7. Profil Ayarları");
            System.out.println("8. Çıkış");
            System.out.print("Seçiminiz (1-8): ");
            
            try {
                secim = Integer.parseInt(scanner.nextLine().trim());
                
                // Switch-case kullanımı (4+ case)
                switch (secim) {
                    case 1:
                        girisYap();
                        break;
                    case 2:
                        kayitOl();
                        break;
                    case 3:
                        paraTransferi();
                        break;
                    case 4:
                        faturaOde();
                        break;
                    case 5:
                        bakiyeSorgula();
                        break;
                    case 6:
                        islemGecmisi();
                        break;
                    case 7:
                        profilAyarlari();
                        break;
                    case 8:
                        System.out.println("Çıkış yapılıyor...");
                        break;
                    default:
                        System.out.println("Geçersiz seçim! Lütfen 1-8 arası bir sayı girin.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Hata: Lütfen geçerli bir sayı girin!");
                secim = 0; // Döngüyü devam ettir
            } catch (Exception e) {
                System.out.println("Bir hata oluştu: " + e.getMessage());
                secim = 0;
            }
        } while (secim != 8);
    }

    private void girisYap() {
        if (aktifKullanici != null) {
            System.out.println("Zaten giriş yapmışsınız!");
            return;
        }

        System.out.print("TC/Vergi No: ");
        String kimlik = scanner.nextLine().trim();
        System.out.print("Şifre: ");
        String sifre = scanner.nextLine().trim();

        // Koşullu işleç (?:) kullanımı
        String sonuc = (kimlik.isEmpty() || sifre.isEmpty()) ? 
            "Kullanıcı adı veya şifre boş olamaz!" : 
            "Giriş başarısız!";

        if (kimlik.isEmpty() || sifre.isEmpty()) {
            System.out.println(sonuc);
            return;
        }

        for (Kullanici k : veriYoneticisi.getListe()) {
            String kullaniciId = "";
            if (k instanceof BireyselKullanici) {
                kullaniciId = ((BireyselKullanici) k).getTcNo();
            } else if (k instanceof KurumsalKullanici) {
                kullaniciId = ((KurumsalKullanici) k).getVergiNo();
            }

            if (kullaniciId.equals(kimlik) && k.getSifre().equals(sifre)) {
                aktifKullanici = k;
                System.out.println("Giriş başarılı! Hoş geldiniz " + k.getAd() + " " + k.getSoyad());
                return;
            }
        }

        System.out.println("Bilgiler uyuşmuyor, tekrar deneyin.");
    }

    private void kayitOl() {
        System.out.print("Ad: ");
        String ad = scanner.nextLine().trim();
        System.out.print("Soyad: ");
        String soyad = scanner.nextLine().trim();
        System.out.print("Şifre: ");
        String sifre = scanner.nextLine().trim();
        System.out.print("Kullanıcı Tipi (1: Bireysel, 2: Kurumsal): ");
        String tip = scanner.nextLine().trim();
        System.out.print(tip.equals("1") ? "TC No: " : "Vergi No: ");
        String kimlik = scanner.nextLine().trim();

        if (ad.isEmpty() || soyad.isEmpty() || sifre.isEmpty() || kimlik.isEmpty()) {
            System.out.println("Lütfen tüm alanları doldurunuz!");
            return;
        }

        try {
            Kullanici yeni = tip.equals("1") ?
                new BireyselKullanici(ad, soyad, sifre, 0.0, kimlik) :
                new KurumsalKullanici(ad, soyad, sifre, 0.0, kimlik);
            
            veriYoneticisi.ekle(yeni);
            System.out.println("Kayıt başarılı!");
        } catch (Exception e) {
            System.out.println("Kayıt hatası: " + e.getMessage());
        }
    }

    private void paraTransferi() {
        if (aktifKullanici == null) {
            System.out.println("Önce giriş yapmalısınız!");
            return;
        }

        System.out.print("Alıcı TC/Vergi No: ");
        String aliciId = scanner.nextLine().trim();
        System.out.print("Tutar: ");
        String tutarStr = scanner.nextLine().trim();

        try {
            double tutar = Double.parseDouble(tutarStr);
            if (tutar <= 0) {
                System.out.println("Tutar pozitif olmalıdır!");
                return;
            }

            Kullanici alici = null;
            for (Kullanici k : veriYoneticisi.getListe()) {
                String kullaniciId = "";
                if (k instanceof BireyselKullanici) {
                    kullaniciId = ((BireyselKullanici) k).getTcNo();
                } else if (k instanceof KurumsalKullanici) {
                    kullaniciId = ((KurumsalKullanici) k).getVergiNo();
                }

                if (kullaniciId.equals(aliciId)) {
                    alici = k;
                    break;
                }
            }

            if (alici == null) {
                System.out.println("Alıcı bulunamadı!");
                return;
            }

            Islem islem = new ParaTransferi(tutar, "Transfer", alici);
            islem.gerceklestir(aktifKullanici);
            islem.logKaydet();
            System.out.println("Transfer başarılı!");
        } catch (YetersizBakiyeException e) {
            System.out.println("Hata: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Transfer hatası: " + e.getMessage());
        }
    }

    private void faturaOde() {
        if (aktifKullanici == null) {
            System.out.println("Önce giriş yapmalısınız!");
            return;
        }

        System.out.print("Fatura Türü (Elektrik/Su/İnternet): ");
        String tur = scanner.nextLine().trim();
        System.out.print("Tutar: ");
        String tutarStr = scanner.nextLine().trim();

        try {
            double tutar = Double.parseDouble(tutarStr);
            if (tutar <= 0) {
                System.out.println("Tutar pozitif olmalıdır!");
                return;
            }

            Islem islem = new FaturaOdeme(tutar, "Fatura", tur);
            islem.gerceklestir(aktifKullanici);
            islem.logKaydet();
            System.out.println("Fatura ödendi!");
        } catch (YetersizBakiyeException e) {
            System.out.println("Hata: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Fatura ödeme hatası: " + e.getMessage());
        }
    }

    private void bakiyeSorgula() {
        if (aktifKullanici == null) {
            System.out.println("Önce giriş yapmalısınız!");
            return;
        }

        System.out.println("Bakiyeniz: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()));
    }

    private void islemGecmisi() {
        if (aktifKullanici == null) {
            System.out.println("Önce giriş yapmalısınız!");
            return;
        }

        System.out.println("\n=== İŞLEM GEÇMİŞİ ===");
        for (String islem : aktifKullanici.getIslemGecmisi()) {
            System.out.println("- " + islem);
        }
        if (aktifKullanici.getIslemGecmisi().isEmpty()) {
            System.out.println("Henüz işlem yapılmamış.");
        }
    }

    private void profilAyarlari() {
        if (aktifKullanici == null) {
            System.out.println("Önce giriş yapmalısınız!");
            return;
        }

        System.out.println("Profil Bilgileri:");
        System.out.println("Ad: " + aktifKullanici.getAd());
        System.out.println("Soyad: " + aktifKullanici.getSoyad());
        System.out.println("Bakiye: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()));
    }
}



