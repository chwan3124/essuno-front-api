package org.essuno.domain.product.repository

import org.essuno.domain.product.entity.ProductImage
import org.springframework.data.jpa.repository.JpaRepository

interface ProductImageRepository : JpaRepository<ProductImage, Int> {
    fun findAllByProductIdOrderBySortAsc(productId: Long): List<ProductImage>

    fun deleteAllByProductId(productId: Long)

    fun findAllByProductId(productId: Long): List<ProductImage>
    fun findFirstByProductId(productId: Long): ProductImage?
}