package com.onlinecuzdan.mainapp;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;

public class HelloApplication extends Application {

    // --- 1. AYARLAR VE SABİTLER ---
    private final String renkArkaPlan = "#0A0E27"; // Daha koyu mavi-siyah
    private final String renkPanel = "#1A1F3A"; // Mavi tonlu panel
    private final String renkSari = "#FFD700"; // Altın sarı
    private final String renkYaziSilik = "#F0F2F5";
    private final String renkYaziBeyaz = "#FFFFFF";

    // Yeni Renkler - Daha Albenili
    private final String renkGradient1 = "#667EEA"; // Mor-mavi
    private final String renkGradient2 = "#764BA2"; // Mor
    private final String renkGradient3 = "#F093FB"; // Pembe
    private final String renkGradient4 = "#4FACFE"; // Açık mavi
    private final String renkBasari = "#00E676"; // Yeşil
    private final String renkUyari = "#FFB74D"; // Turuncu
    private final String renkHata = "#FF5252"; // Kırmızı
    private final String renkBilgi = "#42A5F5"; // Mavi

    // Grafik Renkleri - Daha açık ve canlı renkler
    private final String renkGelir = "#00FF88"; // Daha açık yeşil
    private final String renkGider = "#FF6B6B"; // Daha açık kırmızı
    private final String renkKomisyon = "#FFB84D"; // Daha açık turuncu
    private final String renkVarlikNakit = "#4FC3F7"; // Daha açık mavi
    private final String renkVarlikBanka = "#BA68C8"; // Daha açık mor
    private final String renkVarlikKripto = "#4DB6AC"; // Daha açık turkuaz

    // Piyasa Fiyatları (Canlı Kur Simülasyonu)
    private final double kurDolar = 36.50;
    private final double fiyatBtcUsd = 98500.0;
    private final double fiyatEthUsd = 3200.0;
    private final double fiyatXauUsd = 2650.0;
    private final double fiyatXagUsd = 31.50;

    // Stiller (CSS) - Geliştirilmiş ve Renkli
    private final String stilButonSidebar = "-fx-background-color: transparent; -fx-text-fill: " + renkYaziSilik + "; -fx-alignment: CENTER_LEFT; -fx-font-size: 15px; -fx-padding: 12 25; -fx-cursor: hand;";
    private final String stilButonSidebarHover = "-fx-background-color: rgba(102,126,234,0.15); -fx-text-fill: " + renkGradient3 + "; -fx-alignment: CENTER_LEFT; -fx-font-size: 15px; -fx-padding: 12 25; -fx-cursor: hand; -fx-background-radius: 10; -fx-border-color: rgba(102,126,234,0.3); -fx-border-width: 0 0 0 3;";
    private final String stilButonSidebarAktif = "-fx-background-color: linear-gradient(to right, " + renkGradient1 + ", " + renkGradient2 + "); -fx-text-fill: white; -fx-alignment: CENTER_LEFT; -fx-font-size: 15px; -fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 12 25; -fx-cursor: hand; -fx-effect: dropshadow(three-pass-box, rgba(102,126,234,0.5), 8, 0, 0, 3);";
    private final String stilKart = "-fx-background-color: linear-gradient(to bottom right, " + renkPanel + ", #252840); -fx-background-radius: 20; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 15, 0, 0, 8); -fx-border-color: rgba(102,126,234,0.3); -fx-border-width: 1; -fx-border-radius: 20; -fx-padding: 25;";
    private final String stilInput = "-fx-background-color: linear-gradient(to bottom, #2A2F4A, #1F2438); -fx-text-fill: white; -fx-background-radius: 12; -fx-prompt-text-fill: #8A92B0; -fx-font-size: 14px; -fx-padding: 14 18; -fx-border-color: rgba(102,126,234,0.2); -fx-border-width: 1.5; -fx-border-radius: 12;";
    private final String stilInputFocused = "-fx-background-color: linear-gradient(to bottom, #3A3F5A, #2F3448); -fx-border-color: " + renkGradient1 + "; -fx-border-width: 2; -fx-effect: dropshadow(three-pass-box, rgba(102,126,234,0.4), 5, 0, 0, 2);";
    private final String stilButonAksiyon = "-fx-background-color: linear-gradient(to right, " + renkSari + ", #FFC107); -fx-text-fill: #1A1A1A; -fx-font-weight: bold; -fx-background-radius: 12; -fx-cursor: hand; -fx-font-size: 15px; -fx-padding: 14 30; -fx-effect: dropshadow(three-pass-box, rgba(255,215,0,0.5), 8, 0, 0, 4);";
    private final String stilButonAksiyonHover = "-fx-background-color: linear-gradient(to right, #FFE082, " + renkSari + "); -fx-effect: dropshadow(three-pass-box, rgba(255,215,0,0.7), 12, 0, 0, 6);";
    private final String stilButonSil = "-fx-background-color: linear-gradient(to right, #FF5252, #E53935); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand; -fx-font-size: 13px; -fx-padding: 8 15; -fx-effect: dropshadow(three-pass-box, rgba(255,82,82,0.4), 5, 0, 0, 2);";

    // --- UYGULAMA DEĞİŞKENLERİ ---
    private VeriYoneticisi<Kullanici> veriYoneticisi = new VeriYoneticisi<>();
    private final String paraBirimi = "TL";
    private Kullanici aktifKullanici;

    // Benzersiz ID kontrolü için HashSet
    private Set<String> kayitliKimlikler = new HashSet<>();

    // 2 Boyutlu Dizi (Menü İsimleri ve İkonları için)
    private final String[][] menuOgeListesi = {
            {"Dashboard / Varlıklar", "📊"},
            {"Transfer & Ödemeler", "💸"},
            {"Profil Ayarları", "👤"},
            {"İşlem Geçmişi", "📜"},
            {"Banka Hesapları", "🏦"},
            {"Kripto & Emtia", "₿"},
            {"Admin Paneli", "🛠"},
            {"Çıkış Yap", "🚪"}
    };

    private Label etiketToplamVarlik;
    private VBox islemGecmisiKonteyner;

    private PieChart gelirGiderGrafik;
    private PieChart varlikGrafik;
    private CheckBox kutuDetayliGelir;

    private VBox bankaListesiKonteyner;
    private VBox bildirimListesiKonteyner;
    private VBox kriptoListesiKonteyner;
    private VBox varlikDetaylariListesi;

    private Circle profilAvatar;
    private Circle adminPanelAvatar;
    private TableView<Kullanici> adminTablosu;

    private BorderPane anaLayout;
    private VBox dashboardGorunum;
    private VBox walletGorunum;
    private VBox profilGorunum;
    private VBox bankaHesaplariGorunum;
    private VBox kriptoGorunum;
    private VBox islemGecmisiGorunum;
    private BorderPane adminGorunum;

    private Scene girisSahne, kayitSahne, anaSahne;
    private Stage anaPencere;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        this.anaPencere = primaryStage;
        primaryStage.setTitle("Online Cüzdan v10.0 - Full Requirements");

        yukleOrnekVeriler();

        olusturGirisEkrani();
        olusturKayitEkrani();

