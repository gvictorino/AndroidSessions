package br.com.victorino.mvi.presentation.profile

import br.com.victorino.mvi.presentation.models.UserModel

data class ProfileState(
    val user : UserModel? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)