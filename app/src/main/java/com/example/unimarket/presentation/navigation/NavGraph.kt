package com.example.unimarket.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.unimarket.presentation.auth.AuthViewModel
import com.example.unimarket.presentation.auth.LoginScreen
import com.example.unimarket.presentation.auth.SignupScreen
import com.example.unimarket.presentation.screens.AddListingScreen
import com.example.unimarket.presentation.screens.HomeScreen
import com.example.unimarket.presentation.screens.ListingDetailScreen
import com.example.unimarket.presentation.screens.MyListingsScreen
import com.example.unimarket.presentation.screens.ProfileScreen
import com.example.unimarket.presentation.screens.WishlistScreen
import com.example.unimarket.presentation.viewmodel.ListingViewModel
import com.example.unimarket.presentation.viewmodel.ProfileViewModel
import com.google.firebase.auth.FirebaseAuth

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph(
    viewModel: ListingViewModel,
    profileViewModel: ProfileViewModel
) {

    val navController = rememberNavController()
    val currentUser = FirebaseAuth.getInstance().currentUser

    val startDestination =
        if (currentUser != null)
            Screen.Home.route
        else
            Screen.Login.route

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                profileViewModel = profileViewModel,

                onAddClick = {
                    navController.navigate(Screen.AddListing.createRoute())
                },

                onListingClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                },

                onMyListingsClick = {
                    navController.navigate(Screen.MyListings.route)
                },

                onLogoutClick = {
                    FirebaseAuth.getInstance().signOut()

                    navController.navigate(Screen.Login.route) {
                        popUpTo(0)
                    }
                },

                onProfileClick = {
                    navController.navigate(Screen.Profile.route)
                },

                onWishlistClick = {
                    navController.navigate(Screen.Wishlist.route)
                }
            )
        }

        composable(Screen.MyListings.route) {

            MyListingsScreen(
                viewModel = viewModel,

                onBack = {
                    navController.popBackStack()
                },

                onListingClick = { id ->
                    navController.navigate(Screen.Detail.createRoute(id))
                },

                onEditListing = { listingId ->
                    navController.navigate(
                        Screen.AddListing.createRoute(listingId)
                    )
                }
            )
        }

        composable(Screen.AddListing.route) { backStackEntry ->

            val listingId =
                backStackEntry.arguments?.getString("listingId") ?: ""

            AddListingScreen(
                viewModel = viewModel,
                listingId = listingId,

                onListingAdded = {
                    navController.popBackStack()
                },

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Detail.route) { backStackEntry ->

            val listingId =
                backStackEntry.arguments?.getString("listingId") ?: ""

            ListingDetailScreen(
                listingId = listingId,
                viewModel = viewModel,

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Login.route) {

            val authViewModel: AuthViewModel = hiltViewModel()

            LoginScreen(
                authViewModel = authViewModel,
                navController = navController
            )
        }

        composable(Screen.Signup.route) {

            val authViewModel: AuthViewModel = hiltViewModel()

            SignupScreen(
                authViewModel = authViewModel,
                navController = navController
            )
        }

        composable(Screen.Profile.route) {

            val profileVM: ProfileViewModel = hiltViewModel()

            ProfileScreen(
                viewModel = viewModel,
                profileViewModel = profileVM,

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Wishlist.route) {

            WishlistScreen(
                viewModel = viewModel,

                onListingClick = { listingId ->
                    navController.navigate(
                        Screen.Detail.createRoute(listingId)
                    )
                },

                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}