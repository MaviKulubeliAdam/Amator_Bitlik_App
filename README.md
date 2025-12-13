# Amatör Bitlik - Android Uygulaması

Bu Android uygulaması, WordPress tabanlı Amatör Telsiz ilan sitenizdeki ilanları görüntülemek için geliştirilmiştir.

## Özellikler

✅ Public ilanları listeleme
✅ İlan detaylarını görüntüleme
✅ Çoklu görsel galerisi
✅ Modern ve kullanıcı dostu arayüz
✅ Jetpack Compose kullanımı
✅ MVVM mimari yapısı

## Kurulum ve Yapılandırma

### 1. API URL'ini Ayarlama

Uygulamayı çalıştırmadan önce WordPress sitenizin URL'ini ayarlamanız gerekiyor:

1. `app/src/main/java/com/example/amator_bitlik/util/Constants.kt` dosyasını açın
2. `BASE_URL` değerini sitenizin URL'i ile değiştirin:

```kotlin
const val BASE_URL = "https://siteniz.com/"  // Sonunda "/" olmalı!
```

### 2. API Endpoint'lerini Kontrol Etme

API endpoint'leriniz farklıysa, aynı Constants dosyasındaki endpoint'leri güncelleyin:

```kotlin
object Endpoints {
    const val PUBLIC_LISTINGS = "wp-json/amator/v1/listings/public"
    const val LISTING_DETAIL = "wp-json/amator/v1/listings/{id}"
}
```

### 3. API Response Formatını Kontrol Etme

Uygulamanın beklediği API response formatı:

**Listing List Response:**
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "title": "İlan Başlığı",
      "description": "İlan açıklaması...",
      "price": "5000 TL",
      "category": "VHF/UHF",
      "location": "İstanbul",
      "date": "2024-01-15",
      "author": "Kullanıcı Adı",
      "images": [
        "https://site.com/image1.jpg",
        "https://site.com/image2.jpg"
      ],
      "thumbnail": "https://site.com/thumb.jpg",
      "status": "Aktif"
    }
  ],
  "total": 50,
  "page": 1,
  "perPage": 20
}
```

**Listing Detail Response:**
```json
{
  "success": true,
  "data": {
    "id": 1,
    "title": "İlan Başlığı",
    "description": "Detaylı açıklama...",
    "price": "5000 TL",
    "category": "VHF/UHF",
    "location": "İstanbul",
    "date": "2024-01-15",
    "author": "Kullanıcı Adı",
    "images": [
      "https://site.com/image1.jpg",
      "https://site.com/image2.jpg",
      "https://site.com/image3.jpg"
    ],
    "thumbnail": "https://site.com/thumb.jpg",
    "status": "Aktif"
  }
}
```

### 4. WordPress Eklentisini API Response'larını Kontrol Etme

API'nizin yukarıdaki formatta response döndürdüğünden emin olun. Farklı bir format kullanıyorsanız:

1. `app/src/main/java/com/example/amator_bitlik/data/model/Listing.kt` dosyasını açın
2. Data class'ları API response'unuza göre güncelleyin
3. Gerekirse `@SerializedName` annotation'ları ekleyin

## Proje Yapısı

```
app/
├── data/
│   ├── model/           # Data modelleri
│   ├── remote/          # API servisleri
│   └── repository/      # Repository katmanı
├── ui/
│   ├── navigation/      # Navigation yapısı
│   ├── screens/         # Ekranlar
│   ├── theme/           # Tema ayarları
│   └── viewmodel/       # ViewModeller
└── util/                # Yardımcı sınıflar
```

## Kullanılan Teknolojiler

- **Kotlin**: Programlama dili
- **Jetpack Compose**: Modern UI framework
- **Retrofit**: REST API iletişimi
- **Coil**: Görsel yükleme
- **Navigation Compose**: Ekranlar arası geçiş
- **ViewModel & StateFlow**: State yönetimi
- **Material 3**: Design sistemi

## Geliştirme Notları

### API Endpoint'lerini Değiştirme

`ApiService.kt` dosyasında endpoint'leri özelleştirebilirsiniz:

```kotlin
@GET("wp-json/amator/v1/listings/public")
suspend fun getPublicListings(
    @Query("page") page: Int = 1,
    @Query("per_page") perPage: Int = 20
): ListingResponse
```

### Sayfalama Parametrelerini Değiştirme

`Constants.kt` dosyasında varsayılan sayfa boyutunu değiştirebilirsiniz:

```kotlin
const val DEFAULT_PAGE_SIZE = 20
```

### Tema Özelleştirme

Uygulama temasını özelleştirmek için:
- `ui/theme/Color.kt` - Renk paleti
- `ui/theme/Type.kt` - Tipografi
- `ui/theme/Theme.kt` - Ana tema yapılandırması

## Test Etme

### Emulator'de Test

1. Android Studio'yu açın
2. Bir emulator seçin veya oluşturun (minimum API 24)
3. Run butonuna tıklayın

### Gerçek Cihazda Test

1. Cihazınızda Geliştirici Modunu açın
2. USB Debugging'i etkinleştirin
3. Cihazı bilgisayara bağlayın
4. Run butonuna tıklayın

## Sorun Giderme

### API Bağlantı Hatası

- `Constants.kt` dosyasında BASE_URL'in doğru olduğundan emin olun
- URL sonunda "/" olmalı
- İnternet izinlerinin `AndroidManifest.xml`'de olduğunu kontrol edin
- Logcat'te detaylı hata mesajlarını inceleyin

### Görseller Yüklenmiyor

- Görsel URL'lerinin doğru formatda olduğundan emin olun
- HTTPS kullanıyorsanız sertifika sorunlarını kontrol edin
- HTTP kullanıyorsanız `AndroidManifest.xml`'de cleartext traffic izni verin

### Boş Liste Görünüyor

- API response formatının doğru olduğunu kontrol edin
- Logcat'te API response'u inceleyin
- Backend'de public ilanların olduğundan emin olun

## Lisans

Bu proje özel kullanım için geliştirilmiştir.

## Destek

Sorularınız için: [GitHub Issues](https://github.com/yourusername/amatorbitlik/issues)

