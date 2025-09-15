package br.com.victorino.mvvm.presentation.home

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.victorino.uikit_cat_card.CatCard

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
   val viewModel: HomeScreenViewModel = hiltViewModel<HomeScreenViewModel>()
   val cats by viewModel.cats.collectAsState()

    viewModel.fetch()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        items(cats.size) { it ->
            val cat = cats[it]
            CatCard(cat.name, cat.description, cat.imageUrl) {
                onNavigate(cat.name)
            }
            Spacer(modifier = Modifier.height(16.dp))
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