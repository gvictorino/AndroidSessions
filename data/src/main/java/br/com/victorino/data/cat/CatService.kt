package br.com.victorino.data.cat

interface CatService {
    fun fetch() : List<CatResponse>
    fun fetchByName(name: String) : CatResponse?
}