package br.com.victorino.mvi.presentation.details

import br.com.victorino.mvi.presentation.models.CatModel

data class DetailsState(
    val cat : CatModel? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)