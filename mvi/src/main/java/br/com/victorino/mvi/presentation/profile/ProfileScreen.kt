package br.com.victorino.mvi.presentation.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import br.com.victorino.mvi.presentation.models.CatModel
import br.com.victorino.mvi.presentation.models.UserModel

import br.com.victorino.uikit_cat_card.CatCard

import coil.compose.AsyncImage


@Composable
fun ProfileScreen(){
    val viewModel: ProfileScreenViewModel = hiltViewModel<ProfileScreenViewModel>()
    val state by viewModel.profileState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.handleIntent(ProfileIntent.OnFetch)
    }

    when {
        state.isLoading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        state.error != null ->{
            Text("Erro: ${state.error}", color = Color.Red)
        }
        
        else -> {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                item {
                    state.user?.let{
                        ProfileHeader(it)
                        Spacer(modifier = Modifier.height(16.dp))
                        ProfileStats(it)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { /* TODO: Edit Profile */ },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Editar Perfil")
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Text("Gatos favoritos", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                }

                items(state.user?.favoriteCats?.size ?: 0) { it ->
                    val cat = state.user?.favoriteCats[it]
                    cat?.let {
                        CatCard(cat.name, cat.description, cat.imageUrl, onClick = {})
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileHeader(user: UserModel){
    Row(verticalAlignment = Alignment.CenterVertically) {
        AsyncImage(
            model = user.photoURL,
            contentDescription = "Foto de perfil",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)

        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(user.name, style = MaterialTheme.typography.titleLarge)
            Text(user.bio, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun ProfileStats(user: UserModel) {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier.fillMaxWidth()
    ) {
        StatItem("Seguidores", user.followers)
        StatItem("Seguindo", user.following)
        StatItem("Gatos", user.favoriteCats.size)
    }
}

@Composable
fun StatItem(label: String, value: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("$value", style = MaterialTheme.typography.titleMedium)
        Text(label, style = MaterialTheme.typography.bodySmall)
    }
}


val user = UserModel(
    name = "Giovanna Victorino",
    bio = "Amo gatos, Compose e dias chuvosos ☔🐱",
    photoURL = "https://www.shutterstock.com/image-photo/purebred-cat-on-blue-background-600nw-2212317421.jpg",
    followers = 280,
    following = 180,
    favoriteCats = listOf(
        CatModel(
            "Milo",
            description = "Um floquinho gigante de amor com olhos hipnotizantes.",
            imageUrl = "https://cdn2.thecatapi.com/images/06dgGmEOV.jpg"
        ),
        CatModel("Luna", description = "Mestre da fofura silenciosa e julgadora.", imageUrl= "https://cdn2.thecatapi.com/images/KJF8fB_20.jpg"),
    )
)
@Preview
@Composable
fun ProfileStatsPreview(){
    ProfileStats(user)
}

@Preview
@Composable
fun StatItemPreview(){
    StatItem("Seguidores", 320)
}

@Preview
@Composable
fun ProfileHeaderPreview(){
    ProfileHeader(user)
}


@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview(){
    ProfileScreen()
}