package br.com.victorino.mvi.presentation.details

import br.com.victorino.mvi.presentation.models.CatModel

sealed class DetailsIntent {
    data class OnFetch(val name: String) : DetailsIntent()
    data object OnFavorite : DetailsIntent()
}