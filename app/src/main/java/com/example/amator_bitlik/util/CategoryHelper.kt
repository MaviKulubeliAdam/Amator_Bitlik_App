package com.example.amator_bitlik.util

object CategoryHelper {

    /**
     * API'den gelen kategori kodlarını Türkçe'ye çevirir
     */
    fun getCategoryDisplayName(category: String): String {
        return when (category.lowercase()) {
            "transceiver" -> "Telsiz"
            "antenna" -> "Anten"
            "amplifier" -> "Amplifikatör"
            "power_supply" -> "Güç Kaynağı"
            "accessory" -> "Aksesuar"
            "swr_meter" -> "SWR Metre"
            "tuner" -> "Tuner"
            "microphone" -> "Mikrofon"
            "cable" -> "Kablo"
            "connector" -> "Konnektör"
            "filter" -> "Filtre"
            "switch" -> "Switch"
            "rotator" -> "Rotatör"
            "mast" -> "Mast"
            "other" -> "Diğer"
            else -> category.replaceFirstChar { it.uppercase() }
        }
    }

    /**
     * Durum (condition) bilgisini renklendirilmiş gösterim için kategorilendirir
     */
    fun getConditionType(condition: String): ConditionType {
        return when (condition.lowercase()) {
            "sıfır", "yeni", "new" -> ConditionType.NEW
            "ikinci el", "kullanılmış", "used" -> ConditionType.USED
            "hasarlı", "damaged" -> ConditionType.DAMAGED
            else -> ConditionType.OTHER
        }
    }

    enum class ConditionType {
        NEW,    // Sıfır/Yeni - Yeşil renk kullanılabilir
        USED,   // İkinci El - Mavi renk kullanılabilir
        DAMAGED, // Hasarlı - Kırmızı renk kullanılabilir
        OTHER   // Diğer - Gri renk kullanılabilir
    }

    /**
     * Para birimi sembolü döndürür
     */
    fun getCurrencySymbol(currency: String): String {
        return when (currency.uppercase()) {
            "TRY", "TL" -> "₺"
            "USD" -> "$"
            "EUR" -> "€"
            "GBP" -> "£"
            else -> currency
        }
    }

    /**
     * Fiyatı formatlar
     */
    fun formatPrice(price: Int, currency: String): String {
        val symbol = getCurrencySymbol(currency)
        val formattedNumber = String.format("%,d", price).replace(',', '.')
        return "$formattedNumber $symbol"
    }

    /**
     * Tarihi formatlar (2025-12-03 18:30:21 -> 03 Aralık 2025)
     */
    fun formatDate(dateString: String): String {
        return try {
            // Basit formatlama, gerekirse SimpleDateFormat kullanılabilir
            val parts = dateString.split(" ")[0].split("-")
            if (parts.size == 3) {
                val year = parts[0]
                val month = getMonthName(parts[1].toInt())
                val day = parts[2].toInt()
                "$day $month $year"
            } else {
                dateString
            }
        } catch (e: Exception) {
            dateString
        }
    }

    private fun getMonthName(month: Int): String {
        return when (month) {
            1 -> "Ocak"
            2 -> "Şubat"
            3 -> "Mart"
            4 -> "Nisan"
            5 -> "Mayıs"
            6 -> "Haziran"
            7 -> "Temmuz"
            8 -> "Ağustos"
            9 -> "Eylül"
            10 -> "Ekim"
            11 -> "Kasım"
            12 -> "Aralık"
            else -> month.toString()
        }
    }
}

