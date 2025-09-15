package br.com.victorino.domain.di

import br.com.victorino.domain.cats.CatUseCase
import br.com.victorino.domain.cats.CatUseCaseImpl
import br.com.victorino.domain.user.UserUseCase
import br.com.victorino.domain.user.UserUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
interface CatModule {

    @Binds
    @ViewModelScoped
    fun bindCatUseCase(useCase: CatUseCaseImpl): CatUseCase
}