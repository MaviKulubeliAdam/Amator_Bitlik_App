package com.example.amator_bitlik.data.model

import com.google.gson.annotations.SerializedName

data class Listing(
    val id: Int,
    val title: String,
    val category: String,
    val brand: String,
    val model: String,
    val condition: String,
    val price: Int,
    val currency: String,
    @SerializedName("old_price")
    val oldPrice: Int? = null,  // Nullable - her zaman olmayabilir
    val description: String,
    val images: List<String>,
    @SerializedName("featured_image_index")
    val featuredImageIndex: Int,
    val video: String?,
    val callsign: String,
    @SerializedName("seller_name")
    val sellerName: String,
    val location: String,
    @SerializedName("seller_email")
    val sellerEmail: String,
    @SerializedName("seller_phone")
    val sellerPhone: String,
    val status: String,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("updated_at")
    val updatedAt: String,
    @SerializedName("user_id")
    val userId: Int
) {
    // Helper properties for UI
    val formattedPrice: String
        get() {
            val currencySymbol = when (currency.uppercase()) {
                "TRY", "TL" -> "₺"
                "USD" -> "$"
                "EUR" -> "€"
                "GBP" -> "£"
                else -> currency
            }
            // Sayıyı formatla (8000 -> 8.000)
            val formattedNumber = price.toString()
                .reversed()
                .chunked(3)
                .joinToString(".")
                .reversed()
            return "$formattedNumber $currencySymbol"
        }

    val thumbnail: String
        get() = images.getOrNull(featuredImageIndex) ?: images.firstOrNull() ?: ""

    val author: String
        get() = "$sellerName ($callsign)"

    val date: String
        get() = createdAt

    // Eski fiyat varsa formatlanmış şekilde
    val formattedOldPrice: String?
        get() = oldPrice?.let {
            val currencySymbol = when (currency.uppercase()) {
                "TRY", "TL" -> "₺"
                "USD" -> "$"
                "EUR" -> "€"
                "GBP" -> "£"
                else -> currency
            }
            val formattedNumber = it.toString()
                .reversed()
                .chunked(3)
                .joinToString(".")
                .reversed()
            "$formattedNumber $currencySymbol"
        }
}

data class ListingResponse(
    val success: Boolean,
    val data: List<Listing>
)

data class ListingDetailResponse(
    val success: Boolean,
    val data: Listing
)

