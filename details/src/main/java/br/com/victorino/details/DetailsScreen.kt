package br.com.victorino.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.victorino.cats_data.CatBreed
import br.com.victorino.cats_data.catBreeds
import coil.compose.AsyncImage

@Composable
fun DetailsScreen(cat: CatBreed){
    Column(modifier = Modifier.fillMaxSize()) {
        AsyncImage(
            model = cat.imageUrl,
            contentDescription = cat.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = cat.name,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = cat.description ?: "",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            ElevatedButton(onClick = { }) {
                Icon(Icons.Default.FavoriteBorder, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Favorito")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailsScreenPreview(){
    catBreeds.firstOrNull()?.let {
        DetailsScreen(it)
    }
}