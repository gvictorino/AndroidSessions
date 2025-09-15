package br.com.victorino.data.di

import android.content.Context
import br.com.victorino.data.cat.CatRepositoryImpl
import br.com.victorino.data.cat.CatService
import br.com.victorino.data.cat.CatServiceImpl
import br.com.victorino.domain.cats.Cat
import br.com.victorino.domain.cats.CatRepository
import br.com.victorino.domain.cats.CatUseCase
import br.com.victorino.domain.cats.CatUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.android.scopes.ViewModelScoped
import dagger.hilt.components.SingletonComponent
import kotlin.collections.get

@Module
@InstallIn(ViewModelComponent::class)
interface CatDataModule {
    @Binds
    @ViewModelScoped
    fun bindCatRepository(repository: CatRepositoryImpl): CatRepository

    @Binds
    @ViewModelScoped
    fun bindCatService(service: CatServiceImpl): CatService
}