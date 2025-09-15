package br.com.victorino.domain.user

interface UserRepository {
    suspend fun fetchUser() : User
}