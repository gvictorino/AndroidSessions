package br.com.victorino.data.user

import br.com.victorino.data.cat.CatResponse
import javax.inject.Inject

class UserServiceImpl @Inject constructor(): UserService {
    val userResponse = UserResponse(
        name = "Giovanna Victorino",
        bio = "Amo gatos, Compose e dias chuvosos ☔🐱",
        photoURL = "https://www.shutterstock.com/image-photo/purebred-cat-on-blue-background-600nw-2212317421.jpg",
        followers = 280,
        following = 180,
        favoriteCats = listOf(
            CatResponse(name = "Milo", description = "Um floquinho gigante de amor com olhos hipnotizantes." ,imageUrl = "https://cdn2.thecatapi.com/images/06dgGmEOV.jpg"),
            CatResponse(name = "Luna", description = "Mestre da fofura silenciosa e julgadora.", imageUrl= "https://cdn2.thecatapi.com/images/KJF8fB_20.jpg"),
        )
    )

    override suspend fun fetch(): UserResponse {
        return userResponse
    }

}