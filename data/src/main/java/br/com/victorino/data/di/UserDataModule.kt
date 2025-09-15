package br.com.victorino.data.di

import br.com.victorino.data.cat.CatRepositoryImpl
import br.com.victorino.data.cat.CatService
import br.com.victorino.data.cat.CatServiceImpl
import br.com.victorino.data.user.UserRepositoryImpl
import br.com.victorino.data.user.UserService
import br.com.victorino.data.user.UserServiceImpl
import br.com.victorino.domain.cats.CatRepository
import br.com.victorino.domain.user.UserRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(ViewModelComponent::class)
interface UserDataModule {
    @Binds
    @ViewModelScoped
    fun bindUserRepository(repository: UserRepositoryImpl): UserRepository

    @Binds
    @ViewModelScoped
    fun bindUserService(serviceImpl: UserServiceImpl): UserService
}