package br.com.victorino.domain.cats

interface CatRepository {
    suspend fun fetchCats() : List<Cat>
    suspend fun fetchCatByName(name: String) : Cat?
}