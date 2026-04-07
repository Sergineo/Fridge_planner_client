package multi.hornet.fridge_planner.data.remote.api

import multi.hornet.fridge_planner.data.remote.dto.ProductDto
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface ProductApi {
    @GET("product/categories")
    fun getProductCategories(): Call<List<String>>

    @GET("product/all")
    fun getAllProducts(): Call<List<ProductDto>>

    @GET("product/{category}")
    fun getProductsByCategory(
        @Path("category") category: String
    ): Call<List<ProductDto>>
}