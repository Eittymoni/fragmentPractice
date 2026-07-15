package com.zubayer.fragmentpractice.viewmodel

import androidx.lifecycle.*
import com.zubayer.fragmentpractice.model.Product
import com.zubayer.fragmentpractice.repository.ProductRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    fun loadProducts() {


        if (_products.value != null) return

        viewModelScope.launch {
            try {

                val products = withContext(Dispatchers.IO) {
                    repository.getProducts()
                }

                _products.value = products

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}