package br.com.victorino.data.cat

import br.com.victorino.domain.cats.Cat
import br.com.victorino.domain.cats.CatRepository
import javax.inject.Inject

class CatRepositoryImpl @Inject constructor(private val service: CatService): CatRepository {
    override suspend fun fetchCats(): List<Cat> {
        val cats = service.fetch()
        return cats.map {
            CatMapper.map(it)
        }
    }

    override suspend fun fetchCatByName(name: String): Cat? {
        val cat = service.fetchByName(name)
        cat?.let {
            return CatMapper.map(it)
        }

        return null
    }
}