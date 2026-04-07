package multi.hornet.fridge_planner.domain

data class Product(
    val idProduct: Int,
    val productMark: String,
    val productName: String,
    val productCategory: String,
    val productUnits: String,
    val productCapacity: Int,
    val productImageLink: String
)
