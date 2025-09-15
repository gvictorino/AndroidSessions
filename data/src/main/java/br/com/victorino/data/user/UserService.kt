package br.com.victorino.data.user

interface UserService {
    suspend fun fetch(): UserResponse
}