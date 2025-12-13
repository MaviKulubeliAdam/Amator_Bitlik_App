package com.example.amator_bitlik.util

object Constants {
    /**
     * WordPress sitenizin base URL'i
     * Örnek: "https://amatorbitlik.com/" veya "http://192.168.1.100/"
     *
     * NOT: URL sonunda "/" olmalıdır.
     */
    const val BASE_URL = "https://ta4aqg.tr/"

    /**
     * API Endpoints
     */
    object Endpoints {
        const val PUBLIC_LISTINGS = "wp-json/amator-bitlik/v1/listings"
        const val LISTING_DETAIL = "wp-json/amator-bitlik/v1/listings/{id}"
    }

    /**
     * Sayfalama ayarları
     */
    const val DEFAULT_PAGE_SIZE = 20

    /**
     * Network timeout süreleri (saniye)
     */
    const val CONNECT_TIMEOUT = 30L
    const val READ_TIMEOUT = 30L
    const val WRITE_TIMEOUT = 30L
}

