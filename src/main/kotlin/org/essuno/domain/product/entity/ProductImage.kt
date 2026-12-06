package org.essuno.domain.product.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import jakarta.persistence.Temporal
import jakarta.persistence.TemporalType
import java.util.Date

@Entity
@Table(name = "product_image")
class ProductImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int? = null

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    lateinit var product: Product

    @Column(name = "url", nullable = false, length = 255)
    var url: String = ""

    @Column(name="sort", nullable = false)
    var sort: Int = 0

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="created_at", nullable = false, length = 100)
    var createdAt: Date = Date()
}