package br.com.victorino.domain.user

interface UserUseCase {
    suspend fun fetchUser() : User
}