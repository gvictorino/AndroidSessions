package br.com.victorino.domain.cats

interface CatUseCase {
    suspend fun fetchCats() : List<Cat>
    suspend fun fetchCatByName(name: String) : Cat?
}