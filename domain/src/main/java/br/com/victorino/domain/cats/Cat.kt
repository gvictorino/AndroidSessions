package br.com.victorino.domain.cats

data class Cat(
    val name: String,
    val description: String? = null,
    val imageUrl: String
)