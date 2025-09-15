package br.com.victorino.mvi.presentation.models


data class UserModel(val name: String,
                     val bio: String,
                     val photoURL: String,
                     val followers: Int,
                     val following: Int,
                     val favoriteCats: List<CatModel>)
