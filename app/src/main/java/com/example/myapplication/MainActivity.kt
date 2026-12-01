package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myapplication.authScreen.AuthScreen
import com.example.myapplication.authScreen.AuthViewModel
import com.example.myapplication.offersScreen.OfferDetailsScreen
import com.example.myapplication.offersScreen.OffersScreen
import com.example.myapplication.offersScreen.OffersViewModel
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlinx.serialization.Serializable

@Serializable
object LoginRoute

@Serializable
object OffersRoute

// Lab 8: The image resource identifies the destination. Keep the displayed title for copies.
@Serializable
data class OfferDetailsRoute(val imageId: Int, val title: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                val authViewModel = viewModel<AuthViewModel>()
                val offersViewModel = viewModel<OffersViewModel>()

                // Lab 8: Count visits across destinations and preserve the count on rotation.
                var detailsOpenCount by rememberSaveable { mutableIntStateOf(0) }

                NavHost(navController = navController, startDestination = LoginRoute) {
                    composable<LoginRoute> {
                        AuthScreen(
                            viewModel = authViewModel,
                            onLoginSuccess = {
                                navController.navigate(OffersRoute) {
                                    popUpTo<LoginRoute> { inclusive = true }
                                }
                            }
                        )
                    }

                    composable<OffersRoute> {
                        OffersScreen(
                            viewModel = offersViewModel,
                            onOfferClick = { offer ->
                                detailsOpenCount++
                                navController.navigate(OfferDetailsRoute(offer.imageId, offer.title)) {
                                    launchSingleTop = true
                                }
                            },
                            onSignOut = {
                                // Lab 8: Clear the password and remove the authenticated destination.
                                authViewModel.resetAuth()
                                navController.navigate(LoginRoute) {
                                    popUpTo<OffersRoute> { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    // Lab 8: Resolve the selected destination from the existing offer data.
                    composable<OfferDetailsRoute> { entry ->
                        val route = entry.toRoute<OfferDetailsRoute>()
                        val offer = offersViewModel.findOffer(route.imageId)?.copy(title = route.title)
                        OfferDetailsScreen(
                            offer = offer,
                            openCount = detailsOpenCount,
                            isFavorite = offersViewModel.isFavorite(route.imageId),
                            onToggleFavorite = { offersViewModel.toggleFavorite(route.imageId) },
                            onBack = { navController.navigateUp() }
                        )
                    }
                }
            }
        }
    }
}
