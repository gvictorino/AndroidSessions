package br.com.victorino.domain.user

import br.com.victorino.domain.user.UserRepository
import javax.inject.Inject


class UserUseCaseImpl @Inject constructor(private val repository: UserRepository): UserUseCase{
    override suspend fun fetchUser(): User {
       return repository.fetchUser()
    }
}