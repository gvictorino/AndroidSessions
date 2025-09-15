package br.com.victorino.mvvm.presentation.mappers

import br.com.victorino.domain.cats.Cat
import br.com.victorino.mvvm.presentation.models.CatModel

object CatModelMapper {
    fun map(cat: Cat): CatModel {
        return CatModel(
            name = cat.name,
            description = cat.description,
            imageUrl = cat.imageUrl
        )
    }
}