package br.com.victorino.mvvm.presentation.home

import androidx.lifecycle.ViewModel
import br.com.victorino.domain.cats.CatUseCase
import br.com.victorino.mvvm.presentation.mappers.CatModelMapper
import br.com.victorino.mvvm.presentation.models.CatModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(private val catUseCase: CatUseCase) : ViewModel(){
    private val _cats = MutableStateFlow(listOf<CatModel>())
    val cats: StateFlow<List<CatModel>> = _cats

    fun fetch(){
        CoroutineScope(Dispatchers.IO).launch{
            _cats.value = catUseCase.fetchCats().map {
                CatModelMapper.map(it)
            }
        }
    }
}