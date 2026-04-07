package multi.hornet.fridge_planner.presenter.nav

import FridgeScreenViewModel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import multi.hornet.fridge_planner.presenter.nav.model.FridgeScreen as NavFridgeScreen
import multi.hornet.fridge_planner.presenter.nav.model.MainScreen
import multi.hornet.fridge_planner.presenter.ui.screens.FridgeScreen
import multi.hornet.fridge_planner.presenter.ui.screens.MainScreen
import multi.hornet.fridge_planner.presenter.view_model.FridgeViewModel
import multi.hornet.fridge_planner.presenter.view_model.ProductCategoryViewModel
import multi.hornet.fridge_planner.presenter.view_model.ProductViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun NavRoot(
    navController: NavHostController = rememberNavController(),
    fridgeVm: FridgeViewModel = viewModel(),
    fridgeScreenVm: FridgeScreenViewModel = koinViewModel(),
    productCategoryVm: ProductCategoryViewModel = koinViewModel(),
    productVm: ProductViewModel = koinViewModel()
){
    NavHost(navController = navController, startDestination = MainScreen) {
        composable<MainScreen>{
            MainScreen(
                navigateToFridge = {
                    navController.navigate(NavFridgeScreen(it))
                },
                fridges = fridgeVm.frize.collectAsState().value
            )
        }
        composable<NavFridgeScreen> {
            productCategoryVm.updateProductCategories()
            FridgeScreen(
                fridgeScreenVM = fridgeScreenVm,
                listCategories = productCategoryVm.productCategories.collectAsState().value,
                listProducts = productVm.listProducts.collectAsState().value,
                navigateOnMainScreen = {navController.popBackStack()},
                fridgeName = it.toRoute<NavFridgeScreen>().name
            )
        }
    }
}