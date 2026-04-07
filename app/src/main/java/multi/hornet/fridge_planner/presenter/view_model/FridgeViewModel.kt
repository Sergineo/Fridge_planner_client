package multi.hornet.fridge_planner.presenter.view_model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import multi.hornet.fridge_planner.domain.Fridge

class FridgeViewModel: ViewModel() {
    val _frize = MutableStateFlow(
        listOf(
            Fridge(
                name = "Коломенская набережная",
                productQuantity = 0
            ),
            Fridge(
                name = "Чертановская",
                productQuantity = 3
            ),
            Fridge(
                name = "Проспект Мира",
                productQuantity = 6
            )
        )
    )
    val frize: StateFlow<List<Fridge>> = _frize.asStateFlow()
}