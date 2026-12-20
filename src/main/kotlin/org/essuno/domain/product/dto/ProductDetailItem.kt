package org.essuno.domain.product.dto

import jakarta.persistence.Column
import jakarta.persistence.JoinColumn
import org.essuno.domain.product.entity.Product
import java.util.Date

data class ProductDetailItem(
    val id: Long? = null,
    var name: String = "",
    var category: String = "",
    var price: Int = 0,
    var stock: Int = 0,
    var status:  String = "",
    var createdAt: Date? = null,
    val imageUrls: List<String> = listOf(),
    val sizes: List<String> = listOf(),
    val colors: List<String> = listOf(),
    val options: List<OptionItem> = listOf(),
)

data class OptionItem(
    val id: Long,
    val productId: Long,
    var price: Int = 0,
    var stock: Int = 0,
    var size: String = "",
    var color: String = "",
)