        primaryStage.setScene(girisSahne);
        primaryStage.show();
    }

    private void yukleOrnekVeriler() {
        // Admin Kullanıcı (Tip: 0) - TC: 0, Şifre: Admin123!
        BireyselKullanici adminUser = new BireyselKullanici("Admin", "User", "Admin123!", 0.0, "0");
        adminUser.bakiyeEkle(100000.00);
        adminUser.bankaEkle("Merkez Bankası", "TR000000000000000000000000", 50000.0);
        adminUser.kriptoGuncelle("BTC", 0.1);
        adminUser.kriptoGuncelle("ETH", 5.0);
        ekleVeKaydet(adminUser);

        // Deneme Bireysel Kullanıcı 1 - Ahmet Yılmaz (Tip: 1)
        // Geçerli TC oluştur (ilk 9 hane: 123456789) -> Sonuç: 12345678905
        String tc1 = TcKimlikDogrulayici.gecerliTcOlustur("123456789");
        BireyselKullanici k1 = new BireyselKullanici("Ahmet", "Yilmaz", "Ahmet123!", 5000.50, tc1);
        k1.planliOdemeEkle("25.12.2025", "Netflix", 350.0);
        k1.planliOdemeEkle("01.01.2026", "Kira", 5000.0);
        k1.bankaEkle("Ziraat Bankası", "TR560001234567890123456789", 1500.0);
        k1.bankaEkle("İş Bankası", "TR330006100519786457841326", 2500.0);
        k1.kriptoGuncelle("BTC", 0.005);
        k1.kriptoGuncelle("ETH", 0.5);
        k1.kriptoGuncelle("XAU", 2.0);
        k1.kriptoGuncelle("USD", 1000.0);
        ekleVeKaydet(k1);

        // Deneme Bireysel Kullanıcı 2 - Ayşe Demir (Tip: 1)
        // Geçerli TC oluştur (ilk 9 hane: 987654321) -> Sonuç: 98765432105
        String tc2 = TcKimlikDogrulayici.gecerliTcOlustur("987654321");
        BireyselKullanici k2 = new BireyselKullanici("Ayşe", "Demir", "Ayse123!", 10000.0, tc2);
        k2.planliOdemeEkle("15.01.2026", "Elektrik", 250.0);
        k2.bankaEkle("Garanti Bankası", "TR620006200000000012345678", 5000.0);
        k2.kriptoGuncelle("BTC", 0.01);
        k2.kriptoGuncelle("XAG", 10.0);
        ekleVeKaydet(k2);

        // Deneme Kurumsal Kullanıcı 1 - Teknoloji Ltd. (Tip: 2)
        // Vergi No: 1234567890, Şifre: Sirket123!
        KurumsalKullanici k3 = new KurumsalKullanici("Teknoloji Ltd.", "Şti", "Sirket123!", 20000.0, "1234567890");
        k3.planliOdemeEkle("30.12.2025", "Maaş Ödemeleri", 50000.0);
        k3.bankaEkle("Yapı Kredi", "TR640006701000000001234567", 15000.0);
        k3.kriptoGuncelle("BTC", 0.1);
        k3.kriptoGuncelle("ETH", 10.0);
        ekleVeKaydet(k3);

        // Deneme Kurumsal Kullanıcı 2 - Gıda A.Ş. (Tip: 2)
        // Vergi No: 9876543210, Şifre: Gida123!
        KurumsalKullanici k4 = new KurumsalKullanici("Gıda A.Ş.", "Şirket", "Gida123!", 5000.0, "9876543210");
        k4.bankaEkle("Akbank", "TR330004600000000000123456", 3000.0);
        ekleVeKaydet(k4);
    }

    // Yardımcı: Hem listeye ekler hem de kimlik setine (HashSet)
    private void ekleVeKaydet(Kullanici k) {
        veriYoneticisi.ekle(k);
        if(k instanceof BireyselKullanici) kayitliKimlikler.add(((BireyselKullanici) k).getTcNo());
        else if(k instanceof KurumsalKullanici) kayitliKimlikler.add(((KurumsalKullanici) k).getVergiNo());
    }

    // --- GİRİŞ / KAYIT EKRANLARI ---
    private void olusturGirisEkrani() {
        // Ana container - Gradient arka plan
        VBox kok = new VBox(25);
        kok.setStyle("-fx-background-color: linear-gradient(to bottom right, " + renkArkaPlan + ", #1A1F3A, " + renkArkaPlan + ");");
        kok.setAlignment(Pos.CENTER);
        kok.setPadding(new Insets(50));

        // Logo ve Başlık Bölümü
        VBox baslikBolumu = new VBox(10);
        baslikBolumu.setAlignment(Pos.CENTER);

        Label logo = new Label("💳");
        logo.setStyle("-fx-font-size: 64px;");

        Label baslik = new Label("Online Cüzdan");
        baslik.setTextFill(Color.web(renkSari));
        baslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));
        baslik.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(255,215,0,0.6), 10, 0, 0, 3);");

        Label altBaslik = new Label("Finansal işlemleriniz için güvenli platform");
        altBaslik.setTextFill(Color.web(renkYaziSilik));
        altBaslik.setFont(Font.font("Segoe UI", 14));

        baslikBolumu.getChildren().addAll(logo, baslik, altBaslik);

        // Giriş Formu Kartı
        VBox girisKarti = new VBox(20);
        girisKarti.setStyle(stilKart);
        girisKarti.setPadding(new Insets(40, 50, 40, 50));
        girisKarti.setMaxWidth(420);
        girisKarti.setMinWidth(400);

        Label formBaslik = new Label("🔐 Giriş Yap");
        formBaslik.setTextFill(Color.WHITE);
        formBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        formBaslik.setAlignment(Pos.CENTER);

        // Kimlik Alanı
        VBox kimlikKonteyner = new VBox(5);
        Label kimlikEtiket = new Label("👤 Kimlik Numarası");
        kimlikEtiket.setTextFill(Color.web(renkYaziSilik));
        kimlikEtiket.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));

        TextField kimlikAlani = new TextField();
        kimlikAlani.setPromptText("Örn: 0 (Admin), 12345678950 (Ahmet), 1234567890 (Kurumsal)");
        kimlikAlani.setStyle(stilInput);
        kimlikAlani.setPrefWidth(340);
        kimlikAlani.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal) kimlikAlani.setStyle(stilInput + " " + stilInputFocused);
            else kimlikAlani.setStyle(stilInput);
        });

        Label kimlikYardim = new Label("💡 Admin: 0 | Bireysel: TC No (11 hane) | Kurumsal: Vergi No (10 hane)\nÖrnek: Ahmet için 12345678950, Ayşe için 98765432150");
        kimlikYardim.setTextFill(Color.web(renkBilgi));
        kimlikYardim.setFont(Font.font("Segoe UI", 10));
        kimlikYardim.setWrapText(true);
        kimlikKonteyner.getChildren().addAll(kimlikEtiket, kimlikAlani, kimlikYardim);

        // Şifre Alanı
        VBox sifreKonteyner = new VBox(5);
        Label sifreEtiket = new Label("🔒 Şifre");
        sifreEtiket.setTextFill(Color.web(renkYaziSilik));
        sifreEtiket.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));

        PasswordField sifreAlani = new PasswordField();
        sifreAlani.setPromptText("Şifrenizi girin");
        sifreAlani.setStyle(stilInput);
        sifreAlani.setPrefWidth(340);
        sifreAlani.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal) sifreAlani.setStyle(stilInput + " " + stilInputFocused);
            else sifreAlani.setStyle(stilInput);
        });

        Label sifreYardim = new Label("💡 Deneme kullanıcıları için: Admin123!, Ahmet123!, Ayse123! vb.");
        sifreYardim.setTextFill(Color.web(renkBilgi));
        sifreYardim.setFont(Font.font("Segoe UI", 10));
        sifreYardim.setWrapText(true);
        sifreKonteyner.getChildren().addAll(sifreEtiket, sifreAlani, sifreYardim);

        // Giriş Butonu
        Button butonGiris = new Button("🚀 Giriş Yap");
        butonGiris.setStyle(stilButonAksiyon);
        butonGiris.setPrefWidth(340);
        butonGiris.setPrefHeight(45);
        butonGiris.setOnMouseEntered(e -> butonGiris.setStyle(stilButonAksiyon + " " + stilButonAksiyonHover));
        butonGiris.setOnMouseExited(e -> butonGiris.setStyle(stilButonAksiyon));

        // Kayıt Butonu
        Button butonKayit = new Button("✨ Yeni Hesap Oluştur");
        butonKayit.setStyle("-fx-background-color: transparent; -fx-text-fill: " + renkGradient1 + "; -fx-underline: true; -fx-font-size: 14px; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 10;");
        butonKayit.setOnMouseEntered(e -> butonKayit.setStyle("-fx-background-color: rgba(102,126,234,0.1); -fx-text-fill: " + renkGradient3 + "; -fx-underline: true; -fx-font-size: 14px; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 10; -fx-background-radius: 8;"));
        butonKayit.setOnMouseExited(e -> butonKayit.setStyle("-fx-background-color: transparent; -fx-text-fill: " + renkGradient1 + "; -fx-underline: true; -fx-font-size: 14px; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 10;"));

        butonGiris.setOnAction(e -> {
            String girilenKimlik = kimlikAlani.getText().trim();
            String sifre = sifreAlani.getText().trim();

            try {
                if(girilenKimlik.isEmpty() || sifre.isEmpty()) {
                    throw new Exception("⚠️ Lütfen tüm alanları doldurunuz!");
                }

                boolean bulundu = false;
                // Admin için özel kontrol (TC: 0)
                if (girilenKimlik.equals("0")) {
                    for (Kullanici k : veriYoneticisi.getListe()) {
                        if (k instanceof BireyselKullanici) {
                            BireyselKullanici bk = (BireyselKullanici) k;
                            if (bk.getTcNo().equals("0") && k.getSifre().equals(sifre)) {
                                aktifKullanici = k;
                                bulundu = true;
                                break;
                            }
                        }
                    }
                } else {
                    // Normal kullanıcılar için kontrol
                    for (Kullanici k : veriYoneticisi.getListe()) {
                        String kullaniciId = "";
                        if (k instanceof BireyselKullanici) kullaniciId = ((BireyselKullanici) k).getTcNo();
                        else if (k instanceof KurumsalKullanici) kullaniciId = ((KurumsalKullanici) k).getVergiNo();

                        if (kullaniciId.equals(girilenKimlik) && k.getSifre().equals(sifre)) {
                            aktifKullanici = k;
                            bulundu = true;
                            break;
                        }
                    }
                }

                if (bulundu) {
                    bilgiGoster("✅ Başarılı", "Hoş geldiniz " + aktifKullanici.getAd() + " " + aktifKullanici.getSoyad() + "!");
                    olusturAnaEkran();
                    anaPencere.setScene(anaSahne);
                    anaPencere.centerOnScreen();
                } else {
                    throw new Exception("❌ Kimlik numarası veya şifre hatalı! Lütfen tekrar deneyin.");
                }
            } catch (Exception ex) {
                hataGoster(ex.getMessage());
            }
        });

        butonKayit.setOnAction(e -> anaPencere.setScene(kayitSahne));

        girisKarti.getChildren().addAll(formBaslik, kimlikKonteyner, sifreKonteyner, butonGiris, butonKayit);
        kok.getChildren().addAll(baslikBolumu, girisKarti);
        girisSahne = new Scene(kok, 500, 700);
    }

    private void olusturKayitEkrani() {
        // Ana container - Gradient arka plan
        VBox kok = new VBox(25);
        kok.setStyle("-fx-background-color: linear-gradient(to bottom right, " + renkArkaPlan + ", #1A1F3A, " + renkArkaPlan + ");");
        kok.setAlignment(Pos.CENTER);
        kok.setPadding(new Insets(40));

        // Başlık Bölümü
        VBox baslikBolumu = new VBox(8);
        baslikBolumu.setAlignment(Pos.CENTER);

        Label logo = new Label("✨");
        logo.setStyle("-fx-font-size: 48px;");

        Label baslik = new Label("Yeni Hesap Oluştur");
        baslik.setTextFill(Color.web(renkGradient3));
        baslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        baslik.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(240,147,251,0.5), 10, 0, 0, 3);");

        Label altBaslik = new Label("Adım adım bilgilerinizi doldurun");
        altBaslik.setTextFill(Color.web(renkYaziSilik));
        altBaslik.setFont(Font.font("Segoe UI", 13));

        baslikBolumu.getChildren().addAll(logo, baslik, altBaslik);

        // Kayıt Formu Kartı
        VBox kayitKarti = new VBox(18);
        kayitKarti.setStyle(stilKart);
        kayitKarti.setPadding(new Insets(40, 50, 40, 50));
        kayitKarti.setMaxWidth(450);
        kayitKarti.setMinWidth(420);

        Label formBaslik = new Label("📝 Hesap Bilgileri");
        formBaslik.setTextFill(Color.WHITE);
        formBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        formBaslik.setAlignment(Pos.CENTER);

        // Ad Alanı
        VBox adKonteyner = new VBox(5);
        Label adEtiket = new Label("👤 Adınız");
        adEtiket.setTextFill(Color.web(renkYaziSilik));
        adEtiket.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        TextField alanAd = new TextField();
        alanAd.setPromptText("Örn: Ahmet");
        alanAd.setStyle(stilInput);
        alanAd.setPrefWidth(370);
        alanAd.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal) alanAd.setStyle(stilInput + " " + stilInputFocused);
            else alanAd.setStyle(stilInput);
        });
        adKonteyner.getChildren().addAll(adEtiket, alanAd);

        // Soyad Alanı
        VBox soyadKonteyner = new VBox(5);
        Label soyadEtiket = new Label("👤 Soyadınız");
        soyadEtiket.setTextFill(Color.web(renkYaziSilik));
        soyadEtiket.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        TextField alanSoyad = new TextField();
        alanSoyad.setPromptText("Örn: Yılmaz");
        alanSoyad.setStyle(stilInput);
        alanSoyad.setPrefWidth(370);
        alanSoyad.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal) alanSoyad.setStyle(stilInput + " " + stilInputFocused);
            else alanSoyad.setStyle(stilInput);
        });
        soyadKonteyner.getChildren().addAll(soyadEtiket, alanSoyad);

        // Şifre Alanı
        VBox sifreKonteyner = new VBox(5);
        Label sifreEtiket = new Label("🔒 Güçlü Şifre");
        sifreEtiket.setTextFill(Color.web(renkYaziSilik));
        sifreEtiket.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        PasswordField alanSifre = new PasswordField();
        alanSifre.setPromptText("En az 8 karakter, büyük/küçük harf, rakam, özel karakter");
        alanSifre.setStyle(stilInput);
        alanSifre.setPrefWidth(370);
        alanSifre.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal) alanSifre.setStyle(stilInput + " " + stilInputFocused);
            else alanSifre.setStyle(stilInput);
        });
        Label sifreGereksinimler = new Label("✓ En az 8 karakter  ✓ Büyük harf  ✓ Küçük harf  ✓ Rakam  ✓ Özel karakter (!@#$...)");
        sifreGereksinimler.setTextFill(Color.web(renkBilgi));
        sifreGereksinimler.setFont(Font.font("Segoe UI", 10));
        sifreGereksinimler.setWrapText(true);
        sifreKonteyner.getChildren().addAll(sifreEtiket, alanSifre, sifreGereksinimler);

        // Kullanıcı Tipi
        VBox tipKonteyner = new VBox(5);
        Label tipEtiket = new Label("🏷️ Kullanıcı Tipi");
        tipEtiket.setTextFill(Color.web(renkYaziSilik));
        tipEtiket.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        ComboBox<String> kutuTur = new ComboBox<>();
        kutuTur.getItems().addAll("0 - Admin 👑", "1 - Bireysel 👤", "2 - Kurumsal 🏢");
        kutuTur.setValue("1 - Bireysel 👤");

        // --- DÜZELTME: Seçeneklerin net görünmesi için özel hücre stili ---
        kutuTur.setCellFactory(param -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("-fx-background-color: #2A2F4A;");
                } else {
                    setText(item);
                    // Seçeneklerin arka planı koyu, yazı rengi beyaz ve net
                    setStyle("-fx-background-color: #2A2F4A; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10;");
                }
            }
        });

        // Seçili öğenin (kapalı kutu) stili
        kutuTur.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item);
                    setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-background-color: transparent;");
                }
            }
        });
        // -----------------------------------------------------------------------------

        kutuTur.setStyle(stilInput);
        kutuTur.setPrefWidth(370);
        Label tipYardim = new Label("💡 Admin: Sistem yöneticisi | Bireysel: TC ile | Kurumsal: Vergi No ile");
        tipYardim.setTextFill(Color.web(renkBilgi));
        tipYardim.setFont(Font.font("Segoe UI", 10));
        tipYardim.setWrapText(true);
        tipKonteyner.getChildren().addAll(tipEtiket, kutuTur, tipYardim);

        // Kimlik/Vergi No Alanı
        VBox kimlikKonteyner = new VBox(5);
        Label kimlikEtiket = new Label("🆔 Kimlik / Vergi Numarası");
        kimlikEtiket.setTextFill(Color.web(renkYaziSilik));
        kimlikEtiket.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        TextField alanOzelNo = new TextField();
        alanOzelNo.setPromptText("TC Kimlik No (11 haneli)");
        alanOzelNo.setStyle(stilInput);
        alanOzelNo.setPrefWidth(370);
        alanOzelNo.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal) alanOzelNo.setStyle(stilInput + " " + stilInputFocused);
            else alanOzelNo.setStyle(stilInput);
        });
        Label kimlikYardim = new Label("💡 Admin: 0 | Bireysel: 11 haneli TC (gerçek algoritma kontrolü) | Kurumsal: 10 haneli Vergi No");
        kimlikYardim.setTextFill(Color.web(renkBilgi));
        kimlikYardim.setFont(Font.font("Segoe UI", 10));
        kimlikYardim.setWrapText(true);
        kimlikKonteyner.getChildren().addAll(kimlikEtiket, alanOzelNo, kimlikYardim);

        kutuTur.setOnAction(e -> {
            String secim = kutuTur.getValue();
            if(secim.contains("Admin")) {
                alanOzelNo.setPromptText("Admin ID: 0");
                kimlikYardim.setText("💡 Admin kullanıcılar için kimlik numarası 0 olmalıdır.");
            } else if(secim.contains("Bireysel")) {
                alanOzelNo.setPromptText("TC Kimlik No (11 haneli - gerçek algoritma kontrolü)");
                kimlikYardim.setText("💡 TC kimlik numarası gerçek algoritma ile doğrulanır. Örn: 12345678901");
            } else {
                alanOzelNo.setPromptText("Vergi No (10 haneli)");
                kimlikYardim.setText("💡 Vergi numarası 10 haneli ve sadece rakam olmalıdır. Örn: 1234567890");
            }
        });

        // Kayıt Butonu
        Button butonKayit = new Button("✅ Kaydı Tamamla");
        butonKayit.setStyle(stilButonAksiyon);
        butonKayit.setPrefWidth(370);
        butonKayit.setPrefHeight(45);
        butonKayit.setOnMouseEntered(e -> butonKayit.setStyle(stilButonAksiyon + " " + stilButonAksiyonHover));
        butonKayit.setOnMouseExited(e -> butonKayit.setStyle(stilButonAksiyon));

        // Geri Butonu
        Button butonGeri = new Button("← Geri Dön");
        butonGeri.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: " + renkYaziSilik + "; -fx-font-size: 14px; -fx-padding: 10; -fx-background-radius: 8; -fx-cursor: hand; -fx-border-color: rgba(255,255,255,0.2); -fx-border-width: 1; -fx-border-radius: 8;");
        butonGeri.setPrefWidth(370);
        butonGeri.setOnMouseEntered(e -> butonGeri.setStyle("-fx-background-color: rgba(255,255,255,0.15); -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10; -fx-background-radius: 8; -fx-cursor: hand; -fx-border-color: " + renkGradient1 + "; -fx-border-width: 1.5; -fx-border-radius: 8;"));
        butonGeri.setOnMouseExited(e -> butonGeri.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: " + renkYaziSilik + "; -fx-font-size: 14px; -fx-padding: 10; -fx-background-radius: 8; -fx-cursor: hand; -fx-border-color: rgba(255,255,255,0.2); -fx-border-width: 1; -fx-border-radius: 8;"));
        butonGeri.setOnAction(e -> anaPencere.setScene(girisSahne));

        butonKayit.setOnAction(e -> {
            try {
                String yeniKimlik = alanOzelNo.getText().trim();
                String ad = alanAd.getText().trim();
                String soyad = alanSoyad.getText().trim();
                String sifre = alanSifre.getText().trim();
                String secilenTur = kutuTur.getValue();

                // Boş alan kontrolleri
                if(ad.isEmpty() || soyad.isEmpty() || sifre.isEmpty() || yeniKimlik.isEmpty()) {
                    StringBuilder eksikAlanlar = new StringBuilder("❌ Eksik Bilgi!\n\nLütfen aşağıdaki alanları doldurunuz:\n");
                    if(ad.isEmpty()) eksikAlanlar.append("• Ad\n");
                    if(soyad.isEmpty()) eksikAlanlar.append("• Soyad\n");
                    if(sifre.isEmpty()) eksikAlanlar.append("• Şifre\n");
                    if(yeniKimlik.isEmpty()) eksikAlanlar.append("• Kimlik/Vergi Numarası\n");
                    throw new Exception(eksikAlanlar.toString());
                }

                // Güçlü şifre kontrolü
                String sifreHatasi = SifreDogrulayici.sifreKontrolEt(sifre);
                if(sifreHatasi != null) {
                    throw new Exception(sifreHatasi);
                }

                // Kullanıcı tipi kontrolü
                if(secilenTur.contains("Admin")) {
                    if(!yeniKimlik.equals("0")) {
                        throw new Exception("❌ Geçersiz Admin ID!\n\nAdmin kullanıcılar için kimlik numarası 0 olmalıdır.\nGirdiğiniz değer: " + yeniKimlik);
                    }
                } else if(secilenTur.contains("Bireysel")) {
                    // TC kimlik doğrulama
                    if(!TcKimlikDogrulayici.tcKimlikDogrula(yeniKimlik)) {
                        throw new Exception("❌ Geçersiz TC Kimlik Numarası!\n\nTC kimlik numarası 11 haneli ve geçerli algoritmaya uygun olmalıdır.\nLütfen geçerli bir TC kimlik numarası giriniz.");
                    }

                    // Aynı TC kontrolü - Mevcut kullanıcılarda bu TC var mı?
                    for(Kullanici mevcutKullanici : veriYoneticisi.getListe()) {
                        if(mevcutKullanici instanceof BireyselKullanici) {
                            String mevcutTC = ((BireyselKullanici) mevcutKullanici).getTcNo();
                            if(mevcutTC.equals(yeniKimlik)) {
                                throw new Exception("❌ Bu TC Kimlik Numarası Zaten Kayıtlı!\n\nBu TC kimlik numarasına sahip bir kullanıcı zaten sistemde mevcut.\nLütfen farklı bir TC kimlik numarası kullanınız veya giriş yapınız.");
                            }
                        }
                    }
                } else if(secilenTur.contains("Kurumsal")) {
                    // Vergi no kontrolü (10 haneli, sadece rakam)
                    if(yeniKimlik.length() != 10 || !yeniKimlik.matches("\\d+")) {
                        throw new Exception("❌ Geçersiz Vergi Numarası!\n\nVergi numarası 10 haneli ve sadece rakam olmalıdır.\nLütfen geçerli bir vergi numarası giriniz.");
                    }

                    // Aynı Vergi No kontrolü
                    for(Kullanici mevcutKullanici : veriYoneticisi.getListe()) {
                        if(mevcutKullanici instanceof KurumsalKullanici) {
                            String mevcutVergiNo = ((KurumsalKullanici) mevcutKullanici).getVergiNo();
                            if(mevcutVergiNo.equals(yeniKimlik)) {
                                throw new Exception("❌ Bu Vergi Numarası Zaten Kayıtlı!\n\nBu vergi numarasına sahip bir kullanıcı zaten sistemde mevcut.\nLütfen farklı bir vergi numarası kullanınız veya giriş yapınız.");
                            }
                        }
                    }
                }

                // Genel kayıt kontrolü (eski sistemle uyumluluk için)
                if(kayitliKimlikler.contains(yeniKimlik)) {
                    throw new Exception("❌ Bu Kayıt Zaten Mevcut!\n\nBu kimlik numarası zaten sistemde kayıtlı.\nLütfen giriş yapınız.");
                }

                // Kullanıcı oluştur
                Kullanici yeni;
                if(secilenTur.contains("Admin")) {
                    yeni = new BireyselKullanici(ad, soyad, sifre, 0.0, "0");
                } else if(secilenTur.contains("Bireysel")) {
                    yeni = new BireyselKullanici(ad, soyad, sifre, 0.0, yeniKimlik);
                } else {
                    yeni = new KurumsalKullanici(ad, soyad, sifre, 0.0, yeniKimlik);
                }

                ekleVeKaydet(yeni);
                bilgiGoster("✅ Kayıt Başarılı", "🎉 Hoş geldiniz " + ad + " " + soyad + "!\n\nHesabınız başarıyla oluşturuldu.\nŞimdi giriş yapabilirsiniz.\n\nKimlik No: " + yeniKimlik);
                anaPencere.setScene(girisSahne);
            } catch(Exception hata) {
                hataGoster(hata.getMessage());
            }
        });

        kayitKarti.getChildren().addAll(formBaslik, adKonteyner, soyadKonteyner, sifreKonteyner, tipKonteyner, kimlikKonteyner, butonKayit, butonGeri);
        kok.getChildren().addAll(baslikBolumu, kayitKarti);
        kayitSahne = new Scene(kok, 550, 800);
    }

    // --- ANA EKRAN YAPISI ---
    private void olusturAnaEkran() {
        anaLayout = new BorderPane();
        anaLayout.setStyle("-fx-background-color: " + renkArkaPlan + ";");

        // Sidebar - Sola hizalı - Renkli ve Modern
        VBox yanMenu = new VBox(10);
        yanMenu.setPadding(new Insets(30, 20, 20, 20));
        yanMenu.setPrefWidth(260);
        yanMenu.setStyle("-fx-background-color: linear-gradient(to bottom, #0A0E27, #1A1F3A); -fx-border-color: rgba(102,126,234,0.3); -fx-border-width: 0 1 0 0;");

        // Logo Bölümü - Gradient ve İkon
        VBox logoKutusu = new VBox(8);
        logoKutusu.setAlignment(Pos.CENTER_LEFT);
        logoKutusu.setPadding(new Insets(0, 0, 30, 0));

        HBox logoSatir = new HBox(12);
        logoSatir.setAlignment(Pos.CENTER_LEFT);
        Label logo = new Label("💳");
        logo.setStyle("-fx-font-size: 36px;");
        Label uygulamaAdi = new Label("Online Cüzdan");
        uygulamaAdi.setStyle("-fx-text-fill: " + renkSari + "; -fx-font-size: 22px; -fx-font-weight: bold; -fx-effect: dropshadow(three-pass-box, rgba(255,215,0,0.5), 5, 0, 0, 2);");
        logoSatir.getChildren().addAll(logo, uygulamaAdi);

        Label altBaslik = new Label("Finansal Yönetim");
        altBaslik.setStyle("-fx-text-fill: " + renkYaziSilik + "; -fx-font-size: 11px;");
        logoKutusu.getChildren().addAll(logoSatir, altBaslik);

        // Menü butonları
        Button butonDashboard = new Button(menuOgeListesi[0][1] + " " + menuOgeListesi[0][0]);
        Button butonTransfer = new Button(menuOgeListesi[1][1] + " " + menuOgeListesi[1][0]);
        Button butonProfil = new Button(menuOgeListesi[2][1] + " " + menuOgeListesi[2][0]);
        Button butonIslemGecmisi = new Button(menuOgeListesi[3][1] + " " + menuOgeListesi[3][0]);
        Button butonBankaHesaplari = new Button(menuOgeListesi[4][1] + " " + menuOgeListesi[4][0]);
        Button butonKripto = new Button(menuOgeListesi[5][1] + " " + menuOgeListesi[5][0]);
        Button butonAdmin = new Button(menuOgeListesi[6][1] + " " + menuOgeListesi[6][0]);
        Button butonCikis = new Button(menuOgeListesi[7][1] + " " + menuOgeListesi[7][0]);

        butonDashboard.setMaxWidth(Double.MAX_VALUE);
        butonTransfer.setMaxWidth(Double.MAX_VALUE);
        butonProfil.setMaxWidth(Double.MAX_VALUE);
        butonIslemGecmisi.setMaxWidth(Double.MAX_VALUE);
        butonBankaHesaplari.setMaxWidth(Double.MAX_VALUE);
        butonKripto.setMaxWidth(Double.MAX_VALUE);
        butonAdmin.setMaxWidth(Double.MAX_VALUE);
        butonCikis.setMaxWidth(Double.MAX_VALUE);

        butonDashboard.setStyle(stilButonSidebarAktif);
        butonTransfer.setStyle(stilButonSidebar);
        butonProfil.setStyle(stilButonSidebar);
        butonIslemGecmisi.setStyle(stilButonSidebar);
        butonBankaHesaplari.setStyle(stilButonSidebar);
        butonKripto.setStyle(stilButonSidebar);
        butonAdmin.setStyle(stilButonSidebar);
        butonCikis.setStyle(stilButonSidebar);

        // Hover efektleri ekle
        Button[] sidebarButonlari = {butonTransfer, butonProfil, butonIslemGecmisi, butonBankaHesaplari, butonKripto, butonAdmin, butonCikis};
        for(Button btn : sidebarButonlari) {
            btn.setOnMouseEntered(e -> {
                if(!btn.getStyle().contains("linear-gradient")) { // Aktif değilse
                    btn.setStyle(stilButonSidebarHover);
                }
            });
            btn.setOnMouseExited(e -> {
                if(!btn.getStyle().contains("linear-gradient")) { // Aktif değilse
                    btn.setStyle(stilButonSidebar);
                }
            });
        }

        // Sayfa geçişleri
        butonDashboard.setOnAction(e -> { anaLayout.setCenter(dashboardGorunum); stilleriSifirla(yanMenu); butonDashboard.setStyle(stilButonSidebarAktif); guncelleUI(); });
        butonTransfer.setOnAction(e -> { anaLayout.setCenter(walletGorunum); stilleriSifirla(yanMenu); butonTransfer.setStyle(stilButonSidebarAktif); guncelleUI(); });
        butonProfil.setOnAction(e -> { anaLayout.setCenter(profilGorunum); stilleriSifirla(yanMenu); butonProfil.setStyle(stilButonSidebarAktif); guncelleUI(); });
        butonIslemGecmisi.setOnAction(e -> {
            anaLayout.setCenter(islemGecmisiGorunum);
            stilleriSifirla(yanMenu);
            butonIslemGecmisi.setStyle(stilButonSidebarAktif);
            // İşlem geçmişi sayfasını güncelle
            if(islemGecmisiGorunum != null && islemGecmisiGorunum.getChildren().size() > 1) {
                ScrollPane scrollPane = (ScrollPane) islemGecmisiGorunum.getChildren().get(1);
                if(scrollPane.getContent() instanceof VBox) {
                    VBox konteyner = (VBox) scrollPane.getContent();
                    guncelleIslemGecmisiView(konteyner);
                }
            }
        });
        butonBankaHesaplari.setOnAction(e -> { anaLayout.setCenter(bankaHesaplariGorunum); stilleriSifirla(yanMenu); butonBankaHesaplari.setStyle(stilButonSidebarAktif); guncelleUI(); });
        butonKripto.setOnAction(e -> { anaLayout.setCenter(kriptoGorunum); stilleriSifirla(yanMenu); butonKripto.setStyle(stilButonSidebarAktif); guncelleUI(); });
        butonAdmin.setOnAction(e -> {
            anaLayout.setCenter(adminGorunum);
            stilleriSifirla(yanMenu);
            butonAdmin.setStyle(stilButonSidebarAktif);
            if(adminTablosu != null) {
                adminTablosu.setItems(FXCollections.observableArrayList(veriYoneticisi.getListe()));
                adminTablosu.refresh();
            }
            guncelleUI();
        });
        butonCikis.setOnAction(e -> { aktifKullanici = null; anaPencere.setScene(girisSahne); });

        yanMenu.getChildren().addAll(logoKutusu, butonDashboard, butonTransfer, butonProfil, butonIslemGecmisi, butonBankaHesaplari, butonKripto);

        boolean adminMi = false;
        if(aktifKullanici instanceof BireyselKullanici) {
            if(((BireyselKullanici)aktifKullanici).getTcNo().equals("0")) adminMi = true;
        }

        if(adminMi) {
            yanMenu.getChildren().add(butonAdmin);
            hazirlaAdminView();
        }

        yanMenu.getChildren().addAll(new Region(), butonCikis);
        VBox.setVgrow(yanMenu.getChildren().get(yanMenu.getChildren().size()-2), Priority.ALWAYS);
        anaLayout.setLeft(yanMenu);

        hazirlaDashboardView();
        hazirlaWalletView();
        hazirlaProfileView();
        hazirlaBankaHesaplariView();
        hazirlaKriptoView();
        hazirlaIslemGecmisiView();

        anaLayout.setCenter(dashboardGorunum);
        anaSahne = new Scene(anaLayout, 1200, 800);
        guncelleUI();
    }

    private void stilleriSifirla(VBox yanMenu) {
        for(Node n : yanMenu.getChildren()) {
            if(n instanceof Button) n.setStyle(stilButonSidebar);
        }
    }

    // --- DASHBOARD ---
    private void hazirlaDashboardView() {
        dashboardGorunum = new VBox(25);
        dashboardGorunum.setPadding(new Insets(35));
        dashboardGorunum.setStyle("-fx-background-color: " + renkArkaPlan + ";");

        Label etiketBaslik = new Label("Varlıklarım & Piyasalar");
        etiketBaslik.setTextFill(Color.WHITE);
        etiketBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));

        // ÜST BÖLÜM: GRAFİKLER
        HBox grafikUstBolum = new HBox(25);

        // Sol: Toplam Varlık Kartı
        VBox kartBakiye = new VBox(15);
        kartBakiye.setStyle(stilKart);
        kartBakiye.setPrefWidth(400);
        kartBakiye.setMinWidth(350);

        etiketToplamVarlik = new Label("0.00 " + paraBirimi);
        etiketToplamVarlik.setTextFill(Color.WHITE);
        etiketToplamVarlik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 44));
        etiketToplamVarlik.setWrapText(true);
        etiketToplamVarlik.setTextAlignment(TextAlignment.CENTER);

        Label etiketAltBaslik = new Label("TOPLAM VARLIK\n(Nakit + Banka + Kripto + Emtia)");
        etiketAltBaslik.setTextFill(Color.web(renkYaziSilik));
        etiketAltBaslik.setFont(Font.font("Segoe UI", 14));
        etiketAltBaslik.setTextAlignment(TextAlignment.CENTER);

        // Varlık detayları listesi
        varlikDetaylariListesi = new VBox(8);
        varlikDetaylariListesi.setPadding(new Insets(15, 0, 0, 0));
        varlikDetaylariListesi.setStyle("-fx-background-color: transparent;");

        kartBakiye.getChildren().addAll(etiketAltBaslik, etiketToplamVarlik, varlikDetaylariListesi);

        // Sağ: İki Grafik Yan Yana
        HBox grafikAlani = new HBox(20);
        HBox.setHgrow(grafikAlani, Priority.ALWAYS);

        VBox grafik1Konteyner = new VBox(8);
        grafik1Konteyner.setAlignment(Pos.CENTER);
        grafik1Konteyner.setPrefWidth(380);

        // Grafik başlığı için Label
        Label grafik1Baslik = new Label("📊 Gelir / Gider Analizi");
        grafik1Baslik.setTextFill(Color.WHITE);
        grafik1Baslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        grafik1Baslik.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(255,255,255,0.3), 5, 0, 0, 2);");
        grafik1Baslik.setAlignment(Pos.CENTER);

        gelirGiderGrafik = new PieChart();
        gelirGiderGrafik.setLabelsVisible(true);
        gelirGiderGrafik.setTitle("");
        gelirGiderGrafik.setStyle("-fx-text-fill: white; -fx-legend-visible: true; -fx-label-line-length: 10;");
        gelirGiderGrafik.setLegendSide(javafx.geometry.Side.BOTTOM);
        gelirGiderGrafik.setAnimated(false);
        gelirGiderGrafik.setPrefHeight(320);
        gelirGiderGrafik.setPrefWidth(360);
        kutuDetayliGelir = new CheckBox("Gelir Detaylarını Göster");
        kutuDetayliGelir.setTextFill(Color.web(renkYaziBeyaz));
        kutuDetayliGelir.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
        kutuDetayliGelir.setStyle("-fx-font-size: 13px;");
        kutuDetayliGelir.setOnAction(e -> guncelleUI());
        grafik1Konteyner.getChildren().addAll(grafik1Baslik, gelirGiderGrafik, kutuDetayliGelir);

        VBox grafik2Konteyner = new VBox(8);
        grafik2Konteyner.setAlignment(Pos.CENTER);
        grafik2Konteyner.setPrefWidth(380);

        // Grafik başlığı için Label
        Label grafik2Baslik = new Label("💰 Varlık Dağılımı (Detaylı)");
        grafik2Baslik.setTextFill(Color.WHITE);
        grafik2Baslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        grafik2Baslik.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(255,255,255,0.3), 5, 0, 0, 2);");
        grafik2Baslik.setAlignment(Pos.CENTER);

        varlikGrafik = new PieChart();
        varlikGrafik.setLabelsVisible(true);
        varlikGrafik.setTitle("");
        varlikGrafik.setStyle("-fx-text-fill: white; -fx-legend-visible: true; -fx-label-line-length: 10;");
        varlikGrafik.setAnimated(false);
        varlikGrafik.setPrefHeight(320);
        varlikGrafik.setPrefWidth(360);
        // Legend renklerini daha belirgin yap
        varlikGrafik.setLegendSide(javafx.geometry.Side.BOTTOM);
        grafik2Konteyner.getChildren().addAll(grafik2Baslik, varlikGrafik);

        HBox grafikKartIcerik = new HBox(20, grafik1Konteyner, new Separator(javafx.geometry.Orientation.VERTICAL), grafik2Konteyner);
        grafikKartIcerik.setAlignment(Pos.CENTER);

        VBox kartGrafik = new VBox();
        kartGrafik.setStyle(stilKart);
        HBox.setHgrow(kartGrafik, Priority.ALWAYS);
        kartGrafik.getChildren().add(grafikKartIcerik);

        grafikUstBolum.getChildren().addAll(kartBakiye, kartGrafik);

        // ORTA BÖLÜM: Genel Takvim (Tüm Kullanıcıların Planlı Ödemeleri)
        VBox takvimKutusu = new VBox(12);
        takvimKutusu.setStyle(stilKart);
        Label etiketTakvim = new Label("📅 Genel Takvim - Tüm Planlı Ödemeler");
        etiketTakvim.setTextFill(Color.web(renkSari));
        etiketTakvim.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        Button butonOdemeEkle = new Button("+ Planlı Ödeme Ekle");
        butonOdemeEkle.setStyle("-fx-background-color: transparent; -fx-text-fill: " + renkYaziBeyaz + "; -fx-border-color: rgba(102,126,234,0.5); -fx-border-radius: 5; -fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 8;");
        butonOdemeEkle.setOnAction(e -> planliOdemeEkleDialog(aktifKullanici));

        bildirimListesiKonteyner = new VBox(8);

        // Takvim listesini kaydırılabilir yapmak için ScrollPane ekliyoruz
        ScrollPane takvimScroll = new ScrollPane(bildirimListesiKonteyner);
        takvimScroll.setFitToWidth(true);
        takvimScroll.setPrefHeight(500); // Yükseklik artırıldı (250 -> 500)
        takvimScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        // Kutunun büyümesi için ayarlar
        VBox.setVgrow(takvimScroll, Priority.ALWAYS);
        VBox.setVgrow(takvimKutusu, Priority.ALWAYS);

        takvimKutusu.getChildren().addAll(etiketTakvim, butonOdemeEkle, takvimScroll);

        // İşlem geçmişi konteynerini initialize ediyoruz ki guncelleUI hata vermesin, ama ekrana eklemiyoruz
        islemGecmisiKonteyner = new VBox(12);

        // Dashboard sadece grafikler ve takvimi içerecek, işlem geçmişi kaldırıldı
        dashboardGorunum.getChildren().addAll(etiketBaslik, grafikUstBolum, takvimKutusu);
    }

    private void hazirlaBankaHesaplariView() {
        bankaHesaplariGorunum = new VBox(20);
        bankaHesaplariGorunum.setPadding(new Insets(35));
        bankaHesaplariGorunum.setStyle("-fx-background-color: " + renkArkaPlan + ";");

        Label etiketBaslik = new Label("Banka Hesapları");
        etiketBaslik.setTextFill(Color.WHITE);
        etiketBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));

        HBox baslikBolumu = new HBox(15);
        baslikBolumu.setAlignment(Pos.CENTER_LEFT);
        Label etiketBankaBaslik = new Label("Bağlı Banka Hesapları");
        etiketBankaBaslik.setTextFill(Color.WHITE);
        etiketBankaBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        Button butonBankaEkle = new Button("+ Hesap Ekle");
        butonBankaEkle.setStyle(stilButonAksiyon);
        butonBankaEkle.setOnAction(e -> bankaEkleDialog());
        baslikBolumu.getChildren().addAll(etiketBankaBaslik, butonBankaEkle);

        bankaListesiKonteyner = new VBox(12);
        ScrollPane kaydirmaPaneli = new ScrollPane(bankaListesiKonteyner);
        kaydirmaPaneli.setFitToWidth(true);
        kaydirmaPaneli.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        bankaHesaplariGorunum.getChildren().addAll(etiketBaslik, baslikBolumu, kaydirmaPaneli);
    }

    private void hazirlaKriptoView() {
        kriptoGorunum = new VBox(20);
        kriptoGorunum.setPadding(new Insets(35));
        kriptoGorunum.setStyle("-fx-background-color: " + renkArkaPlan + ";");

        Label etiketBaslik = new Label("Kripto, Döviz & Emtia");
        etiketBaslik.setTextFill(Color.WHITE);
        etiketBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));

        Label etiketPiyasalar = new Label("Piyasalar");
        etiketPiyasalar.setTextFill(Color.WHITE);
        etiketPiyasalar.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));

        Label etiketKurBilgi = new Label("Sabit Kur: 1 USD = " + kurDolar + " TL");
        etiketKurBilgi.setTextFill(Color.web(renkSari));
        etiketKurBilgi.setFont(Font.font("Segoe UI", 16));

        kriptoListesiKonteyner = new VBox(12);
        ScrollPane kaydirmaPaneli = new ScrollPane(kriptoListesiKonteyner);
        kaydirmaPaneli.setFitToWidth(true);
        kaydirmaPaneli.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        kriptoGorunum.getChildren().addAll(etiketBaslik, etiketPiyasalar, etiketKurBilgi, kaydirmaPaneli);
    }

    private void hazirlaIslemGecmisiView() {
        islemGecmisiGorunum = new VBox(20);
        islemGecmisiGorunum.setPadding(new Insets(35));
        islemGecmisiGorunum.setStyle("-fx-background-color: " + renkArkaPlan + ";");

        Label etiketBaslik = new Label("İşlem Geçmişi");
        etiketBaslik.setTextFill(Color.WHITE);
        etiketBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 32));

        VBox gecmisKonteyner = new VBox(12);
        ScrollPane kaydirmaPaneli = new ScrollPane(gecmisKonteyner);
        kaydirmaPaneli.setFitToWidth(true);
        kaydirmaPaneli.setPrefHeight(600);
        kaydirmaPaneli.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        islemGecmisiGorunum.getChildren().addAll(etiketBaslik, kaydirmaPaneli);

        // İşlem geçmişini doldur
        guncelleIslemGecmisiView(gecmisKonteyner);
    }

    private void guncelleIslemGecmisiView(VBox konteyner) {
        if(aktifKullanici == null) return;

        konteyner.getChildren().clear();

        if(aktifKullanici.getIslemGecmisi().isEmpty()) {
            Label bosLabel = new Label("Henüz işlem yapılmamış");
            bosLabel.setTextFill(Color.web(renkYaziSilik));
            bosLabel.setFont(Font.font("Segoe UI", 16));
            bosLabel.setAlignment(Pos.CENTER);
            konteyner.getChildren().add(bosLabel);
            return;
        }

        for (int i = aktifKullanici.getIslemGecmisi().size() - 1; i >= 0; i--) {
            String satir = aktifKullanici.getIslemGecmisi().get(i);
            boolean gelirMi = Formatlayici.isGelirIslemi(satir);
            double satirTutar = 0;
            try {
                if(satir.contains("(-") && satir.contains("TL)")) {
                    String part = satir.substring(satir.indexOf("(-") + 2, satir.indexOf("TL)")).trim();
                    satirTutar = Double.parseDouble(part);
                } else {
                    satirTutar = Math.abs(Formatlayici.tutarOku(satir));
                }
            } catch(Exception e) { satirTutar = 0; }

            HBox row = new HBox(15);
            row.setAlignment(Pos.CENTER_LEFT);
            row.setPadding(new Insets(12));
            row.setStyle("-fx-background-color: " + renkPanel + "; -fx-background-radius: 10; -fx-border-color: #333; -fx-border-width: 0 0 1 0;");

            Label icon = new Label(gelirMi ? "▲" : "▼");
            String iconColor = gelirMi ? renkGelir : renkGider;
            icon.setStyle("-fx-background-color: " + iconColor + "; -fx-text-fill: white; -fx-background-radius: 50; -fx-min-width: 35; -fx-min-height: 35; -fx-alignment: center; -fx-font-weight: bold; -fx-font-size: 14px;");

            VBox centerInfo = new VBox(5);
            String baslik = Formatlayici.baslikGetir(satir);
            Label lblBaslik = new Label(baslik);
            lblBaslik.setTextFill(Color.WHITE);
            lblBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
            Label lblDetay = new Label(satir.length() > 60 ? satir.substring(0, 60) + "..." : satir);
            lblDetay.setTextFill(Color.web(renkYaziSilik));
            lblDetay.setFont(Font.font("Segoe UI", 12));
            centerInfo.getChildren().addAll(lblBaslik, lblDetay);
            HBox.setHgrow(centerInfo, Priority.ALWAYS);

            VBox rightInfo = new VBox(3);
            rightInfo.setAlignment(Pos.CENTER_RIGHT);
            Label lblTutar = new Label((gelirMi ? "+" : "-") + Formatlayici.paraFormatla(satirTutar));
            lblTutar.setTextFill(Color.web(gelirMi ? renkGelir : renkGider));
            lblTutar.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
            rightInfo.getChildren().add(lblTutar);
            row.getChildren().addAll(icon, centerInfo, rightInfo);
            konteyner.getChildren().add(row);
        }
    }

    /**
     * Banka hesabı ekleme dialog penceresi
     * Kullanıcıdan banka adı, kart numarası ve bakiye bilgilerini alır
     * Kart numarası 16 haneli ve sadece rakam olmalıdır
     */
    private void bankaEkleDialog() {
        // Dialog penceresi oluştur
        Dialog<String> dialogPenceresi = new Dialog<>();
        dialogPenceresi.setTitle("Banka Ekle");
        dialogPenceresi.setHeaderText("Banka Bilgilerini Giriniz");

        // Buton tipleri: Ekle ve İptal
        ButtonType ekleButonTipi = new ButtonType("Ekle", ButtonBar.ButtonData.OK_DONE);
        dialogPenceresi.getDialogPane().getButtonTypes().addAll(ekleButonTipi, ButtonType.CANCEL);

        // Form alanları için grid layout
        GridPane formAlani = new GridPane();
        formAlani.setHgap(10);
        formAlani.setVgap(10);
        formAlani.setPadding(new Insets(20, 150, 10, 10));

        // Banka adı input alanı
        TextField bankaAdiAlani = new TextField();
        bankaAdiAlani.setPromptText("Banka Adı");

        // Kart numarası input alanı (16 haneli olmalı)
        TextField kartNumarasiAlani = new TextField();
        kartNumarasiAlani.setPromptText("IBAN / Kart No (16 haneli)");

        // Bakiye input alanı
        TextField bakiyeAlani = new TextField();
        bakiyeAlani.setPromptText("Bakiye");

        // Kart numarası için yardım etiketi
        Label kartYardimEtiketi = new Label("💡 Kart numarası 16 haneli olmalı ve sadece rakam içermelidir");
        kartYardimEtiketi.setTextFill(Color.web(renkBilgi));
        kartYardimEtiketi.setFont(Font.font("Segoe UI", 10));
        kartYardimEtiketi.setWrapText(true);

        // Form alanlarını grid'e ekle
        formAlani.add(new Label("Banka:"), 0, 0);
        formAlani.add(bankaAdiAlani, 1, 0);
        formAlani.add(new Label("IBAN/Kart No:"), 0, 1);
        formAlani.add(kartNumarasiAlani, 1, 1);
        formAlani.add(kartYardimEtiketi, 1, 2);
        formAlani.add(new Label("Bakiye:"), 0, 3);
        formAlani.add(bakiyeAlani, 1, 3);

        dialogPenceresi.getDialogPane().setContent(formAlani);

        // Dialog sonuç dönüştürücü - Ekle butonuna tıklandığında çalışır
        dialogPenceresi.setResultConverter(dialogButon -> {
            if (dialogButon == ekleButonTipi) {
                try {
                    // Kart numarası validasyon kontrolleri
                    String girilenKartNo = kartNumarasiAlani.getText().trim();

                    // Boş kontrolü
                    if(girilenKartNo.isEmpty()) {
                        throw new Exception("Kart numarası boş bırakılamaz!");
                    }

                    // Sadece rakam kontrolü - regex ile sadece rakam olup olmadığını kontrol ediyoruz
                    if(!girilenKartNo.matches("\\d+")) {
                        throw new Exception("Kart numarası sadece rakam içermelidir! Lütfen geçerli bir kart numarası girin.");
                    }

                    // 16 haneli kontrolü - kart numarası tam 16 haneli olmalı
                    if(girilenKartNo.length() != 16) {
                        throw new Exception("Kart numarası tam 16 haneli olmalıdır! Girdiğiniz numara " + girilenKartNo.length() + " haneli. Lütfen 16 haneli bir kart numarası girin.");
                    }

                    // Bakiye kontrolü ve parse işlemi
                    double bakiyeMiktari = Double.parseDouble(bakiyeAlani.getText());
                    if(bakiyeMiktari < 0) {
                        throw new Exception("Bakiye negatif olamaz!");
                    }

                    // Banka hesabını ekle
                    aktifKullanici.bankaEkle(bankaAdiAlani.getText(), kartNumarasiAlani.getText(), bakiyeMiktari);
                    guncelleUI();
                    bilgiGoster("Başarılı", "Banka hesabı başarıyla eklendi.");
                } catch (Exception hata) {
                    hataGoster("❌ Hata: " + hata.getMessage());
                }
            }
            return null;
        });

        // Dialog penceresini göster ve kullanıcı işlemi bitirene kadar bekle
        dialogPenceresi.showAndWait();
    }

    /**
     * Planlı ödeme ekleme dialog penceresi
     * Kullanıcıdan ödeme tarihi, açıklama ve tutar bilgilerini alır
     */
    private void planliOdemeEkleDialog(Kullanici hedefKullanici) {
        // Dialog penceresi oluştur
        Dialog<String> dialogPenceresi = new Dialog<>();
        dialogPenceresi.setTitle("Planlı Ödeme Ekle");

        // Buton tipleri: Ekle ve İptal
        ButtonType ekleButonTipi = new ButtonType("Ekle", ButtonBar.ButtonData.OK_DONE);
        dialogPenceresi.getDialogPane().getButtonTypes().addAll(ekleButonTipi, ButtonType.CANCEL);

        // Form alanları için grid layout
        GridPane formAlani = new GridPane();
        formAlani.setHgap(10);
        formAlani.setVgap(10);
        formAlani.setPadding(new Insets(20));

        // Tarih seçici (DatePicker)
        DatePicker tarihSecici = new DatePicker();
        tarihSecici.setPromptText("Tarih Seçiniz");
        tarihSecici.setEditable(false); // Kullanıcı elle yazamasın, sadece seçsin

        // Açıklama input alanı
        TextField aciklamaAlani = new TextField();
        aciklamaAlani.setPromptText("Örn: Kira");

        // Tutar input alanı
        TextField tutarAlani = new TextField();
        tutarAlani.setPromptText("Tutar");

        // Form alanlarını grid'e ekle
        formAlani.add(new Label("Tarih:"), 0, 0);
        formAlani.add(tarihSecici, 1, 0); // DatePicker eklendi
        formAlani.add(new Label("Açıklama:"), 0, 1);
        formAlani.add(aciklamaAlani, 1, 1);
        formAlani.add(new Label("Tutar:"), 0, 2);
        formAlani.add(tutarAlani, 1, 2);

        dialogPenceresi.getDialogPane().setContent(formAlani);

        // Dialog sonuç dönüştürücü - Ekle butonuna tıklandığında çalışır
        dialogPenceresi.setResultConverter(dialogButon -> {
            if (dialogButon == ekleButonTipi) {
                try {
                    // Tutar kontrolü ve parse işlemi
                    double tutarMiktari = Double.parseDouble(tutarAlani.getText());
                    if(tutarMiktari <= 0) {
                        throw new Exception("Tutar pozitif olmalı!");
                    }

                    // Tarih kontrolü
                    if (tarihSecici.getValue() == null) {
                        throw new Exception("Lütfen bir tarih seçiniz!");
                    }

                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                    String secilenTarih = tarihSecici.getValue().format(formatter);

                    // Planlı ödemeyi ekle
                    hedefKullanici.planliOdemeEkle(secilenTarih, aciklamaAlani.getText(), tutarMiktari);
                    guncelleUI();
                } catch (Exception hata) {
                    hataGoster("Hata: " + hata.getMessage());
                }
            }
            return null;
        });

        // Dialog penceresini göster ve kullanıcı işlemi bitirene kadar bekle
        dialogPenceresi.showAndWait();
    }

    /**
     * Kripto para birimi için kart bileşeni oluşturur
     * @param sembol Kripto para sembolü (BTC, ETH, vb.)
     * @param isim Kripto para ismi
     * @param fiyatUsd USD cinsinden fiyat
     * @return HBox tipinde kart bileşeni
     */
    private HBox createCryptoCard(String sembol, String isim, double fiyatUsd) {
        // Ana kart konteyneri
        HBox kartKonteyneri = new HBox(20);
        kartKonteyneri.setStyle(stilKart);
        kartKonteyneri.setPadding(new Insets(20));
        kartKonteyneri.setAlignment(Pos.CENTER_LEFT);

        // Bilgi alanı (sol taraf)
        VBox bilgiAlani = new VBox(5);
        Label isimEtiketi = new Label(isim);
        isimEtiketi.setTextFill(Color.web(renkYaziSilik));

        // USD fiyatını TL'ye çevir
        double fiyatTl = fiyatUsd * kurDolar;
        Label fiyatEtiketi = new Label(String.format("Fiyat: %,.2f $ (%,.2f TL)", fiyatUsd, fiyatTl));
        fiyatEtiketi.setTextFill(Color.WHITE);
        fiyatEtiketi.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));

        // Kullanıcının sahip olduğu miktarı hesapla
        double kullaniciMiktari = aktifKullanici.getKriptoVarlik(sembol);
        double toplamDegerTl = kullaniciMiktari * fiyatTl;

        // Formatlayıcılar: kripto için daha hassas, para için standart
        DecimalFormat kriptoFormatlayici = new DecimalFormat("#.#####");
        DecimalFormat paraFormatlayici = new DecimalFormat("#,##0.00");

        Label varlikEtiketi = new Label("Varlığım: " + kriptoFormatlayici.format(kullaniciMiktari) + " " + sembol + " (≈ " + paraFormatlayici.format(toplamDegerTl) + " TL)");
        varlikEtiketi.setTextFill(Color.web(renkGelir));

        bilgiAlani.getChildren().addAll(isimEtiketi, fiyatEtiketi, varlikEtiketi);
        HBox.setHgrow(bilgiAlani, Priority.ALWAYS);

        // Al ve Sat butonları
        Button alButonu = new Button("AL");
        alButonu.setStyle("-fx-background-color: #00E676; -fx-text-fill: black; -fx-font-weight: bold;");
        Button satButonu = new Button("SAT");
        satButonu.setStyle("-fx-background-color: #FF5252; -fx-text-fill: white; -fx-font-weight: bold;");

        // Al butonu işlevi - kripto para alımı
        alButonu.setOnAction(e -> {
            TextInputDialog alimDialogu = new TextInputDialog();
            alimDialogu.setTitle(isim + " Alım");
            alimDialogu.setHeaderText("Güncel Fiyat: " + fiyatUsd + " $ (Kur: " + kurDolar + ")");
            alimDialogu.setContentText("Kaç TL'lik almak istiyorsunuz?");
            Optional<String> sonuc = alimDialogu.showAndWait();
            sonuc.ifPresent(tutarStr -> {
                try {
                    // TL tutarını parse et
                    double tlTutari = Double.parseDouble(tutarStr);
                    if(tlTutari <= 0) {
                        throw new Exception("Pozitif tutar girin");
                    }

                    // USD'ye çevir ve kripto miktarını hesapla
                    double usdTutari = tlTutari / kurDolar;
                    double kriptoMiktari = usdTutari / fiyatUsd;

                    // Bakiyeden düş ve kripto ekle
                    aktifKullanici.bakiyeDus(tlTutari);
                    aktifKullanici.kriptoGuncelle(sembol, kriptoMiktari);
                    aktifKullanici.islemEkle("Kripto Alım: " + kriptoFormatlayici.format(kriptoMiktari) + " " + sembol + " (-" + paraFormatlayici.format(tlTutari) + " TL)");
                    guncelleUI();
                    bilgiGoster("Alım Başarılı", String.format("%.5f %s hesabınıza eklendi.", kriptoMiktari, sembol));
                } catch(Exception hata) {
                    hataGoster("İşlem Başarısız: " + hata.getMessage());
                }
            });
        });

        // Sat butonu işlevi - kripto para satışı
        satButonu.setOnAction(e -> {
            // Kullanıcının mevcut kripto miktarını kontrol et
            double mevcutKripto = aktifKullanici.getKriptoVarlik(sembol);
            if(mevcutKripto <= 0) {
                hataGoster("Satacak varlığınız yok!");
                return;
            }

            // USD ve TL değerlerini hesapla
            double usdDegeri = mevcutKripto * fiyatUsd;
            double tlDegeri = usdDegeri * kurDolar;

            // Kriptoyu sıfırla ve bakiyeye ekle
            aktifKullanici.kriptoGuncelle(sembol, -mevcutKripto);
            aktifKullanici.bakiyeEkle(tlDegeri);
            aktifKullanici.islemEkle("Kripto Satış: " + kriptoFormatlayici.format(mevcutKripto) + " " + sembol + " (+" + paraFormatlayici.format(tlDegeri) + " TL)");
            guncelleUI();
            bilgiGoster("Satış Başarılı", Formatlayici.paraFormatla(tlDegeri) + " cüzdana eklendi.");
        });

        // Kart bileşenini oluştur ve döndür
        kartKonteyneri.getChildren().addAll(bilgiAlani, alButonu, satButonu);
        return kartKonteyneri;
    }

    private void hazirlaWalletView() {
        walletGorunum = new VBox(20);
        walletGorunum.setPadding(new Insets(30));
        walletGorunum.setStyle("-fx-background-color: " + renkArkaPlan + ";");
        Label lblBaslik = new Label("Transfer & Ödemeler");
        lblBaslik.setTextFill(Color.WHITE);
        lblBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));

        HBox kartlarKonteyneri = new HBox(20);

        // Para transferi kartı - IBAN ve TC seçeneği ile
        VBox kartTransfer = new VBox(15);
        kartTransfer.setStyle(stilKart);
        kartTransfer.setPadding(new Insets(20));
        kartTransfer.setPrefWidth(350);

        Label transferBaslik = new Label("💸 Para Transferi");
        transferBaslik.setTextFill(Color.WHITE);
        transferBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        // Transfer tipi seçimi: TC/Vergi No veya IBAN
        Label transferTipiBaslik = new Label("📋 Transfer Tipi");
        transferTipiBaslik.setTextFill(Color.web(renkYaziBeyaz));
        transferTipiBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));

        ComboBox<String> kutuTransferTipi = new ComboBox<>();
        kutuTransferTipi.getItems().addAll("🆔 TC / Vergi No ile", "🏦 IBAN ile");
        kutuTransferTipi.setValue("🆔 TC / Vergi No ile");
        kutuTransferTipi.setStyle(stilInput);
        kutuTransferTipi.setMaxWidth(Double.MAX_VALUE);

        // Alıcı bilgisi alanı
        TextField alanAliciBilgisi = new TextField();
        alanAliciBilgisi.setPromptText("Alıcı TC/Vergi No veya IBAN");
        alanAliciBilgisi.setStyle(stilInput);

        // Transfer tipine göre prompt text güncelle
        kutuTransferTipi.setOnAction(e -> {
            String secim = kutuTransferTipi.getValue();
            if(secim.contains("TC")) {
                alanAliciBilgisi.setPromptText("Alıcı TC Kimlik No veya Vergi No");
            } else {
                alanAliciBilgisi.setPromptText("Alıcı IBAN (TR ile başlayan 26 haneli)");
            }
        });

        TextField alanTutar = new TextField();
        alanTutar.setPromptText("Transfer Tutarı");
        alanTutar.setStyle(stilInput);

        Button butonGonder = new Button("🚀 Gönder");
        butonGonder.setStyle(stilButonAksiyon);
        butonGonder.setMaxWidth(Double.MAX_VALUE);

        Label komisyonUyarisi = new Label("ⓘ İşlem başı %1 komisyon alınır.");
        komisyonUyarisi.setTextFill(Color.web(renkKomisyon));
        komisyonUyarisi.setFont(Font.font("Segoe UI", FontWeight.BOLD, 11));

        kartTransfer.getChildren().addAll(transferBaslik, transferTipiBaslik, kutuTransferTipi, alanAliciBilgisi, alanTutar, butonGonder, komisyonUyarisi);

        butonGonder.setOnAction(e -> {
            try {
                // Boş alan kontrolleri
                if(alanAliciBilgisi.getText().trim().isEmpty()) {
                    hataGoster("❌ Eksik Bilgi!\n\nLütfen alıcı bilgisini giriniz.\n" + (kutuTransferTipi.getValue().contains("TC") ? "TC Kimlik No veya Vergi No" : "IBAN"));
                    return;
                }

                if(alanTutar.getText().trim().isEmpty()) {
                    hataGoster("❌ Eksik Bilgi!\n\nLütfen transfer tutarını giriniz.");
                    return;
                }

                double tutarMiktari = Double.parseDouble(alanTutar.getText().trim());
                if (tutarMiktari <= 0) {
                    hataGoster("❌ Geçersiz Tutar!\n\nTransfer tutarı pozitif bir değer olmalıdır.\nGirdiğiniz tutar: " + tutarMiktari);
                    return;
                }

                String hedefBilgi = alanAliciBilgisi.getText().trim();
                String secilenTip = kutuTransferTipi.getValue();
                Kullanici aliciKullanici = null;

                // IBAN veya TC/Vergi No ile arama
                if(secilenTip.contains("IBAN")) {
                    // IBAN ile arama - banka hesaplarından IBAN kontrolü
                    for(Kullanici k : veriYoneticisi.getListe()) {
                        for(String bankaHesabi : k.getBankaHesaplari()) {
                            String[] parcalar = bankaHesabi.split("\\|");
                            if(parcalar.length >= 2 && parcalar[1].equals(hedefBilgi)) {
                                aliciKullanici = k;
                                break;
                            }
                        }
                        if(aliciKullanici != null) break;
                    }

                    if(aliciKullanici == null) {
                        hataGoster("❌ Kullanıcı Bulunamadı!\n\nBu IBAN'a sahip bir kullanıcı bulunamadı.\nLütfen IBAN'ı kontrol ediniz.\n\nIBAN formatı: TR ile başlayan 26 haneli");
                        return;
                    }
                } else {
                    // TC/Vergi No ile arama
                    for(Kullanici k : veriYoneticisi.getListe()) {
                        String kullaniciId = "";
                        if(k instanceof BireyselKullanici) {
                            kullaniciId = ((BireyselKullanici) k).getTcNo();
                        } else if(k instanceof KurumsalKullanici) {
                            kullaniciId = ((KurumsalKullanici) k).getVergiNo();
                        }
                        if(kullaniciId.equals(hedefBilgi)) {
                            aliciKullanici = k;
                            break;
                        }
                    }

                    if(aliciKullanici == null) {
                        hataGoster("❌ Kullanıcı Bulunamadı!\n\nBu TC Kimlik No veya Vergi No'ya sahip bir kullanıcı bulunamadı.\nLütfen numarayı kontrol ediniz.");
                        return;
                    }
                }

                // Kendine gönderme kontrolü
                if(aliciKullanici == aktifKullanici) {
                    hataGoster("❌ Geçersiz İşlem!\n\nKendinize para gönderemezsiniz.\nLütfen farklı bir alıcı seçiniz.");
                    return;
                }

                // Bakiye kontrolü (komisyon dahil)
                double komisyonTutari = aktifKullanici.komisyonHesapla(tutarMiktari);
                double toplamDusulecek = tutarMiktari + komisyonTutari;

                if(aktifKullanici.getBakiye() < toplamDusulecek) {
                    hataGoster("❌ Yetersiz Bakiye!\n\nBakiyeniz: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + "\nGerekli: " + Formatlayici.paraFormatla(toplamDusulecek) + " TL\n  (Transfer: " + Formatlayici.paraFormatla(tutarMiktari) + " TL + Komisyon: " + Formatlayici.paraFormatla(komisyonTutari) + " TL)\n\nLütfen bakiyenizi yükleyin.");
                    return;
                }

                // Transfer işlemini gerçekleştir
                Islem transferIslemi = new ParaTransferi(tutarMiktari, "Transfer", aliciKullanici);
                transferIslemi.gerceklestir(aktifKullanici);
                Formatlayici.logYaz(transferIslemi.logMetniOlustur());
                guncelleUI();
                alanAliciBilgisi.clear();
                alanTutar.clear();
                bilgiGoster("✅ Transfer Başarılı", "💸 Para transferi tamamlandı.\n\nAlıcı: " + aliciKullanici.getAd() + " " + aliciKullanici.getSoyad() + "\nTutar: " + Formatlayici.paraFormatla(tutarMiktari) + " TL\nKomisyon: " + Formatlayici.paraFormatla(komisyonTutari) + " TL\nKalan Bakiye: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + " TL");
            } catch(NumberFormatException ex) {
                hataGoster("❌ Geçersiz Format!\n\nLütfen geçerli bir sayı giriniz.\nÖrnek: 1000.50");
            } catch(Exception hata) {
                hataGoster("❌ Transfer Başarısız!\n\n" + hata.getMessage());
            }
        });

        // Fatura ödeme kartı - Hazır fatura seçenekleri ile
        VBox kartFatura = new VBox(15);
        kartFatura.setStyle(stilKart);
        kartFatura.setPadding(new Insets(20));
        kartFatura.setPrefWidth(350);

        Label faturaBaslik = new Label("💳 Fatura Öde");
        faturaBaslik.setTextFill(Color.WHITE);
        faturaBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));

        // Hazır fatura seçenekleri - Elektrik ve Su için sabit tutarlı butonlar
        Label hazirFaturalarBaslik = new Label("⚡ Hızlı Ödeme (Sabit Tutarlı)");
        hazirFaturalarBaslik.setTextFill(Color.web(renkYaziBeyaz));
        hazirFaturalarBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));

        // Elektrik faturası butonu - Sabit tutar: 250 TL
        Button butonElektrik = new Button("⚡ Elektrik Faturası - 250 TL");
        butonElektrik.setStyle("-fx-background-color: linear-gradient(to right, #FFD700, #FFA500); -fx-text-fill: #1A1A1A; -fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 12; -fx-cursor: hand; -fx-font-size: 14px;");
        butonElektrik.setMaxWidth(Double.MAX_VALUE);
        butonElektrik.setOnAction(e -> {
            try {
                if(aktifKullanici.getBakiye() < 250.0) {
                    hataGoster("❌ Yetersiz Bakiye!\n\nBakiyeniz: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + "\nGerekli: 250.00 TL\n\nLütfen bakiyenizi yükleyin.");
                    return;
                }
                Islem elektrikIslemi = new FaturaOdeme(250.0, "Elektrik Faturası", "Elektrik");
                elektrikIslemi.gerceklestir(aktifKullanici);
                Formatlayici.logYaz(elektrikIslemi.logMetniOlustur());
                guncelleUI();
                bilgiGoster("✅ Ödeme Başarılı", "⚡ Elektrik faturası ödendi.\n\nTutar: 250.00 TL\nKalan Bakiye: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + " TL");
            } catch(Exception hata) {
                hataGoster("❌ Ödeme Başarısız!\n\n" + hata.getMessage());
            }
        });

        // Su faturası butonu - Sabit tutar: 180 TL
        Button butonSu = new Button("💧 Su Faturası - 180 TL");
        butonSu.setStyle("-fx-background-color: linear-gradient(to right, #42A5F5, #1E88E5); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 12; -fx-cursor: hand; -fx-font-size: 14px;");
        butonSu.setMaxWidth(Double.MAX_VALUE);
        butonSu.setOnAction(e -> {
            try {
                if(aktifKullanici.getBakiye() < 180.0) {
                    hataGoster("❌ Yetersiz Bakiye!\n\nBakiyeniz: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + "\nGerekli: 180.00 TL\n\nLütfen bakiyenizi yükleyin.");
                    return;
                }
                Islem suIslemi = new FaturaOdeme(180.0, "Su Faturası", "Su");
                suIslemi.gerceklestir(aktifKullanici);
                Formatlayici.logYaz(suIslemi.logMetniOlustur());
                guncelleUI();
                bilgiGoster("✅ Ödeme Başarılı", "💧 Su faturası ödendi.\n\nTutar: 180.00 TL\nKalan Bakiye: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + " TL");
            } catch(Exception hata) {
                hataGoster("❌ Ödeme Başarısız!\n\n" + hata.getMessage());
            }
        });

        // Diğer faturalar için manuel giriş
        Label digerFaturalarBaslik = new Label("📋 Diğer Faturalar");
        digerFaturalarBaslik.setTextFill(Color.web(renkYaziBeyaz));
        digerFaturalarBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));

        ComboBox<String> kutuFaturaTuru = new ComboBox<>();
        kutuFaturaTuru.getItems().addAll("İnternet", "Doğalgaz", "Telefon", "Diğer");
        kutuFaturaTuru.setValue("İnternet");
        kutuFaturaTuru.setStyle(stilInput);
        kutuFaturaTuru.setMaxWidth(Double.MAX_VALUE);

        TextField alanFaturaTutari = new TextField();
        alanFaturaTutari.setPromptText("Tutar giriniz");
        alanFaturaTutari.setStyle(stilInput);

        Button butonFaturaOde = new Button("💳 Öde");
        butonFaturaOde.setStyle(stilButonAksiyon);
        butonFaturaOde.setMaxWidth(Double.MAX_VALUE);

        butonFaturaOde.setOnAction(e -> {
            try {
                // Boş kontrolü
                if(alanFaturaTutari.getText().trim().isEmpty()) {
                    hataGoster("❌ Eksik Bilgi!\n\nLütfen fatura tutarını giriniz.");
                    return;
                }

                double tutarMiktari = Double.parseDouble(alanFaturaTutari.getText().trim());
                if(tutarMiktari <= 0) {
                    hataGoster("❌ Geçersiz Tutar!\n\nFatura tutarı pozitif bir değer olmalıdır.\nGirdiğiniz tutar: " + tutarMiktari);
                    return;
                }

                // Bakiye kontrolü
                if(aktifKullanici.getBakiye() < tutarMiktari) {
                    hataGoster("❌ Yetersiz Bakiye!\n\nBakiyeniz: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + "\nGerekli: " + Formatlayici.paraFormatla(tutarMiktari) + "\n\nLütfen bakiyenizi yükleyin.");
                    return;
                }

                Islem faturaIslemi = new FaturaOdeme(tutarMiktari, kutuFaturaTuru.getValue() + " Faturası", kutuFaturaTuru.getValue());
                faturaIslemi.gerceklestir(aktifKullanici);
                Formatlayici.logYaz(faturaIslemi.logMetniOlustur());
                guncelleUI();
                alanFaturaTutari.clear();
                bilgiGoster("✅ Ödeme Başarılı", "💳 " + kutuFaturaTuru.getValue() + " faturası ödendi.\n\nTutar: " + Formatlayici.paraFormatla(tutarMiktari) + " TL\nKalan Bakiye: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + " TL");
            } catch(NumberFormatException ex) {
                hataGoster("❌ Geçersiz Format!\n\nLütfen geçerli bir sayı giriniz.\nÖrnek: 150.50");
            } catch(Exception hata) {
                hataGoster("❌ Ödeme Başarısız!\n\n" + hata.getMessage());
            }
        });

        kartFatura.getChildren().addAll(faturaBaslik, hazirFaturalarBaslik, butonElektrik, butonSu, new Separator(), digerFaturalarBaslik, kutuFaturaTuru, alanFaturaTutari, butonFaturaOde);
        kartlarKonteyneri.getChildren().addAll(kartTransfer, kartFatura);
        walletGorunum.getChildren().addAll(lblBaslik, kartlarKonteyneri);
    }

    private void hazirlaProfileView() {
        profilGorunum = new VBox(20);
        profilGorunum.setPadding(new Insets(30));
        profilGorunum.setStyle("-fx-background-color: " + renkArkaPlan + ";");
        Label lblBaslik = new Label("Profil Özelleştirme");
        lblBaslik.setTextFill(Color.WHITE); lblBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        VBox cardProfile = new VBox(15);
        cardProfile.setStyle(stilKart);
        cardProfile.setPadding(new Insets(30)); cardProfile.setMaxWidth(500); cardProfile.setAlignment(Pos.CENTER);

        profilAvatar = new Circle(60);
        profilAvatar.setStroke(Color.web(renkSari));
        profilAvatar.setStrokeWidth(2);
        if(aktifKullanici.getProfilFotoYolu() != null) {
            try { profilAvatar.setFill(new ImagePattern(new Image(aktifKullanici.getProfilFotoYolu())));
            } catch(Exception e) { profilAvatar.setFill(Color.GRAY); }
        } else { profilAvatar.setFill(Color.GRAY); }

        Button btnFotoSec = new Button("Fotoğraf Değiştir");
        btnFotoSec.setStyle("-fx-background-color: transparent; -fx-text-fill: " + renkYaziBeyaz + "; -fx-underline: true; -fx-font-weight: bold;");
        btnFotoSec.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Profil Fotoğrafı Seç");
            fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
            java.io.File selectedFile = fileChooser.showOpenDialog(anaPencere);
            if(selectedFile != null) {
                try {
                    String imagePath = selectedFile.toURI().toString();
                    aktifKullanici.setProfilFotoYolu(imagePath);
                    profilAvatar.setFill(new ImagePattern(new Image(imagePath)));
                    bilgiGoster("Başarılı", "Profil fotoğrafı güncellendi!");
                } catch(Exception ex) { hataGoster("Fotoğraf yüklenemedi."); }
            }
        });

        TextField txtAd = new TextField(aktifKullanici.getAd()); txtAd.setPromptText("Adınız"); txtAd.setStyle(stilInput);
        TextField txtSifre = new TextField(aktifKullanici.getSifre()); txtSifre.setPromptText("Yeni Şifre"); txtSifre.setStyle(stilInput);
        Button btnKaydet = new Button("Bilgileri Güncelle"); btnKaydet.setStyle(stilButonAksiyon);
        btnKaydet.setOnAction(e -> {
            if(txtAd.getText().trim().isEmpty() || txtSifre.getText().trim().isEmpty()) {
                hataGoster("Ad veya Şifre boş bırakılamaz!");
                return;
            }
            aktifKullanici.setAd(txtAd.getText());
            aktifKullanici.setSifre(txtSifre.getText());
            bilgiGoster("Güncellendi", "Profil bilgileriniz başarıyla güncellendi.");
        });
        cardProfile.getChildren().addAll(profilAvatar, btnFotoSec, new Separator(), txtAd, txtSifre, btnKaydet);
        profilGorunum.getChildren().addAll(lblBaslik, cardProfile);
    }

    private void hazirlaAdminView() {
        adminGorunum = new BorderPane();
        adminGorunum.setStyle("-fx-background-color: " + renkArkaPlan + ";");
        Label lblBaslik = new Label("Admin Paneli - Kullanıcı Yönetimi");
        lblBaslik.setTextFill(Color.web(renkSari)); lblBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        lblBaslik.setPadding(new Insets(20));
        adminGorunum.setTop(lblBaslik);

        adminTablosu = new TableView<>();
        adminTablosu.setStyle("-fx-background-color: " + renkPanel + "; -fx-control-inner-background: " + renkPanel + "; -fx-background-color: " + renkPanel + "; -fx-table-cell-border-color: transparent; -fx-text-fill: white;");
        TableColumn<Kullanici, String> colAd = new TableColumn<>("Ad");
        colAd.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAd()));
        TableColumn<Kullanici, String> colBakiye = new TableColumn<>("Bakiye");
        colBakiye.setCellValueFactory(data -> new SimpleStringProperty(Formatlayici.paraFormatla(data.getValue().getBakiye())));
        adminTablosu.getColumns().addAll(colAd, colBakiye);
        adminTablosu.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        adminTablosu.setItems(FXCollections.observableArrayList(veriYoneticisi.getListe()));

        VBox detayPane = new VBox(15);
        detayPane.setPadding(new Insets(20));
        detayPane.setStyle("-fx-background-color: #222; -fx-border-color: #444; -fx-border-width: 0 0 0 1;");
        detayPane.setPrefWidth(550);
        adminPanelAvatar = new Circle(40);
        adminPanelAvatar.setFill(Color.GRAY);
        adminPanelAvatar.setStroke(Color.WHITE);
        Label lblDetayBaslik = new Label("Kullanıcı Detayları");
        lblDetayBaslik.setTextFill(Color.WHITE); lblDetayBaslik.setFont(Font.font(18));
        HBox headerBox = new HBox(15, adminPanelAvatar, lblDetayBaslik);
        headerBox.setAlignment(Pos.CENTER_LEFT);

        HBox adminChartsArea = new HBox(10);
        adminChartsArea.setAlignment(Pos.CENTER);
        PieChart adminGelirGiderChart = new PieChart();
        adminGelirGiderChart.setLabelsVisible(false); adminGelirGiderChart.setTitle("Gelir/Gider"); adminGelirGiderChart.setPrefHeight(150); adminGelirGiderChart.setAnimated(false);
        PieChart adminVarlikChart = new PieChart();
        adminVarlikChart.setLabelsVisible(false); adminVarlikChart.setTitle("Varlıklar"); adminVarlikChart.setPrefHeight(150); adminVarlikChart.setAnimated(false);
        adminChartsArea.getChildren().addAll(adminGelirGiderChart, adminVarlikChart);

        ListView<String> varlikListesi = new ListView<>();
        varlikListesi.setPrefHeight(150);
        varlikListesi.setStyle("-fx-background-color: " + renkPanel + "; -fx-control-inner-background: " + renkPanel + "; -fx-text-fill: white;");
        ListView<String> planliOdemeListesi = new ListView<>();
        planliOdemeListesi.setPrefHeight(100);
        planliOdemeListesi.setStyle("-fx-background-color: " + renkPanel + "; -fx-control-inner-background: " + renkPanel + "; -fx-text-fill: white;");

        TextField txtAdminMiktar = new TextField();
        txtAdminMiktar.setPromptText("Eklenecek Tutar"); txtAdminMiktar.setStyle(stilInput);
        Button btnParaEkle = new Button("Bakiye Ekle"); btnParaEkle.setStyle(stilButonAksiyon);
        Button btnPlanEkle = new Button("+ Planlı Ödeme Ekle");
        btnPlanEkle.setStyle("-fx-background-color: transparent; -fx-border-color: white; -fx-text-fill: white;");

        adminTablosu.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if(newVal != null) {
                if(newVal.getProfilFotoYolu() != null) {
                    try { adminPanelAvatar.setFill(new ImagePattern(new Image(newVal.getProfilFotoYolu())));
                    } catch(Exception e) { adminPanelAvatar.setFill(Color.GRAY); }
                } else { adminPanelAvatar.setFill(Color.GRAY); }

                ObservableList<PieChart.Data> ggData = FXCollections.observableArrayList(
                        new PieChart.Data("Gelir", newVal.getToplamGelir()),
                        new PieChart.Data("Gider", newVal.getToplamGider())
                );
                adminGelirGiderChart.setData(ggData);

                double vNakit = newVal.getBakiye();
                double vBanka = 0;
                double vKripto = 0;
                for(String b : newVal.getBankaHesaplari()) {
                    try { vBanka += Double.parseDouble(b.split("\\|")[2]); } catch(Exception e){}
                }
                for(String k : newVal.getKriptoVarliklar()) {
                    try {
                        String[] p = k.split("\\|");
                        double amt = Double.parseDouble(p[1]);
                        double price = 0;
                        switch(p[0]) {
                            case "BTC": price=fiyatBtcUsd; break;
                            case "ETH": price=fiyatEthUsd; break;
                            case "XAU": price=fiyatXauUsd; break;
                            case "XAG": price=fiyatXagUsd; break;
                            case "USD": price=1.0; break;
                        }
                        vKripto += (amt * price * kurDolar);
                    } catch(Exception e){}
                }
                ObservableList<PieChart.Data> vData = FXCollections.observableArrayList();
                if(vNakit>0) vData.add(new PieChart.Data("Nakit", vNakit));
                if(vBanka>0) vData.add(new PieChart.Data("Banka", vBanka));
                if(vKripto>0) vData.add(new PieChart.Data("Kripto", vKripto));
                adminVarlikChart.setData(vData);

                Platform.runLater(() -> {
                    for(PieChart.Data d : adminGelirGiderChart.getData()) {
                        String renk = "#FFFFFF";
                        String isim = d.getName();
                        if(isim.equals("Gelir")) renk = "#00FF88"; // Açık yeşil
                        else if(isim.equals("Gider")) renk = "#FF6B6B"; // Açık kırmızı
                        d.getNode().setStyle("-fx-pie-color: " + renk + " !important; -fx-background-color: " + renk + " !important;");
                    }
                    adminGelirGiderChart.lookupAll(".chart-pie-label").forEach(n -> n.setStyle("-fx-fill: white; -fx-font-weight: bold;"));
                    adminGelirGiderChart.lookupAll(".chart-pie-label-line").forEach(n -> n.setStyle("-fx-stroke: white;"));

                    for(PieChart.Data d : adminVarlikChart.getData()) {
                        String renk = "#FFFFFF";
                        String isim = d.getName();
                        if(isim.equals("Nakit")) renk = "#4FC3F7"; // Açık mavi
                        else if(isim.equals("Banka")) renk = "#BA68C8"; // Açık mor
                        else if(isim.equals("Kripto")) renk = "#4DB6AC"; // Açık turkuaz
                        d.getNode().setStyle("-fx-pie-color: " + renk + " !important; -fx-background-color: " + renk + " !important;");
                    }
                    adminVarlikChart.lookupAll(".chart-pie-label").forEach(n -> n.setStyle("-fx-fill: white; -fx-font-weight: bold;"));
                    adminVarlikChart.lookupAll(".chart-pie-label-line").forEach(n -> n.setStyle("-fx-stroke: white;"));
                });

                varlikListesi.getItems().clear();
                DecimalFormat df = new DecimalFormat("#,##0.00");
                double toplamVarlik = vNakit + vBanka + vKripto;
                varlikListesi.getItems().add("🔸 NAKİT CÜZDAN: " + df.format(newVal.getBakiye()) + " " + paraBirimi);
                if (!newVal.getBankaHesaplari().isEmpty()) {
                    varlikListesi.getItems().add(""); varlikListesi.getItems().add("🔸 BANKA HESAPLARI:");
                    for(String b : newVal.getBankaHesaplari()) {
                        try { String[] p = b.split("\\|"); double miktar = Double.parseDouble(p[2]); varlikListesi.getItems().add("   • " + p[0] + ": " + df.format(miktar) + " " + paraBirimi); } catch(Exception e){}
                    }
                }
                if (!newVal.getKriptoVarliklar().isEmpty()) {
                    varlikListesi.getItems().add(""); varlikListesi.getItems().add("🔸 KRİPTO & DÖVİZ:");
                    for(String k : newVal.getKriptoVarliklar()) {
                        try {
                            String[] p = k.split("\\|"); String symbol = p[0]; double amount = Double.parseDouble(p[1]);
                            if (amount > 0) {
                                double priceUsd = 0;
                                switch(symbol) { case "BTC": priceUsd=fiyatBtcUsd; break; case "ETH": priceUsd=fiyatEthUsd; break; case "XAU": priceUsd=fiyatXauUsd; break; case "XAG": priceUsd=fiyatXagUsd; break; case "USD": priceUsd=1.0; break; }
                                double valTl = amount * priceUsd * kurDolar;
                                DecimalFormat dfCoin = new DecimalFormat("#.####");
                                varlikListesi.getItems().add("   • " + symbol + ": " + dfCoin.format(amount) + " (≈ " + df.format(valTl) + " TL)");
                            }
                        } catch(Exception e){}
                    }
                }
                varlikListesi.getItems().add(0, "===== TOPLAM VARLIK: " + df.format(toplamVarlik) + " " + paraBirimi + " =====");
                varlikListesi.getItems().add(1, "");
                planliOdemeListesi.getItems().clear();
                for(String p : newVal.getPlanliOdemeler()) {
                    String[] parts = p.split("\\|");
                    planliOdemeListesi.getItems().add(parts[0] + " - " + parts[1] + " (" + parts[2] + " TL)");
                }

                btnParaEkle.setOnAction(e -> {
                    try {
                        double m = Double.parseDouble(txtAdminMiktar.getText());
                        if (m <= 0) throw new Exception("Tutar pozitif olmalı!");
                        newVal.bakiyeEkle(m);
                        newVal.islemEkle("Admin Yüklemesi: +" + m + " TL");
                        adminTablosu.refresh(); txtAdminMiktar.clear();
                        bilgiGoster("Başarılı", "Bakiye eklendi.");
                    } catch(Exception ex) { hataGoster(ex.getMessage()); }
                });

                btnPlanEkle.setOnAction(e -> {
                    planliOdemeEkleDialog(newVal);
                    planliOdemeListesi.getItems().clear();
                    for(String p : newVal.getPlanliOdemeler()) {
                        String[] parts = p.split("\\|");
                        planliOdemeListesi.getItems().add(parts[0] + " - " + parts[1] + " (" + parts[2] + " TL)");
                    }
                });
            }
        });

        // Admin panel label'ları - beyaz renk ile
        Label adminVarlikBaslik = new Label("Varlık Dökümü & Toplam Değer");
        adminVarlikBaslik.setTextFill(Color.web(renkYaziBeyaz));
        adminVarlikBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        Label adminBakiyeBaslik = new Label("Bakiye Yönetimi");
        adminBakiyeBaslik.setTextFill(Color.web(renkYaziBeyaz));
        adminBakiyeBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        Label adminPlanBaslik = new Label("Planlı Ödemeler");
        adminPlanBaslik.setTextFill(Color.web(renkYaziBeyaz));
        adminPlanBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        detayPane.getChildren().addAll(headerBox, adminChartsArea, adminVarlikBaslik, varlikListesi, new Separator(), adminBakiyeBaslik, txtAdminMiktar, btnParaEkle, new Separator(), adminPlanBaslik, planliOdemeListesi, btnPlanEkle);
        SplitPane split = new SplitPane();
        split.setStyle("-fx-background-color: " + renkArkaPlan + "; -fx-control-inner-background: " + renkArkaPlan + ";");
        split.getItems().addAll(adminTablosu, detayPane);
        split.setDividerPositions(0.55);
        adminGorunum.setCenter(split);
    }

    private void guncelleUI() {
        if(aktifKullanici == null) return;

        double toplamVarlikTL = aktifKullanici.getBakiye();
        double varlikNakit = aktifKullanici.getBakiye();
        double varlikBanka = 0;
        double varlikKripto = 0;

        for(String b : aktifKullanici.getBankaHesaplari()) {
            try { String[] parts = b.split("\\|"); double m = Double.parseDouble(parts[2]); varlikBanka += m; toplamVarlikTL += m; } catch(Exception e){}
        }
        for(String k : aktifKullanici.getKriptoVarliklar()) {
            try {
                String[] parts = k.split("\\|"); String symbol = parts[0]; double amount = Double.parseDouble(parts[1]); double priceUsd = 0;
                switch(symbol) { case "BTC": priceUsd=fiyatBtcUsd; break; case "ETH": priceUsd=fiyatEthUsd; break; case "XAU": priceUsd=fiyatXauUsd; break; case "XAG": priceUsd=fiyatXagUsd; break; case "USD": priceUsd=1.0; break; }
                double valTl = amount * priceUsd * kurDolar;
                varlikKripto += valTl; toplamVarlikTL += valTl;
            } catch(Exception e){}
        }

        DecimalFormat dfMoney = new DecimalFormat("#,##0.00");
        DecimalFormat dfCoin = new DecimalFormat("#.####");
        etiketToplamVarlik.setText(dfMoney.format(toplamVarlikTL) + " " + paraBirimi);

        // Varlık detaylarını güncelle
        if(varlikDetaylariListesi != null) {
            varlikDetaylariListesi.getChildren().clear();

            // Nakit
            if(varlikNakit > 0) {
                Label nakitLabel = new Label("💵 Nakit: " + dfMoney.format(varlikNakit) + " " + paraBirimi);
                nakitLabel.setTextFill(Color.web(renkYaziBeyaz)); // Beyaz renk - arka planla kontrast
                nakitLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
                varlikDetaylariListesi.getChildren().add(nakitLabel);
            }

            // Banka hesapları
            if(varlikBanka > 0) {
                Label bankaLabel = new Label("🏦 Banka: " + dfMoney.format(varlikBanka) + " " + paraBirimi);
                bankaLabel.setTextFill(Color.web(renkYaziBeyaz)); // Beyaz renk - arka planla kontrast
                bankaLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
                varlikDetaylariListesi.getChildren().add(bankaLabel);

                // Her banka hesabını ayrı göster
                for(String b : aktifKullanici.getBankaHesaplari()) {
                    try {
                        String[] parts = b.split("\\|");
                        double miktar = Double.parseDouble(parts[2]);
                        if(miktar > 0) {
                            Label bankaDetay = new Label("   • " + parts[0] + ": " + dfMoney.format(miktar) + " " + paraBirimi);
                            bankaDetay.setTextFill(Color.web(renkYaziBeyaz)); // Beyaz renk - daha belirgin
                            bankaDetay.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
                            varlikDetaylariListesi.getChildren().add(bankaDetay);
                        }
                    } catch(Exception e) {}
                }
            }

            // Kripto varlıkları
            for(String k : aktifKullanici.getKriptoVarliklar()) {
                try {
                    String[] parts = k.split("\\|");
                    String symbol = parts[0];
                    double amount = Double.parseDouble(parts[1]);
                    if(amount > 0) {
                        double priceUsd = 0;
                        String sembolAdi = "";
                        switch(symbol) {
                            case "BTC": priceUsd = fiyatBtcUsd; sembolAdi = "Bitcoin"; break;
                            case "ETH": priceUsd = fiyatEthUsd; sembolAdi = "Ethereum"; break;
                            case "XAU": priceUsd = fiyatXauUsd; sembolAdi = "Altın (Ons)"; break;
                            case "XAG": priceUsd = fiyatXagUsd; sembolAdi = "Gümüş (Ons)"; break;
                            case "USD": priceUsd = 1.0; sembolAdi = "Dolar"; break;
                            default: sembolAdi = symbol;
                        }
                        double valTl = amount * priceUsd * kurDolar;
                        Label kriptoLabel = new Label("₿ " + symbol + " (" + sembolAdi + "): " + dfCoin.format(amount) + " ≈ " + dfMoney.format(valTl) + " " + paraBirimi);
                        kriptoLabel.setTextFill(Color.web(renkYaziBeyaz)); // Beyaz renk - arka planla kontrast
                        kriptoLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
                        varlikDetaylariListesi.getChildren().add(kriptoLabel);
                    }
                } catch(Exception e) {}
            }

            if(varlikDetaylariListesi.getChildren().isEmpty()) {
                Label bosLabel = new Label("Henüz varlık yok");
                bosLabel.setTextFill(Color.web(renkYaziSilik));
                bosLabel.setFont(Font.font("Segoe UI", 12));
                varlikDetaylariListesi.getChildren().add(bosLabel);
            }
        }

        Map<String, Double> gelirDetaylari = new HashMap<>();
        double gelir = aktifKullanici.getToplamGelir();
        double gider = aktifKullanici.getToplamGider();
        double komisyon = aktifKullanici.getToplamKomisyon();

        // Detaylı varlık grafiği - Kripto varlıkları ayrı ayrı
        ObservableList<PieChart.Data> varlikData = FXCollections.observableArrayList();
        Map<String, Double> kriptoDetaylari = new HashMap<>();

        if(varlikNakit > 0) varlikData.add(new PieChart.Data("Nakit", varlikNakit));
        if(varlikBanka > 0) varlikData.add(new PieChart.Data("Banka", varlikBanka));

        // Kripto varlıklarını ayrı ayrı hesapla
        for(String k : aktifKullanici.getKriptoVarliklar()) {
            try {
                String[] parts = k.split("\\|");
                String symbol = parts[0];
                double amount = Double.parseDouble(parts[1]);
                if(amount > 0) {
                    double priceUsd = 0;
                    switch(symbol) {
                        case "BTC": priceUsd = fiyatBtcUsd; break;
                        case "ETH": priceUsd = fiyatEthUsd; break;
                        case "XAU": priceUsd = fiyatXauUsd; break;
                        case "XAG": priceUsd = fiyatXagUsd; break;
                        case "USD": priceUsd = 1.0; break;
                    }
                    double valTl = amount * priceUsd * kurDolar;
                    kriptoDetaylari.put(symbol, valTl);
                }
            } catch(Exception e) {}
        }

        // Kripto varlıklarını grafiğe ekle
        for(Map.Entry<String, Double> entry : kriptoDetaylari.entrySet()) {
            if(entry.getValue() > 0) {
                varlikData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
            }
        }

        varlikGrafik.setData(varlikData);

        // Renkleri düzgün ayarla - Daha canlı ve belirgin renkler
        Platform.runLater(() -> {
            for (PieChart.Data d : varlikGrafik.getData()) {
                String renk = "#FFFFFF"; // Varsayılan beyaz
                String isim = d.getName();
                switch(isim) {
                    case "Nakit":
                        renk = "#4FC3F7"; // Açık mavi - daha canlı
                        break;
                    case "Banka":
                        renk = "#BA68C8"; // Açık mor - daha canlı
                        break;
                    case "BTC":
                        renk = "#FF9500"; // Daha canlı turuncu
                        break;
                    case "ETH":
                        renk = "#627EEA"; // Ethereum mavi - zaten canlı
                        break;
                    case "XAU":
                        renk = "#FFD700"; // Altın sarı - zaten canlı
                        break;
                    case "XAG":
                        renk = "#E0E0E0"; // Daha açık gümüş
                        break;
                    case "USD":
                        renk = "#00C853"; // Daha canlı yeşil
                        break;
                    default:
                        renk = "#4DB6AC"; // Açık turkuaz
                }
                // Daha belirgin renk için CSS stilini güçlendir
                d.getNode().setStyle("-fx-pie-color: " + renk + " !important; -fx-background-color: " + renk + " !important;");
            }
            // Add label styling logic here
            gelirGiderGrafik.lookupAll(".chart-pie-label").forEach(n -> n.setStyle("-fx-fill: white; -fx-font-weight: bold;"));
            gelirGiderGrafik.lookupAll(".chart-pie-label-line").forEach(n -> n.setStyle("-fx-stroke: white;"));

            varlikGrafik.lookupAll(".chart-pie-label").forEach(n -> n.setStyle("-fx-fill: white; -fx-font-weight: bold;"));
            varlikGrafik.lookupAll(".chart-pie-label-line").forEach(n -> n.setStyle("-fx-stroke: white;"));
        });

        islemGecmisiKonteyner.getChildren().clear();
        Pattern patternTutar = Pattern.compile(":\\s*([+-]?[\\d\\.]+)\\s*TL");
        Pattern patternKomisyon = Pattern.compile("Komisyon:\\s*([\\d\\.]+)");

        for (int i = aktifKullanici.getIslemGecmisi().size() - 1; i >= 0; i--) {
            String satir = aktifKullanici.getIslemGecmisi().get(i);
            boolean gelirMi = Formatlayici.isGelirIslemi(satir);
            double satirTutar = 0;
            try {
                if(satir.contains("(-") && satir.contains("TL)")) {
                    String part = satir.substring(satir.indexOf("(-") + 2, satir.indexOf("TL)")).trim();
                    satirTutar = Double.parseDouble(part);
                } else {
                    satirTutar = Math.abs(Formatlayici.tutarOku(satir));
                }

                if(gelirMi && satirTutar > 0) {
                    String kategori = "Diğer Gelir"; String kucuk = satir.toLowerCase();
                    if(kucuk.contains("maaş")) kategori = "Maaş"; else if(kucuk.contains("satış")) kategori = "Yatırım Getirisi"; else if(kucuk.contains("transfer") || kucuk.contains("gelen")) kategori = "Gelen Transfer"; else if(kucuk.contains("yükleme")) kategori = "Bakiye Yükleme"; else if(kucuk.contains("admin")) kategori = "Admin Desteği";
                    gelirDetaylari.put(kategori, gelirDetaylari.getOrDefault(kategori, 0.0) + satirTutar);
                }
            } catch(Exception e) { satirTutar = 0; }

            HBox row = new HBox(15);
            row.setAlignment(Pos.CENTER_LEFT); row.setPadding(new Insets(10));
            row.setStyle("-fx-border-color: #333; -fx-border-width: 0 0 1 0;");

            Label icon = new Label(gelirMi ? "▲" : "▼");
            String iconColor = gelirMi ? renkGelir : renkGider;
            icon.setStyle("-fx-background-color: " + iconColor + "; -fx-text-fill: white; -fx-background-radius: 50; -fx-min-width: 30; -fx-min-height: 30; -fx-alignment: center; -fx-font-weight: bold;");

            VBox centerInfo = new VBox(3);
            String baslik = Formatlayici.baslikGetir(satir);
            Label lblBaslik = new Label(baslik);
            lblBaslik.setTextFill(Color.WHITE); lblBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
            Label lblDetay = new Label(satir.length() > 40 ? satir.substring(0, 40) + "..." : satir);
            lblDetay.setTextFill(Color.web(renkYaziBeyaz)); lblDetay.setFont(Font.font("Segoe UI", FontWeight.BOLD, 12));
            centerInfo.getChildren().addAll(lblBaslik, lblDetay);
            HBox.setHgrow(centerInfo, Priority.ALWAYS);

            VBox rightInfo = new VBox(3);
            rightInfo.setAlignment(Pos.CENTER_RIGHT);
            Label lblTutar = new Label((gelirMi ? "+" : "-") + Formatlayici.paraFormatla(satirTutar));
            lblTutar.setTextFill(Color.web(gelirMi ? renkGelir : renkGider));
            lblTutar.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
            rightInfo.getChildren().add(lblTutar);
            row.getChildren().addAll(icon, centerInfo, rightInfo);
            islemGecmisiKonteyner.getChildren().add(row);
        }

        ObservableList<PieChart.Data> chartData = FXCollections.observableArrayList();
        if (kutuDetayliGelir.isSelected()) {
            for(Map.Entry<String, Double> entry : gelirDetaylari.entrySet()) {
                if(entry.getValue() > 0) chartData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
            }
        } else {
            if(gelir > 0) chartData.add(new PieChart.Data("Gelir", gelir));
        }
        if(gider > 0) chartData.add(new PieChart.Data("Gider", gider));
        if(komisyon > 0) chartData.add(new PieChart.Data("Komisyon", komisyon));

        gelirGiderGrafik.setData(chartData);
        Platform.runLater(() -> {
            for (PieChart.Data d : gelirGiderGrafik.getData()) {
                String renk = "#FFFFFF"; // Varsayılan beyaz
                String isim = d.getName();

                // Daha canlı ve belirgin renkler
                if(isim.equals("Gider")) {
                    renk = "#FF6B6B"; // Açık kırmızı
                } else if(isim.equals("Komisyon")) {
                    renk = "#FFB84D"; // Açık turuncu
                } else if(isim.equals("Gelir")) {
                    renk = "#00FF88"; // Açık yeşil
                } else if(isim.equals("Maaş")) {
                    renk = "#4CAF50"; // Daha canlı yeşil
                } else if(isim.equals("Yatırım Getirisi")) {
                    renk = "#00C853"; // Canlı yeşil
                } else if(isim.equals("Gelen Transfer")) {
                    renk = "#00BFA5"; // Turkuaz
                } else if(isim.equals("Bakiye Yükleme")) {
                    renk = "#64DD17"; // Açık yeşil
                } else if(isim.equals("Admin Desteği")) {
                    renk = "#AEEA00"; // Sarı-yeşil
                }

                // Daha belirgin renk için CSS stilini güçlendir
                d.getNode().setStyle("-fx-pie-color: " + renk + " !important; -fx-background-color: " + renk + " !important;");
            }
            // Add label styling logic here
            gelirGiderGrafik.lookupAll(".chart-pie-label").forEach(n -> n.setStyle("-fx-fill: white; -fx-font-weight: bold;"));
            gelirGiderGrafik.lookupAll(".chart-pie-label-line").forEach(n -> n.setStyle("-fx-stroke: white;"));

            varlikGrafik.lookupAll(".chart-pie-label").forEach(n -> n.setStyle("-fx-fill: white; -fx-font-weight: bold;"));
            varlikGrafik.lookupAll(".chart-pie-label-line").forEach(n -> n.setStyle("-fx-stroke: white;"));
        });

        bankaListesiKonteyner.getChildren().clear();
        for(int i=0; i<aktifKullanici.getBankaHesaplari().size(); i++) {
            String b = aktifKullanici.getBankaHesaplari().get(i); String[] parts = b.split("\\|");
            HBox row = new HBox(10); row.setStyle(stilKart); row.setPadding(new Insets(15)); row.setAlignment(Pos.CENTER_LEFT);
            VBox info = new VBox(5); info.getChildren().addAll(new Label(parts[0]){{setTextFill(Color.WHITE); setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));}}, new Label(parts[1]){{setTextFill(Color.web(renkYaziBeyaz)); setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));}});
            HBox.setHgrow(info, Priority.ALWAYS);
            Label bakiyeLbl = new Label(parts[2] + " TL"); bakiyeLbl.setTextFill(Color.WHITE); bakiyeLbl.setFont(Font.font(16));
            Button btnSil = new Button("Sil"); btnSil.setStyle(stilButonSil);
            int finalI = i; btnSil.setOnAction(e -> { aktifKullanici.bankaSil(finalI); guncelleUI(); });
            row.getChildren().addAll(info, bakiyeLbl, btnSil);
            bankaListesiKonteyner.getChildren().add(row);
        }

        // Genel Takvim - Tüm kullanıcıların planlı ödemeleri
        // Planlı ödemeleri tarihe göre gruplayıp gösteriyoruz
        bildirimListesiKonteyner.getChildren().clear();
        DateTimeFormatter tarihFormati = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        LocalDate bugun = LocalDate.now();

        // Tüm kullanıcıların planlı ödemelerini topla ve işle
        // Ödeme bilgilerini saklamak için detaylı yapı kullanıyoruz
        Map<String, List<Map<String, Object>>> takvimOdemeleriDetayli = new HashMap<>();

        for(Kullanici k : veriYoneticisi.getListe()) {
            String kullaniciAdi = k.getAd() + " " + k.getSoyad();
            for(String p : k.getPlanliOdemeler()) {
                String[] parcalar = p.split("\\|");

                // Tutar parse işlemini try-catch dışına alıp güvenli hale getiriyoruz
                double parsedTutar = 0.0;
                try {
                    parsedTutar = Double.parseDouble(parcalar[2]);
                } catch (Exception e) { parsedTutar = 0.0; }

                try {
                    // Tarihi parse et ve kalan günü hesapla
                    LocalDate odemeTarihi = LocalDate.parse(parcalar[0], tarihFormati);
                    long kalanGun = ChronoUnit.DAYS.between(bugun, odemeTarihi);

                    // Ödeme durumunu belirle (bugünden önceyse ödendi, değilse bekliyor)
                    String odemeDurumu;
                    Color durumRengi;
                    boolean odendiMi = kalanGun < 0;
                    if(odendiMi) {
                        odemeDurumu = "✅ Ödendi";
                        durumRengi = Color.web(renkBasari);
                    } else if(kalanGun == 0) {
                        odemeDurumu = "⚠️ Bugün";
                        durumRengi = Color.web(renkUyari);
                    } else {
                        odemeDurumu = "⏳ Bekliyor";
                        durumRengi = Color.web(renkBilgi);
                    }

                    // Kalan gün bilgisini hazırla
                    String kalanGunBilgisi;
                    if(odendiMi) {
                        kalanGunBilgisi = " (" + Math.abs(kalanGun) + " gün önce ödendi)";
                    } else if(kalanGun == 0) {
                        kalanGunBilgisi = " (Bugün son gün!)";
                    } else {
                        kalanGunBilgisi = " (" + kalanGun + " gün kaldı)";
                    }

                    // Tarihe göre grupla - detaylı bilgi sakla
                    if(!takvimOdemeleriDetayli.containsKey(parcalar[0])) {
                        takvimOdemeleriDetayli.put(parcalar[0], new ArrayList<>());
                    }

                    // Ödeme detaylarını sakla
                    Map<String, Object> odemeDetayi = new HashMap<>();
                    odemeDetayi.put("kullanici", k);
                    odemeDetayi.put("kullaniciAdi", kullaniciAdi);
                    odemeDetayi.put("aciklama", parcalar[1]);
                    odemeDetayi.put("tutar", parsedTutar); // Düzeltilmiş tutarı kullan
                    odemeDetayi.put("tutarStr", parcalar[2]);
                    odemeDetayi.put("durum", odemeDurumu);
                    odemeDetayi.put("kalanGun", kalanGun);
                    odemeDetayi.put("odendiMi", odendiMi);
                    odemeDetayi.put("kalanGunBilgisi", kalanGunBilgisi);
                    odemeDetayi.put("raw", p); // Orijinal string'i sakla silmek için

                    takvimOdemeleriDetayli.get(parcalar[0]).add(odemeDetayi);
                } catch(Exception e) {
                    // Tarih parse edilemezse eski formatta göster
                    if(!takvimOdemeleriDetayli.containsKey(parcalar[0])) {
                        takvimOdemeleriDetayli.put(parcalar[0], new ArrayList<>());
                    }
                    Map<String, Object> odemeDetayi = new HashMap<>();
                    odemeDetayi.put("kullanici", k);
                    odemeDetayi.put("kullaniciAdi", kullaniciAdi);
                    odemeDetayi.put("aciklama", parcalar[1]);
                    odemeDetayi.put("tutar", parsedTutar); // Düzeltilmiş tutarı kullan
                    odemeDetayi.put("tutarStr", parcalar[2]);
                    odemeDetayi.put("durum", "");
                    odemeDetayi.put("kalanGun", 0L);
                    odemeDetayi.put("odendiMi", false);
                    odemeDetayi.put("kalanGunBilgisi", "");
                    takvimOdemeleriDetayli.get(parcalar[0]).add(odemeDetayi);
                }
            }
        }

        // Tarihe göre sırala ve göster - Hemen Öde butonları ile
        List<String> siralanmisTarihler = new ArrayList<>(takvimOdemeleriDetayli.keySet());
        siralanmisTarihler.sort(String::compareTo);

        if(siralanmisTarihler.isEmpty()) {
            Label bosLabel = new Label("Henüz planlı ödeme yok");
            bosLabel.setTextFill(Color.web(renkYaziSilik));
            bosLabel.setFont(Font.font("Segoe UI", 14));
            bildirimListesiKonteyner.getChildren().add(bosLabel);
        } else {
            for(String tarih : siralanmisTarihler) {
                Label tarihBaslik = new Label("📅 " + tarih);
                tarihBaslik.setTextFill(Color.web(renkSari));
                tarihBaslik.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
                bildirimListesiKonteyner.getChildren().add(tarihBaslik);

                for(Map<String, Object> odemeDetayi : takvimOdemeleriDetayli.get(tarih)) {
                    Kullanici odemeKullanici = (Kullanici) odemeDetayi.get("kullanici");
                    String kullaniciAdi = (String) odemeDetayi.get("kullaniciAdi");
                    String aciklama = (String) odemeDetayi.get("aciklama");
                    double tutarMiktari = (Double) odemeDetayi.get("tutar");
                    String tutarStr = (String) odemeDetayi.get("tutarStr");
                    String odemeDurumu = (String) odemeDetayi.get("durum");
                    String kalanGunBilgisi = (String) odemeDetayi.get("kalanGunBilgisi");
                    boolean odendiMi = (Boolean) odemeDetayi.get("odendiMi");

                    // Ödeme satırı için HBox oluştur
                    HBox odemeSatiri = new HBox(10);
                    odemeSatiri.setAlignment(Pos.CENTER_LEFT);
                    odemeSatiri.setPadding(new Insets(5, 0, 5, 0));

                    // Ödeme bilgisi label'ı
                    String odemeBilgisi = "   • " + kullaniciAdi + " - " + aciklama + " (" + tutarStr + " TL) - " + odemeDurumu + kalanGunBilgisi;
                    Label odemeLabel = new Label(odemeBilgisi);
                    odemeLabel.setTextFill(Color.WHITE);
                    odemeLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
                    HBox.setHgrow(odemeLabel, Priority.ALWAYS);

                    // Durum rengini ayarla
                    if(odemeDurumu.contains("✅ Ödendi")) {
                        odemeLabel.setTextFill(Color.web(renkBasari));
                    } else if(odemeDurumu.contains("⚠️ Bugün")) {
                        odemeLabel.setTextFill(Color.web(renkUyari));
                    } else if(odemeDurumu.contains("⏳ Bekliyor")) {
                        odemeLabel.setTextFill(Color.web(renkBilgi));
                    }

                    // Hemen Öde butonu - sadece ödenmemiş ödemeler için
                    if(!odendiMi && odemeKullanici == aktifKullanici) {
                        Button hemenOdeButonu = new Button("💳 Hemen Öde");
                        hemenOdeButonu.setStyle("-fx-background-color: linear-gradient(to right, " + renkBasari + ", #00C853); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 6 15; -fx-cursor: hand; -fx-font-size: 12px;");
                        hemenOdeButonu.setOnAction(e -> {
                            // Onay dialogu göster
                            Alert onayDialogu = new Alert(Alert.AlertType.CONFIRMATION);
                            onayDialogu.setTitle("💳 Ödeme Onayı");
                            onayDialogu.setHeaderText("Ödemeyi Onaylıyor musunuz?");
                            onayDialogu.setContentText("Ödeme Detayları:\n\n" +
                                    "Açıklama: " + aciklama + "\n" +
                                    "Tutar: " + Formatlayici.paraFormatla(tutarMiktari) + " TL\n" +
                                    "Tarih: " + tarih + "\n\n" +
                                    "Bakiyeniz: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + " TL");
                            onayDialogu.getDialogPane().setStyle("-fx-background-color: " + renkPanel + "; -fx-text-fill: white; -fx-background-radius: 15;");
                            onayDialogu.getDialogPane().lookup(".content.label").setStyle("-fx-text-fill: " + renkYaziBeyaz + "; -fx-font-size: 14px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");

                            onayDialogu.showAndWait().ifPresent(response -> {
                                if(response == ButtonType.OK) {
                                    try {
                                        // Bakiye kontrolü
                                        if(aktifKullanici.getBakiye() < tutarMiktari) {
                                            hataGoster("❌ Yetersiz Bakiye!\n\nBakiyeniz: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + "\nGerekli: " + Formatlayici.paraFormatla(tutarMiktari) + " TL\n\nLütfen bakiyenizi yükleyin.");
                                            return;
                                        }

                                        // Fatura ödeme işlemini gerçekleştir
                                        Islem faturaIslemi = new FaturaOdeme(tutarMiktari, aciklama, aciklama);
                                        faturaIslemi.gerceklestir(aktifKullanici);
                                        Formatlayici.logYaz(faturaIslemi.logMetniOlustur());

                                        // Planlı ödemeyi listeden kaldır
                                        aktifKullanici.getPlanliOdemeler().removeIf(odeme -> odeme.equals(odemeDetayi.get("raw")));

                                        guncelleUI();
                                        bilgiGoster("✅ Ödeme Başarılı", "💳 " + aciklama + " ödendi.\n\nTutar: " + Formatlayici.paraFormatla(tutarMiktari) + " TL\nKalan Bakiye: " + Formatlayici.paraFormatla(aktifKullanici.getBakiye()) + " TL");
                                    } catch(Exception hata) {
                                        hataGoster("❌ Ödeme Başarısız!\n\n" + hata.getMessage());
                                    }
                                }
                            });
                        });
                        odemeSatiri.getChildren().addAll(odemeLabel, hemenOdeButonu);
                    } else {
                        odemeSatiri.getChildren().add(odemeLabel);
                    }

                    bildirimListesiKonteyner.getChildren().add(odemeSatiri);
                }
                bildirimListesiKonteyner.getChildren().add(new Label("")); // Boş satır
            }
        }

        kriptoListesiKonteyner.getChildren().clear();
        kriptoListesiKonteyner.getChildren().add(createCryptoCard("BTC", "Bitcoin", fiyatBtcUsd));
        kriptoListesiKonteyner.getChildren().add(createCryptoCard("ETH", "Ethereum", fiyatEthUsd));
        kriptoListesiKonteyner.getChildren().add(createCryptoCard("USD", "Dolar", 1.0));
        kriptoListesiKonteyner.getChildren().add(createCryptoCard("XAU", "Altın (Ons)", fiyatXauUsd));
        kriptoListesiKonteyner.getChildren().add(createCryptoCard("XAG", "Gümüş (Ons)", fiyatXagUsd));
    }

    /**
     * Başarılı işlemler için bilgi mesajı gösterir
     * Template'e uygun stil ve format kullanır
     */
    private void bilgiGoster(String baslik, String mesaj) {
        Alert bilgiDialogu = new Alert(Alert.AlertType.INFORMATION);
        bilgiDialogu.setTitle(baslik);
        bilgiDialogu.setHeaderText(null);
        bilgiDialogu.setContentText(mesaj);
        // Template'e uygun stil
        bilgiDialogu.getDialogPane().setStyle("-fx-background-color: " + renkPanel + "; -fx-text-fill: white; -fx-background-radius: 15;");
        bilgiDialogu.getDialogPane().lookup(".content.label").setStyle("-fx-text-fill: " + renkBasari + "; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");
        bilgiDialogu.show();
    }

    /**
     * Hata durumları için hata mesajı gösterir
     * Template'e uygun stil ve format kullanır
     */
    private void hataGoster(String mesaj) {
        Alert hataDialogu = new Alert(Alert.AlertType.ERROR);
        hataDialogu.setTitle("❌ Hata");
        hataDialogu.setHeaderText(null);
        hataDialogu.setContentText(mesaj);
        // Template'e uygun stil
        hataDialogu.getDialogPane().setStyle("-fx-background-color: " + renkPanel + "; -fx-text-fill: white; -fx-background-radius: 15;");
        hataDialogu.getDialogPane().lookup(".content.label").setStyle("-fx-text-fill: " + renkHata + "; -fx-font-size: 15px; -fx-font-weight: bold; -fx-font-family: 'Segoe UI';");
        hataDialogu.show();
    }
}