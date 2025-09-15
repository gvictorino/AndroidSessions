package br.com.victorino.data.cat

import br.com.victorino.domain.cats.Cat

object CatMapper {
    fun map(response: CatResponse) : Cat{
        return Cat(name = response.name,
            description = response.description,
            imageUrl = response.imageUrl)
    }
}