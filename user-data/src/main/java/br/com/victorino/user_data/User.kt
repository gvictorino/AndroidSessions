package br.com.victorino.user_data

import br.com.victorino.cats_data.CatBreed

data class User(val name: String,
                val bio: String,
                val photoURL: String,
                val followers: Int,
                val following: Int,
                val favoriteCats: List<CatBreed>)

val user = User(
    name = "Giovanna Victorino",
    bio = "Amo gatos, Compose e dias chuvosos ☔🐱",
    photoURL = "https://www.shutterstock.com/image-photo/purebred-cat-on-blue-background-600nw-2212317421.jpg",
    followers = 280,
    following = 180,
    favoriteCats = listOf(
        CatBreed("Milo", description = "Um floquinho gigante de amor com olhos hipnotizantes." ,imageUrl = "https://cdn2.thecatapi.com/images/06dgGmEOV.jpg"),
        CatBreed("Luna", description = "Mestre da fofura silenciosa e julgadora.", imageUrl= "https://cdn2.thecatapi.com/images/KJF8fB_20.jpg"),
    )
)