package com.onlinecuzdan.mainapp;

/**
 * TC Kimlik Numarası Doğrulama Yardımcı Sınıfı
 * Gerçek TC kimlik algoritmasını kullanır
 */
public class TcKimlikDogrulayici {
    
    /**
     * TC Kimlik numarasını doğrular
     * @param tcNo TC kimlik numarası
     * @return true eğer geçerli bir TC kimlik numarası ise
     */
    public static boolean tcKimlikDogrula(String tcNo) {
        if (tcNo == null || tcNo.length() != 11) {
            return false;
        }
        
        // Sadece rakam olmalı
        if (!tcNo.matches("\\d+")) {
            return false;
        }
        
        // İlk hane 0 olamaz
        if (tcNo.charAt(0) == '0') {
            return false;
        }
        
        // TC kimlik algoritması
        int[] haneler = new int[11];
        for (int i = 0; i < 11; i++) {
            haneler[i] = Character.getNumericValue(tcNo.charAt(i));
        }
        
        // 10. hane kontrolü: İlk 9 hanenin tek sıradaki (1,3,5,7,9) toplamının 7 katından
        // çift sıradaki (2,4,6,8) toplamını çıkar, mod 10 al = 10. hane
        int tekToplam = haneler[0] + haneler[2] + haneler[4] + haneler[6] + haneler[8];
        int ciftToplam = haneler[1] + haneler[3] + haneler[5] + haneler[7];
        int onuncuHane = (tekToplam * 7 - ciftToplam) % 10;
        if (onuncuHane < 0) {
            onuncuHane += 10;
        }
        if (onuncuHane != haneler[9]) {
            return false;
        }
        
        // 11. hane kontrolü: İlk 10 hanenin toplamının mod 10'u = 11. hane olmalı
        int ilkOnToplam = 0;
        for (int i = 0; i < 10; i++) {
            ilkOnToplam += haneler[i];
        }
        if (ilkOnToplam % 10 != haneler[10]) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Test için geçerli TC kimlik numarası oluşturur
     * @param ilk9Hane İlk 9 hane (test için)
     * @return Geçerli 11 haneli TC kimlik numarası
     */
    public static String gecerliTcOlustur(String ilk9Hane) {
        if (ilk9Hane == null || ilk9Hane.length() != 9 || !ilk9Hane.matches("\\d+")) {
            return null;
        }
        
        int[] haneler = new int[11];
        for (int i = 0; i < 9; i++) {
            haneler[i] = Character.getNumericValue(ilk9Hane.charAt(i));
        }
        
        // 10. hane hesapla
        int tekToplam = haneler[0] + haneler[2] + haneler[4] + haneler[6] + haneler[8];
        int ciftToplam = haneler[1] + haneler[3] + haneler[5] + haneler[7];
        int onuncuHane = (tekToplam * 7 - ciftToplam) % 10;
        if (onuncuHane < 0) {
            onuncuHane += 10;
        }
        haneler[9] = onuncuHane;
        
        // 11. hane hesapla
        int ilkOnToplam = 0;
        for (int i = 0; i < 10; i++) {
            ilkOnToplam += haneler[i];
        }
        haneler[10] = ilkOnToplam % 10;
        
        StringBuilder tc = new StringBuilder();
        for (int i = 0; i < 11; i++) {
            tc.append(haneler[i]);
        }
        return tc.toString();
    }
}

