package br.com.victorino.mvi.presentation.mappers

import br.com.victorino.domain.user.User
import br.com.victorino.mvi.presentation.models.UserModel

object UserModelMapper {
    fun map(user: User): UserModel {
        return UserModel(name = user.name,
            bio= user.bio,
            photoURL = user.photoURL,
            followers = user.followers,
            following = user.following,
            favoriteCats = user.favoriteCats.map { CatModelMapper.map(it) })
    }
}