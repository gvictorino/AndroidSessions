package br.com.victorino.mvi.presentation.profile

sealed class ProfileIntent {
    data object OnFetch : ProfileIntent()
}