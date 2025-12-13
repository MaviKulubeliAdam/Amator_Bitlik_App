package com.example.amator_bitlik.ui.navigation

sealed class Screen(val route: String) {
    object ListingList : Screen("listing_list")
    object ListingDetail : Screen("listing_detail/{listingId}") {
        fun createRoute(listingId: Int) = "listing_detail/$listingId"
    }
}

