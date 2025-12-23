# NESNE YÖNELİMLİ PROGRAMLAMA PROJESİ - GEREKSİNİMLER ÖZETİ

## 📋 GENEL BAKIŞ
- **Toplam Puan:** 100 puan (+20 bonus)
- **Grup:** 2 kişilik (zorunlu)
- **Teslim:** Proje + Rapor (PDF/DOCX)

---

## 1️⃣ SINIF ORGANİZASYONU (10 Puan)

### Minimum Sınıf Sayıları:
- ✅ **1 Ana Sınıf** (main metodu olan)
- ✅ **2 Abstract Sınıf** (her birinde 2 abstract + 2 concrete metot)
- ✅ **4 Alt Sınıf** (en az 2 farklı kalıtım zincirinde)
- ✅ **2 Interface** (her birinde en az 3 metot)
- ✅ **2 Yardımcı Sınıf** (Formatlayici, VeriYoneticisi vb.)
- ✅ **2 Özel Exception** (Custom Exception)

**TOPLAM: En az 10 farklı sınıf**

### Kod Standartları:
- Her sınıf ayrı .java dosyası
- PascalCase (sınıf), camelCase (değişken/metot)
- Anlamlı paket yapısı
- Açıklayıcı yorumlar

---

## 2️⃣ DEĞİŞKEN TİPLERİ VE OPERATÖRLER (8 Puan)

### Primitive Tipler (Hepsi Kullanılmalı):
- `byte`, `short`, `int`, `long`
- `float`, `double`
- `char`, `boolean`

### Wrapper Sınıflar (En az 3 tanesi):
- `Integer`, `Double`, `Long`, `Float`, `Boolean`, `Character`, `Short`, `Byte`

### Operatörler:
- ✅ **Aritmetik:** `+`, `-`, `*`, `/`, `%` (hepsi kullanılmalı)
- ✅ **Mantıksal/Karşılaştırma:** En az 4 farklı (`&&`, `||`, `!`, `<`, `>`, `<=`, `>=`, `==`, `!=`)

### String İşlemleri:
- ✅ **En az 7 farklı String metodu:**
  - `substring`, `replace`, `indexOf`, `lastIndexOf`, `contains`, `startsWith`, `endsWith`, `toLowerCase`, `toUpperCase`, `charAt`, `equals`, `compareTo`, `split` vb.

### Tip Dönüşümü:
- ✅ 1 implicit (otomatik)
- ✅ 1 explicit (manuel)

---

## 3️⃣ ENCAPSULATION VE VERİ BÜTÜNLÜĞÜ (12 Puan)

### Encapsulation Kuralları:
- ✅ Tüm sınıf alanları **private**
- ✅ Her sınıfta en az **4 alan**
- ✅ Her alan için **getter/setter** (gerekçeli istisnalar hariç)

### Constructor:
- ✅ En az **2 farklı sınıfta** constructor overloading

### Setter Kontrolleri (En az 5 setter'da):
- ✅ Null kontrolü
- ✅ Aralık kontrolü (örn: 0-100)
- ✅ Özel Exception fırlatma

---

## 4️⃣ KALITIM, ABSTRACT VE POLİMORFİZM (25 Puan)

### Kalıtım Hiyerarşileri:
- ✅ En az **2 farklı kalıtım zinciri**
  - Örnek: `Kullanici → BireyselKullanici`
  - Örnek: `Islem → ParaTransferi`

### Abstract Sınıflar:
- ✅ En az **2 abstract sınıf**
- ✅ Her birinde: **2 abstract metot** + **2 concrete metot**

### Interface:
- ✅ En az **2 interface**
- ✅ Her interface'te: **en az 3 metot**
- ✅ En az 1 sınıf hem kalıtım hem interface kullanmalı

### Polimorfizm:
- ✅ En az **5 metot override**
- ✅ En az **3 metot overload**
- ✅ Dinamik polimorfizm örneği:
  ```java
  UstSinif ref = new AltSinif();
  ref.birMetot(); // override edilmiş davranış
  ```

