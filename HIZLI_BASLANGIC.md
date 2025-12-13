# 🚀 Hızlı Başlangıç Kılavuzu

## Projeyi Çalıştırmak İçin 3 Adım

### ✅ Adım 1: Gradle Sync
Android Studio'da:
```
File → Sync Project with Gradle Files
```
⏱️ İlk sync 2-3 dakika sürebilir (bağımlılıklar indiriliyor)

### ✅ Adım 2: Build
```
Build → Make Project
```
veya kısayol: `Ctrl + F9`

### ✅ Adım 3: Çalıştır
```
Run → Run 'app'
```
veya kısayol: `Shift + F10`

---

## 🎯 Ne Yapıldı?

### API Entegrasyonu
- ✅ `https://ta4aqg.tr/wp-json/amator-bitlik/v1/listings` API'si entegre edildi
- ✅ Public ilanlar listeleniyor
- ✅ İlan detayları gösteriliyor

### Ekranlar
1. **Ana Sayfa**: İlan kartları listesi
2. **Detay Sayfası**: İlan bilgileri + Fotoğraf galerisi

### Özellikler
- ✅ Modern Material 3 tasarım
- ✅ Jetpack Compose UI
- ✅ Retrofit ile API çağrıları
- ✅ Coil ile görsel yükleme
- ✅ Navigation Component
- ✅ Loading/Error state'leri
- ✅ **Fotoğraf Galerisi**: API'dan dönen tüm görseller gösteriliyor

---

## 📱 Ekran Görüntüleri Beklentisi

### Ana Sayfa
```
┌─────────────────────────────┐
│  Amatör Telsiz İlanları  🔄 │
├─────────────────────────────┤
│ ┌─────────────────────────┐ │
│ │ [Görsel]        8.000 ₺ │ │
│ │ RADATEL 880             │ │
│ │ HERHAN BİR SORUN YOK... │ │
│ │ 🏷️ Telsiz    📍 Bartın  │ │
│ └─────────────────────────┘ │
│                             │
│ ┌─────────────────────────┐ │
│ │ [Görsel]        ...     │ │
│ └─────────────────────────┘ │
└─────────────────────────────┘
```

### Detay Sayfası
```
┌─────────────────────────────┐
│ ← İlan Detayı               │
├─────────────────────────────┤
│ Görseller (5)               │
│ ┌───┐ ┌───┐ ┌───┐ ┌───┐... │
│ │ 1 │ │ 2 │ │ 3 │ │ 4 │... │
│ └───┘ └───┘ └───┘ └───┘... │
│ • • • • •                   │
├─────────────────────────────┤
│    💰 8.000 ₺               │
│                             │
│ RADATEL 880                 │
│ [RADATEL] [RT 880]          │
│                             │
│ Kategori: Telsiz            │
│ Durum: Sıfır                │
│ Konum: Bartın               │
│ ...                         │
│                             │
│ 📝 Açıklama                 │
│ HERHAN BİR SORUN YOKTUR...  │
└─────────────────────────────┘
```

---

## 🔧 Sorun Giderme

### Gradle Sync Hatası
```bash
# Gradle cache'i temizle
./gradlew clean
```

### Build Hatası
1. Android Studio'yu yeniden başlatın
2. `File → Invalidate Caches / Restart`
3. Tekrar build edin

### İnternet İzin Hatası
AndroidManifest.xml'de zaten var:
```xml
<uses-permission android:name="android.permission.INTERNET" />
```

### API Çağrısı Başarısız
- İnternet bağlantınızı kontrol edin
- API URL'i doğru: `https://ta4aqg.tr/`
- Logcat'te hata mesajlarını kontrol edin

---

## 📚 Faydalı Komutlar

### Gradle Commands
```bash
# Clean build
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Install debug APK
./gradlew installDebug

# Uninstall
./gradlew uninstallDebug
```

### ADB Commands
```bash
# Cihazları listele
adb devices

# Logcat
adb logcat | grep "AmatorBitlik"

# APK yükle
adb install app/build/outputs/apk/debug/app-debug.apk
```

---

## 📖 Daha Fazla Bilgi

- **Detaylı Rapor**: `PROJE_TAMAMLANDI.md`
- **Gradle Hatası Çözümü**: `GRADLE_HATASI_COZULDU.md`
- **API Bilgileri**: `Constants.kt`

---

## 💬 İletişim

Sorunlarınız için:
1. Logcat'i kontrol edin
2. Error message'ı kopyalayın
3. Geliştiriciyle paylaşın

---

## ✅ Checklist

- [ ] Gradle sync yapıldı mı?
- [ ] Build başarılı mı?
- [ ] Emülatör/Cihaz hazır mı?
- [ ] İnternet bağlantısı var mı?
- [ ] Uygulama açıldı mı?
- [ ] İlanlar yüklendi mi?
- [ ] Detay sayfası çalışıyor mu?
- [ ] Görseller görünüyor mu?

Hepsi ✅ ise tebrikler! 🎉

---

**Son Güncelleme**: 13 Aralık 2025

