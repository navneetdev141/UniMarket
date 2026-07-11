package com.example.unimarket.presentation.navigation

sealed class Screen(val route: String) {

    object Login : Screen("login")
    object Signup : Screen("signup")
    object Home : Screen("home")
    object Profile : Screen("profile")
    object Wishlist : Screen("wishlist")
    object MyListings : Screen("myListings")

    object AddListing : Screen("add?listingId={listingId}") {
        fun createRoute(listingId: String = ""): String =
            "add?listingId=$listingId"
    }

    object Detail : Screen("detail/{listingId}") {
        fun createRoute(listingId: String): String =
            "detail/$listingId"
    }
}