---

## 5️⃣ GENERICS VE COLLECTIONS (15 Puan)

### Generics:
- ✅ En az **1 generic sınıf** (`Kutu<T>`, `Depo<E>` vb.)
- ✅ En az **2 generic metot**
- ✅ Wildcard kullanımı: `List<?>`, `List<? extends Number>`, `List<? super Integer>` (en az biri)

### Collections Framework:
- ✅ En az **3 farklı koleksiyon türü:**
  - `ArrayList`, `LinkedList`
  - `HashMap`, `TreeMap`
  - `HashSet`, `TreeSet`
- ✅ Interface referansı kullanımı: `List<Ogrenci> ogrenciler = new ArrayList<>();`

### Koleksiyon İşlemleri (Her koleksiyonda):
- ✅ Ekleme (`add`/`put`)
- ✅ Silme (`remove`)
- ✅ Güncelleme (`set`/`replace`)
- ✅ Arama (`contains`, `get`, `indexOf`)
- ✅ Sıralama (`Collections.sort`, `sort`)

---

## 6️⃣ TARİH/SAAT İŞLEMLERİ (5 Puan)

### Kullanılacak Sınıflar (En az 2 tanesi):
- `Date`
- `LocalDate`
- `LocalDateTime`
- `DateTimeFormatter`

### İşlemler (En az biri):
- ✅ Formatlama
- ✅ Karşılaştırma (`isBefore`, `isAfter`, `compareTo`)
- ✅ Hesaplama (gün ekleme/çıkarma)

---

## 7️⃣ EXCEPTION YÖNETİMİ (10 Puan)

### Try-Catch:
- ✅ En az **5 try-catch bloğu**
- ✅ En az **3 farklı exception türü** yakalanmalı:
  - `NullPointerException`, `ArithmeticException`, `ArrayIndexOutOfBoundsException`, `IOException` vb.

### Özel Exception:
- ✅ En az **2 custom exception** sınıfı
- ✅ Anlamlı yerlerde fırlatılmalı

### Exception İletimi:
- ✅ En az 1 metot `throws` kullanmalı
- ✅ En az 1 `finally` bloğu
- ✅ En az 2 yerde çoklu catch (`catch (OzelException e)`, `catch (Exception e)`)

---

## 8️⃣ DOSYA İŞLEMLERİ (I/O) (8 Puan)

### Kullanılacak Yapılar (En az 2 tanesi):
- ✅ `Scanner` ile dosyadan okuma (`Scanner(File)`)
- ✅ `BufferedReader + FileReader`
- ✅ `FileWriter + BufferedWriter`

### İşlemler:
- ✅ En az **1 dosyaya yazma**
- ✅ En az **1 dosyadan okuma**
- ✅ `hasNext`, `hasNextLine`, `hasNextInt` kontrolleri
- ✅ Relative/absolute path kullanımı

---

## 9️⃣ DÖNGÜLER, DİZİLER, KOŞULLAR (7 Puan)

### Döngüler (En az 4 farklı):
- ✅ `for`
- ✅ `while`
- ✅ `do-while`
- ✅ `for-each`

### Koşul Yapıları (En az 3 farklı):
- ✅ `if-else` zinciri
- ✅ `switch-case` (en az 4 case)
- ✅ Koşullu işleç (`?:`)

### Diziler:
- ✅ En az **1 tek boyutlu dizi**
- ✅ En az **1 çok boyutlu dizi**

---

## 🔟 STATİK ÜYELER VE YARDIMCI YAPILAR (5 Puan)

### Statik Üyeler:
- ✅ En az **2 sınıfta static alan**
- ✅ En az **2 static metot**

### Platform Bağımsızlık:
- ✅ `System.getProperty("file.separator")` gibi kullanımlar

---

## 1️⃣1️⃣ KONSOL MENÜSÜ (7 Puan)

