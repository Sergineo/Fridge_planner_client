package multi.hornet.fridge_planner.presenter.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import multi.hornet.fridge_planner.data.repository.ProductRepository

class ProductCategoryViewModel(
    val productRepository: ProductRepository,
    val productViewModel: ProductViewModel
): ViewModel() {
    val _productCategories = MutableStateFlow<List<String>>(emptyList())
    val productCategories : StateFlow<List<String>> = _productCategories.asStateFlow()

    val _state = MutableStateFlow(false)
    val state: StateFlow<Boolean> = _state.asStateFlow()

    fun updateProductCategories(){
        if(_productCategories.value.isEmpty()) {
            viewModelScope.launch {
                _productCategories.update {
                    productRepository.getCategoriesData()
                }
            }
            viewModelScope.launch {
                productViewModel.loadAllProducts()
            }
        }

    }
}