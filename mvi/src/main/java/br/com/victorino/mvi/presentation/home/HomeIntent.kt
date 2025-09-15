package br.com.victorino.mvi.presentation.home

sealed class HomeIntent {
    data object OnFetch : HomeIntent()
    data object OnClick : HomeIntent()
}