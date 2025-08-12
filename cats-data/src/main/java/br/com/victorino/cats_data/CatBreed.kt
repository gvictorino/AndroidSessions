package br.com.victorino.cats_data

data class CatBreed(
    val name: String,
    val description: String? = null,
    val imageUrl: String
)

val catBreeds = listOf(
    CatBreed(
        name = "Maine Coon",
        description = "Uma das maiores raças de gato, amigável e peludo.",
        imageUrl = "https://cdn2.thecatapi.com/images/OOD3VXAQn.jpg"
    ),
    CatBreed(
        name = "Sphynx",
        description = "Gato sem pelos, curioso e carinhoso.",
        imageUrl = "https://cdn2.thecatapi.com/images/BDb8ZXb1v.jpg"
    ),
    CatBreed(
        name = "Siamês",
        description = "Sociável e vocal, com olhos azuis intensos.",
        imageUrl = "https://cdn2.thecatapi.com/images/ai6Jps4sx.jpg"
    ),
    CatBreed(
        name = "Abyssinian",
        description = "Ativo, curioso, com pelagem ‘ticked’ e comportamento tipo cãozinho.",
        imageUrl = "https://cdn2.thecatapi.com/images/9x1zk_Qdr.jpg"
    ),
    CatBreed(
        name = "Oriental Shorthair",
        description = "Elegante e vocal, corpo esguio e grande variedade de cores.",
        imageUrl = "https://cdn2.thecatapi.com/images/0eVXT8_lb.jpg"
    ),
    CatBreed(
        name = "York Chocolate",
        description = "Conhecidos por serem verdadeiros gatos de colo com um temperamento doce.",
        imageUrl = "https://cdn2.thecatapi.com/images/PlvdElgfk.jpg"
    )
)

fun findCatByName(name: String?): CatBreed? {
    return catBreeds.find { it.name == name }
}
