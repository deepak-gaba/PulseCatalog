package com.pulsecatalog.data.remote

import com.pulsecatalog.data.remote.dto.ProductDto
import com.pulsecatalog.data.remote.dto.ProductPageDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductApi {
    @GET("products")
    suspend fun getProducts(@Query("limit") limit: Int, @Query("skip") skip: Int = 0): ProductPageDto

    @GET("products/search")
    suspend fun searchProducts(@Query("q") query: String, @Query("limit") limit: Int): ProductPageDto

    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: Int): ProductDto
}
