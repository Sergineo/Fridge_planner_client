package multi.hornet.fridge_planner.data.remote.dto

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    @SerializedName("id_product")
    val idProduct: Int,
    @SerializedName("product_mark")
    val productMark: String,
    @SerializedName("product_name")
    val productName: String,
    @SerializedName("product_category")
    val productCategory: String,
    @SerializedName("product_units")
    val productUnits: String,
    @SerializedName("product_capacity")
    val productCapacity: Int,
    @SerializedName("product_image_link")
    val productImageLink: String
)
