# API Yapılandırma Kılavuzu

## WordPress API Endpoint'leriniz

Lütfen WordPress eklentinizdeki API endpoint'lerini buraya not edin ve `Constants.kt` dosyasını buna göre güncelleyin.

### Örnek API Endpoint'leri:

1. **Public İlanları Listeleme:**
   ```
   GET https://ta4aqg.tr/wp-json/amator-bitlik/v1/listings
   ```

2. **İlan Detayı:**
   ```
   GET https://ta4aqg.tr/wp-json/amator-bitlik/v1/listings/{id}
   ```

### API Response Formatı Kontrolü

WordPress eklentinizdeki API'leri test etmek için Postman veya tarayıcınızı kullanabilirsiniz.

**Test URL'si:**
```
https://ta4aqg.tr/wp-json/amator-bitlik/v1/listings
```

**Beklenen Response:**
```json
{
  "success": true,
  "data": [
    {
      "id": 1,
      "title": "Örnek İlan",
      "description": "Açıklama",
      "price": "1000 TL",
      "category": "VHF/UHF",
      "location": "İstanbul",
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

## Yapılandırma Adımları

### 1. Constants.kt'yi Güncelleme

Dosya konumu: `app/src/main/java/com/example/amator_bitlik/util/Constants.kt`

```kotlin
const val BASE_URL = "https://SITENIZ.com/"  // Buraya sitenizin URL'ini yazın
```

### 2. API Field'larının Eşleşmesini Kontrol Etme

Eğer WordPress API'niz farklı field isimleri kullanıyorsa, `Listing.kt` dosyasını güncelleyin:

Dosya konumu: `app/src/main/java/com/example/amator_bitlik/data/model/Listing.kt`

Örnek:
```kotlin
import com.google.gson.annotations.SerializedName

data class Listing(
    val id: Int,
    @SerializedName("post_title")  // WordPress'te farklı isim kullanıyorsanız
    val title: String,
    // ... diğer field'lar
)
```

### 3. Emulator veya Cihazda Test

1. Android Studio'da projeyi açın
2. Gradle Sync yapın (File > Sync Project with Gradle Files)
3. Run butonuna tıklayın
4. Uygulamada ilanların görünüp görünmediğini kontrol edin

### 4. Logları İnceleme

Uygulama çalışmıyorsa Logcat'te hataları kontrol edin:

1. Android Studio'da alt kısımda "Logcat" sekmesini açın
2. "amator" veya "RetrofitClient" filtresi uygulayın
3. API isteklerini ve response'ları inceleyin

## HTTP vs HTTPS

### HTTP Kullanıyorsanız

`AndroidManifest.xml` dosyasına cleartext traffic izni ekleyin:

```xml
<application
    android:usesCleartextTraffic="true"
    ...>
```

### HTTPS Kullanıyorsanız

- Self-signed sertifika kullanıyorsanız ek konfigürasyon gerekebilir
- Let's Encrypt veya geçerli SSL sertifikası varsa sorun olmaz

## Sorun Giderme

### İlanlar Görünmüyor

1. ✅ BASE_URL doğru mu? (Sonunda "/" var mı?)
2. ✅ API endpoint'leri doğru mu?
3. ✅ WordPress'te public ilanlar var mı?
4. ✅ İnternet bağlantısı var mı?
5. ✅ Logcat'te hata mesajı var mı?

### Görseller Yüklenmiyor

1. ✅ Görsel URL'leri tam path mi? (https://... şeklinde)
2. ✅ Görsellere erişim var mı? (Tarayıcıda URL'i açarak test edin)
3. ✅ CORS ayarları doğru mu?

### Gradle Sync Hatası

1. İnternet bağlantınızı kontrol edin
2. File > Invalidate Caches / Restart yapın
3. Gradle wrapper'ı güncelleyin

## WordPress Eklenti Gereksinimleri

Eklentinizin REST API'sinin aşağıdaki özelliklere sahip olması gerekiyor:

1. ✅ Public endpoint (authentication gerektirmemeli)
2. ✅ JSON response dönmeli
3. ✅ CORS headers eklemeli
4. ✅ Görsel URL'lerini tam path olarak dönmeli

Örnek WordPress REST API endpoint kodu:

```php
add_action('rest_api_init', function() {
    register_rest_route('amator/v1', '/listings/public', array(
        'methods' => 'GET',
        'callback' => 'get_public_listings',
        'permission_callback' => '__return_true'
    ));
});

function get_public_listings($request) {
    // İlanları çek
    $listings = // ... veritabanından ilanları al
    
    return array(
        'success' => true,
        'data' => $listings,
        'total' => count($listings),
        'page' => 1,
        'perPage' => 20
    );
}
```

