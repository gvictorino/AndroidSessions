package br.com.victorino.mvvm.presentation.details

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
class DetailsScreenViewModel @Inject constructor(private val catUseCase: CatUseCase) : ViewModel(){
    private val _cat = MutableStateFlow(CatModel("", "", ""))
    val cat: StateFlow<CatModel> = _cat


    fun fetchByName(name: String){
        CoroutineScope(Dispatchers.IO).launch{
            val catDetail = catUseCase.fetchCatByName(name)
            catDetail?.let {
                _cat.value = CatModelMapper.map(catDetail)
            }
        }
    }
}