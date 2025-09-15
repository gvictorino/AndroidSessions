package br.com.victorino.data.user

import br.com.victorino.data.cat.CatMapper
import br.com.victorino.domain.user.User

object UserMapper{
    fun map(response: UserResponse): User {
        return User(name = response.name,
            bio = response.bio,
            photoURL = response.photoURL,
            followers = response.followers,
            following = response.following,
            favoriteCats = response.favoriteCats.map { CatMapper.map(it) })
    }
}