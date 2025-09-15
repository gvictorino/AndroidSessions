package br.com.victorino.domain.cats

import javax.inject.Inject

class CatUseCaseImpl @Inject constructor(private val repository: CatRepository) : CatUseCase {
    override suspend fun fetchCats(): List<Cat> {
        return repository.fetchCats()
    }

    override suspend fun fetchCatByName(name: String): Cat? {
        return repository.fetchCatByName(name)
    }
}