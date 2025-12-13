package com.example.amator_bitlik.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.amator_bitlik.ui.screens.ListingDetailScreen
import com.example.amator_bitlik.ui.screens.ListingListScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.ListingList.route
    ) {
        // Ana sayfa - İlan listesi
        composable(route = Screen.ListingList.route) {
            ListingListScreen(
                onListingClick = { listingId ->
                    navController.navigate(Screen.ListingDetail.createRoute(listingId))
                }
            )
        }

        // İlan detay sayfası
        composable(
            route = Screen.ListingDetail.route,
            arguments = listOf(
                navArgument("listingId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val listingId = backStackEntry.arguments?.getInt("listingId") ?: 0
            ListingDetailScreen(
                listingId = listingId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

