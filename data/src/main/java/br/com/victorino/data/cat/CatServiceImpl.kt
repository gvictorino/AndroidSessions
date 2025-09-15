package br.com.victorino.data.cat

import javax.inject.Inject

class CatServiceImpl @Inject constructor(): CatService {
    val catResponse = listOf(
        CatResponse(
            name = "Maine Coon",
            description = "Uma das maiores raças de gato, amigável e peludo.",
            imageUrl = "https://cdn2.thecatapi.com/images/OOD3VXAQn.jpg"
        ),
        CatResponse(
            name = "Sphynx",
            description = "Gato sem pelos, curioso e carinhoso.",
            imageUrl = "https://cdn2.thecatapi.com/images/BDb8ZXb1v.jpg"
        ),
        CatResponse(
            name = "Siamês",
            description = "Sociável e vocal, com olhos azuis intensos.",
            imageUrl = "https://cdn2.thecatapi.com/images/ai6Jps4sx.jpg"
        ),
        CatResponse(
            name = "Abyssinian",
            description = "Ativo, curioso, com pelagem ‘ticked’ e comportamento tipo cãozinho.",
            imageUrl = "https://cdn2.thecatapi.com/images/9x1zk_Qdr.jpg"
        ),
        CatResponse(
            name = "Oriental Shorthair",
            description = "Elegante e vocal, corpo esguio e grande variedade de cores.",
            imageUrl = "https://cdn2.thecatapi.com/images/0eVXT8_lb.jpg"
        ),
        CatResponse(
            name = "York Chocolate",
            description = "Conhecidos por serem verdadeiros gatos de colo com um temperamento doce.",
            imageUrl = "https://cdn2.thecatapi.com/images/PlvdElgfk.jpg"
        )
    )

    private fun findCatByName(name: String?): CatResponse? {
        return catResponse.find { it.name == name }
    }

    override fun fetch(): List<CatResponse> {
       return catResponse
    }

    override fun fetchByName(name: String): CatResponse? {
       return findCatByName(name)
    }
}