package com.example.myapplication.offersScreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.R
import com.example.myapplication.model.Offer
import com.example.myapplication.offersScreen.components.OfferCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OffersScreen(
    viewModel: OffersViewModel,
    onOfferClick: (Offer) -> Unit,
    onSignOut: () -> Unit
){
    var topMenuExpanded by remember { mutableStateOf(false) }
    // Lab 8: Keep the confirmation and the current filter through rotation.
    var showSignOutDialog by rememberSaveable { mutableStateOf(false) }
    var favoritesOnly by rememberSaveable { mutableStateOf(false) }
    val visibleOffers = if (favoritesOnly) {
        viewModel.offers.filter { viewModel.isFavorite(it.imageId) }
    } else {
        viewModel.offers
    }

    if (showSignOutDialog) {
        AlertDialog(
            onDismissRequest = { showSignOutDialog = false },
            title = { Text("Sign out?") },
            text = { Text("Are you sure you want to sign out?") },
            confirmButton = {
                TextButton(onClick = {
                    showSignOutDialog = false
                    onSignOut()
                }) { Text("Confirm") }
            },
            dismissButton = {
                TextButton(onClick = { showSignOutDialog = false }) { Text("Cancel") }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (favoritesOnly) "Favorites" else "Offers") },
                actions = {
                    TextButton(onClick = { showSignOutDialog = true }) { Text("SIGN OUT") }
                    Box{
                        IconButton(onClick = { topMenuExpanded = true }){
                            Icon(
                                painter = painterResource(R.drawable.more_icon),
                                contentDescription = "Options"
                            )
                        }
                        DropdownMenu(
                            expanded = topMenuExpanded,
                            onDismissRequest = { topMenuExpanded = false }
                        ) {
                            // Lab 8: Toggle between favorites and the existing offers list.
                            DropdownMenuItem(
                                text = { Text(if (favoritesOnly) "Show all offers" else "Show favorites") },
                                onClick = {
                                    topMenuExpanded = false
                                    favoritesOnly = !favoritesOnly
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Reset list") },
                                onClick = {
                                    topMenuExpanded = false
                                    viewModel.resetList()
                                    favoritesOnly = false
                                }
                            )
                        }
                    }
                }
            )
        }
    ) {
        innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
        ) {
            if (visibleOffers.isEmpty()) {
                item {
                    Text(
                        text = if (favoritesOnly) "No favorites in the current list." else "No offers available.",
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
            items(visibleOffers) { offer ->
                OfferCard(
                    offer = offer,
                    onClick = { onOfferClick(offer) },
                    onAddItem = {
                        viewModel.addItem(offer)
                    },
                    onRemoveItem = {
                        viewModel.removeItem(offer)
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun OffersScreenPreview() {
    OffersScreen(
        viewModel = remember { OffersViewModel() },
        onOfferClick = {},
        onSignOut = {}
    )
}