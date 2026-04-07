package multi.hornet.fridge_planner.data.remote.mappers

import multi.hornet.fridge_planner.data.remote.dto.ProductDto
import multi.hornet.fridge_planner.domain.Product

fun ProductDto.toDomain() = Product(
    idProduct = idProduct,
    productMark = productMark,
    productName = productName,
    productCategory = productCategory,
    productUnits = productUnits,
    productCapacity = productCapacity,
    productImageLink = productImageLink
)