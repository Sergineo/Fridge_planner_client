package multi.hornet.fridge_planner.presenter.view_model

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import multi.hornet.fridge_planner.data.repository.ProductRepository
import multi.hornet.fridge_planner.domain.Product

class ProductViewModel(
    val productRepository: ProductRepository,
): ViewModel() {
    val _listProducts = MutableStateFlow<List<Product>>(emptyList())
    val listProducts: StateFlow<List<Product>> = _listProducts.asStateFlow()

    fun loadAllProducts(){
        viewModelScope.launch {
            _listProducts.update {
                products -> productRepository.getAllProductsData()
            }
            Log.e("ProductRepository", "Произошел маппинг данных")
            if (_listProducts.value.isEmpty()) {
                Log.e("Api", "Api вернул пустой ответ!")
            }else{
                Log.e("Api", "Api вернул не пустой ответ!")
            }
        }
    }
    fun loadProductByCategory(category: String){
        viewModelScope.launch {
            _listProducts.update{
                products -> productRepository.getProductsByCategoryData(category = category)
            }
            Log.e("Api", "прошло условие")
        }
    }
}