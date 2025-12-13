# 🚀 HIZLI BAŞLANGIÇ REHBERİ

## 5 Dakikada Uygulamayı Çalıştırın!

### ⚡ ADIM 1: API URL'ini Ayarla (30 saniye)

**Dosya:** `app/src/main/java/com/example/amator_bitlik/util/Constants.kt`

✅ **URL zaten ayarlandı!** Siteniz: https://ta4aqg.tr/

API endpoint'i:
```kotlin
const val BASE_URL = "https://ta4aqg.tr/"
```

API adresi:
```
https://ta4aqg.tr/wp-json/amator-bitlik/v1/listings
```

⚠️ **NOT:** Eğer farklı bir URL kullanmak isterseniz Constants.kt dosyasından değiştirebilirsiniz.

---

### ⚡ ADIM 2: Gradle Sync (1 dakika)

Android Studio'da:
1. Menüden: **File > Sync Project with Gradle Files**
2. Sağ altta "Gradle sync" tamamlanana kadar bekleyin
3. ✅ "BUILD SUCCESSFUL" mesajını görün

---

### ⚡ ADIM 3: Uygulamayı Çalıştır (2 dakika)

1. Yeşil **▶ Run** butonuna tıklayın (veya **Shift+F10**)
2. Emulator veya gerçek cihaz seçin
3. Uygulamanın açılmasını bekleyin

---

### ⚡ ADIM 4: Test Et (1 dakika)

✅ **Başarılı:** İlanlar listeleniyorsa tamamdır!  
❌ **Hata:** Hata mesajı görüyorsanız aşağıdaki kontrolleri yapın:

---

## 🔍 Hızlı Hata Kontrolü

### Problem: "Network Error" veya boş liste

#### Kontrol 1: URL Doğru mu?
```kotlin
// Constants.kt dosyasını açın
const val BASE_URL = "https://siteniz.com/"  // ✅ Doğru
const val BASE_URL = "https://siteniz.com"   // ❌ Yanlış (sonda / yok)
const val BASE_URL = "siteniz.com/"          // ❌ Yanlış (https:// yok)
```

#### Kontrol 2: API Çalışıyor mu?
Tarayıcıda bu URL'i açın:
```
https://ta4aqg.tr/wp-json/amator-bitlik/v1/listings
```

**Beklenen sonuç:** JSON formatında ilanlar görmelisiniz.

#### Kontrol 3: İnternet Var mı?
- Emulator'de internet bağlantısı olmalı
- Gerçek cihazda Wi-Fi veya data açık olmalı

---

### Problem: Görseller Yüklenmiyor

#### HTTP kullanıyorsanız:
`AndroidManifest.xml` dosyasını açın ve ekleyin:
```xml
<application
    android:usesCleartextTraffic="true"
    ...>
```

#### Görsel URL'leri kontrol edin:
```json
// API response'unda görseller tam URL olmalı:
"images": [
    "https://siteniz.com/wp-content/uploads/image.jpg"  // ✅ Doğru
    "/wp-content/uploads/image.jpg"                     // ❌ Yanlış
    "image.jpg"                                          // ❌ Yanlış
]
```

---

## 📋 API Response Format Kontrolü

WordPress eklentinizin döndürdüğü JSON bu formatta olmalı:

```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "title": "İlan Başlığı",
      "description": "Açıklama",
      "price": "1000 TL",
      "category": "Kategori",
      "location": "Şehir",
      "date": "2024-01-15",
      "author": "Kullanıcı",
      "images": ["url1", "url2"],
      "thumbnail": "thumb_url",
      "status": "Aktif"
    }
  ],
  "total": 10,
  "page": 1,
  "perPage": 20
}
```

**Farklı format kullanıyorsanız:**
- `data/model/Listing.kt` dosyasını güncelleyin
- `@SerializedName` kullanarak field mapping yapın

---

## 🎯 Hızlı Test Senaryoları

### ✅ Test 1: Ana Sayfa (10 saniye)
1. Uygulamayı aç
2. İlanları gör
3. ✅ BAŞARILI

### ✅ Test 2: Detay Sayfası (15 saniye)
1. Bir ilana tıkla
2. Detay sayfası açılsın
3. Görseller yüklensin
4. Geri butonuna bas
5. ✅ BAŞARILI

### ✅ Test 3: Yenileme (5 saniye)
1. Sağ üstteki yenileme butonuna bas
2. İlanlar yeniden yüklensin
3. ✅ BAŞARILI

---

## 🆘 Acil Yardım

### Logcat'i Kontrol Edin
1. Android Studio'da **Alt+6** (Logcat)
2. Filtre: `amator` veya `Retrofit`
3. Hata mesajlarını okuyun

### En Sık Karşılaşılan Hatalar

| Hata | Çözüm |
|------|-------|
| `UnknownHostException` | BASE_URL yanlış veya internet yok |
| `JsonSyntaxException` | API response formatı uyumsuz |
| `404 Not Found` | API endpoint yanlış |
| `Unresolved reference` | Gradle sync yapın |

---

## 📞 Daha Fazla Yardım

Detaylı dokümantasyon için:
- **SETUP_SUMMARY.md** - Tam kurulum kılavuzu
- **API_CONFIGURATION.md** - API yapılandırma detayları
- **README.md** - Genel bilgiler
- **api-examples.json** - API örnekleri

---

## 🎉 Başarılı Kurulum

Eğer ilanları görüyorsanız, tebrikler! 🎊

Uygulama şu özelliklerle hazır:
- ✅ İlan listeleme
- ✅ İlan detayı
- ✅ Görsel galerisi
- ✅ Modern Material 3 tasarım
- ✅ Hata yönetimi
- ✅ Loading states

---

**İyi kullanımlar! 📱✨**

