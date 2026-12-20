package org.essuno.domain.product.service

import org.essuno.domain.product.dto.OptionItem
import org.essuno.domain.product.dto.ProductDetailItem
import org.essuno.domain.product.repository.ProductImageRepository
import org.essuno.domain.product.repository.ProductOptionRepository
import org.essuno.domain.product.repository.ProductRepository
import org.springframework.stereotype.Service

@Service
class ProductDetailService(
    private val productRepository: ProductRepository,
    private val productImageRepository: ProductImageRepository,
    private val productOptionRepository: ProductOptionRepository,
) {

    fun getProduct(id: Long): ProductDetailItem {
        val product = productRepository.findById(id).orElseThrow{ RuntimeException("Product not found") }
        val productImages = productImageRepository.findAllByProductId(id)
        val imageUrls = productImages.map { it -> it.url }
        val opts = productOptionRepository.findAllByProductId(id)

        val colors = opts.map { it.color }
        val sizes = opts.map { it.size }
        val options = opts.map { it -> OptionItem(
                id = it.id!!,
                productId = id,
                price = it.price,
                size = it.size,
                color = it.color,
                stock = it.stock,
            )
        }

        return ProductDetailItem(
                id = product.id,
                name = product.name,
                category = "",
                price = product.price,
                stock = product.stock,
                status =product.status,
                createdAt = product.createdAt,
                imageUrls = imageUrls,
                colors = colors,
                sizes = sizes,
                options = options
            )
    }
}