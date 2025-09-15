package br.com.victorino.mvi.presentation.models

data class CatModel(val name: String,
                       val description: String? = null,
                       val imageUrl: String)