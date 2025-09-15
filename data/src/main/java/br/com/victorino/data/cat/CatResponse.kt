package br.com.victorino.data.cat

data class CatResponse(
    val name: String,
    val description: String? = null,
    val imageUrl: String
)
