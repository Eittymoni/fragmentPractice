package com.zubayer.fragmentpractice.repository

import com.zubayer.fragmentpractice.network.RetrofitInstance

class ProductRepository {
    suspend fun getProducts() =
        RetrofitInstance.api.getProducts()
}