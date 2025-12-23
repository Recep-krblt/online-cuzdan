package com.onlinecuzdan.mainapp;

/**
 * Güçlü Şifre Doğrulama Yardımcı Sınıfı
 */
public class SifreDogrulayici {
    
    /**
     * Şifrenin güçlü olup olmadığını kontrol eder
     * @param sifre Kontrol edilecek şifre
     * @return Hata mesajı (null ise şifre geçerli)
     */
    public static String sifreKontrolEt(String sifre) {
        if (sifre == null || sifre.length() < 8) {
            return "Şifre en az 8 karakter olmalıdır!";
        }
        
        boolean buyukHarfVar = false;
        boolean kucukHarfVar = false;
        boolean rakamVar = false;
        boolean ozelKarakterVar = false;
        
        for (char c : sifre.toCharArray()) {
            if (Character.isUpperCase(c)) {
                buyukHarfVar = true;
            } else if (Character.isLowerCase(c)) {
                kucukHarfVar = true;
            } else if (Character.isDigit(c)) {
                rakamVar = true;
            } else if ("!@#$%^&*()_+-=[]{}|;:,.<>?".indexOf(c) >= 0) {
                ozelKarakterVar = true;
            }
        }
        
        if (!buyukHarfVar) {
            return "Şifre en az 1 büyük harf içermelidir!";
        }
        if (!kucukHarfVar) {
            return "Şifre en az 1 küçük harf içermelidir!";
        }
        if (!rakamVar) {
            return "Şifre en az 1 rakam içermelidir!";
        }
        if (!ozelKarakterVar) {
            return "Şifre en az 1 özel karakter (!@#$%^&* vb.) içermelidir!";
        }
        
        return null; // Şifre geçerli
    }
}



