package multi.hornet.fridge_planner.data.remote.data_source

import android.util.Log
import kotlinx.coroutines.suspendCancellableCoroutine
import multi.hornet.fridge_planner.data.remote.api.ProductApi
import multi.hornet.fridge_planner.data.remote.dto.ProductDto
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class ProductSource(
    private val productApi: ProductApi
){
    suspend fun getProductCategories(): Response<List<String>> {
        val categories: Call<List<String>> = productApi.getProductCategories()
        return suspendCancellableCoroutine { continuation ->
            categories.enqueue(object : Callback<List<String>>{
                override fun onResponse(
                    call: Call<List<String>>,
                    response: Response<List<String>>
                ) {
                    if (continuation.isActive){
                        if (response.isSuccessful && !response.body()!!.equals(null)){
                            continuation.resume(response)
                        }
                    }
                }
                override fun onFailure(call: Call<List<String>>, t: Throwable) {
                    continuation.resumeWithException(t)
                }
            })
        }
    }
    suspend fun getAllProducts(): Response<List<ProductDto>>{
        val products: Call<List<ProductDto>> = productApi.getAllProducts()
        return suspendCancellableCoroutine { continuation ->
            products.enqueue(object : Callback<List<ProductDto>>{
                override fun onResponse(
                    call: Call<List<ProductDto>>,
                    response: Response<List<ProductDto>>
                ) {
                    if(continuation.isActive){
                        if(response.isSuccessful && !response.body()!!.equals(null)){
                            continuation.resume(response)
                            Log.e("ProductSource", "Ответ на запрос не пустой")
                        }
                    }
                }
                override fun onFailure(call: Call<List<ProductDto>>, t: Throwable) {
                    continuation.resumeWithException(t)
                }
            })
        }
    }
    suspend fun getProductsByCategory(category: String): Response<List<ProductDto>>{
        val products: Call<List<ProductDto>> = productApi.getProductsByCategory(category)
        return suspendCancellableCoroutine { continuation ->
            products.enqueue(object : Callback<List<ProductDto>>{
                override fun onResponse(
                    call: Call<List<ProductDto>>,
                    response: Response<List<ProductDto>>
                ) {
                    if(continuation.isActive){
                        if(response.isSuccessful && !response.body()!!.equals(null)){
                            continuation.resume(response)
                            Log.e("ProductSource", "Ответ на запрос по категориям не пустой")
                        }
                    }
                    Log.e("ProductSource", "Ответ на запрос по категориям пустой")
                }
                override fun onFailure(call: Call<List<ProductDto>>, t: Throwable) {
                    continuation.resumeWithException(t)
                }
            })
        }
    }
}