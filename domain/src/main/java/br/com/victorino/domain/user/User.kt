package br.com.victorino.domain.user

import br.com.victorino.domain.cats.Cat

data class User(val name: String,
                val bio: String,
                val photoURL: String,
                val followers: Int,
                val following: Int,
                val favoriteCats: List<Cat>)
