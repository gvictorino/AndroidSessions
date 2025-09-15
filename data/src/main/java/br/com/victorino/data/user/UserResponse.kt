package br.com.victorino.data.user

import br.com.victorino.data.cat.CatResponse

data class UserResponse(val name: String,
               val bio: String,
               val photoURL: String,
               val followers: Int,
               val following: Int,
               val favoriteCats: List<CatResponse>)