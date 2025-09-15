package br.com.victorino.mvi.presentation.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.victorino.cats_data.catBreeds
import coil.compose.AsyncImage

@Composable
fun DetailsScreen(catName: String){
    val viewModel: DetailsScreenViewModel = hiltViewModel<DetailsScreenViewModel>()
    val state by viewModel.detailsState.collectAsState()

    LaunchedEffect(catName) {
        viewModel.handleIntent(DetailsIntent.OnFetch(catName))
    }

    when{
        state.isLoading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        state.error != null -> {
            Text("Erro: ${state.error}", color = Color.Red)
        }

        else ->{
            Column(modifier = Modifier.fillMaxSize()) {
                AsyncImage(
                    model = state.cat?.imageUrl,
                    contentDescription = state.cat?.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                )

                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = state.cat?.name ?: "",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = state.cat?.description ?: "",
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
    }

}

@Preview(showBackground = true)
@Composable
fun DetailsScreenPreview(){
    catBreeds.firstOrNull()?.let {
        DetailsScreen("Phenix")
    }
}