import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import multi.hornet.fridge_planner.presenter.view_model.ProductCategoryViewModel
import multi.hornet.fridge_planner.presenter.view_model.ProductViewModel

class FridgeScreenViewModel(
    val productCategoryViewModel: ProductCategoryViewModel,
    val productViewModel: ProductViewModel
): ViewModel(){
    var _selectedIndex = MutableStateFlow(0)
    var selectedIndex: StateFlow<Int> = _selectedIndex.asStateFlow()

    fun setSelectedIndex(i: Int){
        Log.e("FridgeScreenVM", "setSelectedIndex called: i=$i, current selectedIndex=${_selectedIndex.value}")
        Log.e("FridgeScreenVM", "Categories: ${productCategoryViewModel.productCategories.value}")
        _selectedIndex.update { selectedIndex -> i }

        Log.e("FridgeScreenVM", "Categories size: ${productCategoryViewModel._productCategories.value.size}, " +
                "index: ${_selectedIndex.value}")
//        if(productCategoryViewModel._productCategories.value.isNotEmpty()) {
//            if (_selectedIndex.value != 0) {
//                viewModelScope.launch {
//                    productViewModel.loadProductByCategory(
//                        productCategoryViewModel._productCategories.value.get(_selectedIndex.value)
//                    )
//                }
//            }
//        }
    }
}