package br.com.victorino.data.user

import br.com.victorino.domain.user.User
import br.com.victorino.domain.user.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(val service: UserService): UserRepository {
    override suspend fun fetchUser(): User {
        val user = service.fetch()
        return UserMapper.map(user)
    }
}