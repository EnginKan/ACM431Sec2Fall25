package com.yeditepe.acm31sec2project.week9.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.ViewModelInitializer
import com.yeditepe.acm31sec2project.week9.serviceclient.APIClient
import com.yeditepe.acm31sec2project.week9.serviceclient.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

enum class UIState{
    LOADING,
    SUCCESS,
    ERROR
}
class ProductViewModel: ViewModel() {
     val uiState = MutableStateFlow<UIState>(UIState.LOADING)


    val _products = MutableStateFlow<List<Product>>(emptyList())

    val product = _products.asStateFlow()

    init {
        fetchAllProducts()
    }


     fun fetchAllProducts() {
         viewModelScope.launch {
             val response = APIClient.api.getAllProduct()
             if (response.isSuccessful && response.headers().get("isAutenticated").equals("true")) {
                 _products.value = response.body() ?: emptyList()
             uiState.value = UIState.SUCCESS
         }
             else if(response.code()==404){
                 uiState.value = UIState.ERROR
             }
         }
     }


    }
