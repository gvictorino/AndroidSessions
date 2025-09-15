package br.com.victorino.mvi.presentation.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.victorino.uikit_cat_card.CatCard

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
   val viewModel: HomeScreenViewModel = hiltViewModel<HomeScreenViewModel>()
   val state by viewModel.homeState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.handleIntent(HomeIntent.OnFetch)
    }

    when {
        state.isLoading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        state.error != null-> {
            Text("Erro: ${state.error}", color = Color.Red)
        }

        else -> {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                items(state.cats.size) { it ->
                    val cat = state.cats[it]
                    CatCard(cat.name, cat.description, cat.imageUrl) {
                        onNavigate(cat.name)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
    HomeScreen(onNavigate = {
        "123"
    })
}