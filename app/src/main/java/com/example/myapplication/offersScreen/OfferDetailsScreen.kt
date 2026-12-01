package com.example.myapplication.offersScreen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.Offer

// Lab 8: Display the selected offer and give immediate feedback when its favorite state changes.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfferDetailsScreen(
    offer: Offer?,
    openCount: Int,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Details", maxLines = 1) },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Back") }
                },
                actions = {
                    if (offer != null) {
                        TextButton(onClick = {
                            onToggleFavorite()
                            val message = if (isFavorite) "Removed from favorites" else "Added to favorites"
                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                        }) {
                            Text(if (isFavorite) "REMOVE FAVORITE" else "ADD TO FAVORITES")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (offer == null) {
                Text("This offer is unavailable.")
            } else {
                Text(offer.title, style = MaterialTheme.typography.headlineSmall)
                Image(
                    painter = painterResource(offer.imageId),
                    contentDescription = offer.title,
                    modifier = Modifier.fillMaxWidth().height(220.dp),
                    contentScale = ContentScale.Crop
                )
                Text(offer.price, style = MaterialTheme.typography.titleLarge)
                Text(offer.fullDescription, style = MaterialTheme.typography.bodyLarge)
                Text("Details opened: $openCount", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
