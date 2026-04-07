package multi.hornet.fridge_planner.data.repository

import android.util.Log
import multi.hornet.fridge_planner.data.remote.data_source.ProductSource
import multi.hornet.fridge_planner.data.remote.mappers.toDomain
import multi.hornet.fridge_planner.domain.Product

class ProductRepository(
    private val productSource: ProductSource
) {
    suspend fun getCategoriesData(): List<String>{
        val categories = productSource.getProductCategories()
        return categories.body()!!.toList()
    }
    suspend fun getAllProductsData(): List<Product>{
        val products = productSource.getAllProducts()
        return products.body()!!.map {
            it.toDomain()
        }
    }
    suspend fun getProductsByCategoryData(category: String): List<Product>{
        val product = productSource.getProductsByCategory(category = category)
        return product.body()!!.map{
            it.toDomain()
        }
    }
}