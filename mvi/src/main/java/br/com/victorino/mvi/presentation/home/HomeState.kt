package br.com.victorino.mvi.presentation.home

import br.com.victorino.mvi.presentation.models.CatModel

data class HomeState(
    val cats : List<CatModel> = listOf(),
    val isLoading: Boolean = false,
    val error: String? = null
)