### Menü Gereksinimleri:
- ✅ En az **8 maddeli ana menü**
- ✅ Döngü içinde kullanıcı seçimi
- ✅ Her seçim bir metot/sınıf fonksiyonunu tetikler
- ✅ Hatalı girişlerde uyarı
- ✅ Çıkış seçeneği ile döngü sonlandırma

---

## 1️⃣2️⃣ BONUS ÖZELLİKLER (+20 Puan)

Bu özellikler zorunlu değil, ekstra puan için:
- ✅ JavaFX GUI (mevcut projede var!)
- ✅ Swing arayüzü
- ✅ JSON/XML okuma-yazma
- ✅ Socket programlama
- ✅ Enum kullanımı
- ✅ Lambda ifadeleri, Stream API
- ✅ Renkli konsol çıktıları
- ✅ Veritabanı kullanımı

---

## 📊 PUAN DAĞILIMI ÖZETİ

| Bölüm | Puan |
|-------|------|
| 1. Sınıf organizasyonu | 10 |
| 2. Değişken tipleri, operatörler | 8 |
| 3. Encapsulation, constructor | 12 |
| 4. Kalıtım, abstract, interface, polimorfizm | 25 |
| 5. Generics ve Collections | 15 |
| 6. Exception yönetimi | 10 |
| 7. I/O işlemleri | 8 |
| 8. Döngüler, diziler, koşullar, menü | 7 |
| 9. Statik üyeler, tarih/saat | 5 |
| **TOPLAM** | **100** |
| **BONUS** | **+20** |

---

## 📝 RAPOR GEREKSİNİMLERİ

### Rapor Bölümleri:
1. **Kapak Sayfası** (logo, öğrenci bilgileri, tarih)
2. **İçindekiler**
3. **Giriş** (problem tanımı, amaç, kapsam)
4. **Sistem Analizi ve Tasarımı** (UML diyagramı, paket yapısı)
5. **Geliştirme ve Sistem** (teknolojiler, kod açıklamaları, ekran görüntüleri)
6. **Test ve Sonuçlar** (test senaryoları, hata durumları)
7. **Sonuç ve Değerlendirme**
8. **Kaynakça** (IEEE formatı)
9. **Ekler** (UML diyagramları, uzun kod blokları)

### Görev Dağılımı Tablosu:
Raporda mutlaka her öğrencinin sorumlu olduğu modüller/sınıflar net bir şekilde belirtilmelidir.

---

## ✅ KONTROL LİSTESİ

Projenizi teslim etmeden önce bu listeyi kontrol edin:

- [ ] En az 10 farklı sınıf var mı?
- [ ] 2 abstract sınıf ve 2 interface var mı?
- [ ] Tüm primitive tipler kullanıldı mı?
- [ ] En az 7 String metodu kullanıldı mı?
- [ ] Tüm alanlar private ve getter/setter var mı?
- [ ] En az 2 kalıtım zinciri var mı?
- [ ] En az 5 override, 3 overload var mı?
- [ ] Generic sınıf ve metotlar var mı?
- [ ] En az 3 farklı koleksiyon kullanıldı mı?
- [ ] Tarih/saat işlemleri var mı?
- [ ] En az 5 try-catch bloğu var mı?
- [ ] 2 custom exception var mı?
- [ ] Dosya okuma/yazma işlemleri var mı?
- [ ] 4 farklı döngü kullanıldı mı?
- [ ] Tek ve çok boyutlu diziler var mı?
- [ ] 8 maddeli menü var mı?
- [ ] Rapor hazırlandı mı?
- [ ] Görev dağılımı tablosu var mı?

---

## 💡 İPUÇLARI

1. **Erken Başlayın:** Proje kapsamlı, zaman alıcı
2. **Görev Paylaşımı:** Her öğrenci net sorumluluk alanı belirlemeli
3. **Test Edin:** Her özelliği test edin
4. **Dokümantasyon:** Kod yorumlarını unutmayın
5. **Rapor:** Sadece ekran görüntüsü değil, açıklayıcı metin önemli

---

**Başarılar! 🚀**



