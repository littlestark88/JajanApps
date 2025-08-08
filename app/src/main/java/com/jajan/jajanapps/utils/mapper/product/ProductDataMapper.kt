package com.jajan.jajanapps.utils.mapper.product

import com.jajan.jajanapps.data.product.model.response.ProductListResponse
import com.jajan.jajanapps.domain.product.model.ProductList

object ProductDataMapper {

//    fun ProductResponse?.toDomainProduct() = Product(
//        productList = toProductList()
//    )

//    fun toProductList(productList: ProductListResponse?): ProductList {
//        return ProductList(
//            id = productList?.id.orEmpty(),
//            nameProduct = productList?.nameProduct.orEmpty(),
//            imageProduct = productList?.imageProduct.orEmpty(),
//            price = productList?.price ?: 0.0,
//            categoryProduct = productList?.categoryProduct.orEmpty()
//        )
//    }

    fun ProductListResponse.toProductList(): ProductList {
        return ProductList(
            id = this.id.orEmpty(),
            nameProduct = this.nameProduct.orEmpty(),
            imageProduct = this.imageProduct.orEmpty(),
            price = this.price ?: 0.0,
            categoryProduct = this.categoryProduct.orEmpty()
        )
    }

//    fun ProductResponse.toProduct() = Product(
//        productList = toProductList()
//    )

//    fun ProductListResponse.toDomainProductList() = ProductList(
//            id = id.orEmpty(),
//            nameProduct = nameProduct.orEmpty(),
//            descriptionProduct = descriptionProduct.orEmpty(),
//            imageProduct = imageProduct.orEmpty(),
//            price = price ?: 0.0,
//            categoryProduct = categoryProduct.orEmpty()
//        )

//    fun ProductResponse.toDomainProduct(): List<ProductListResponse> {
//        return productList?.map { it.toDomainProductList() } ?: emptyList()
//    }

//    fun ProductResponse.toDomain() = Product(
//        productList = this.toDo
//    )

//    fun ProductListResponse.toDomainProductList()= ProductList(
//            id = id.orEmpty(),
//            nameProduct = nameProduct.orEmpty(),
//            descriptionProduct = descriptionProduct.orEmpty(),
//            imageProduct = imageProduct.orEmpty(),
//            price = price ?: 0.0,
//            categoryProduct = categoryProduct.orEmpty()
//        )
//
//    fun ProductResponse.toDomain() = Product(
//        productList = toD ?: emptyList()
//    )

    private fun ProductListResponse.toDomainProductList(): ProductList {
        return ProductList(
            id = id.orEmpty(),
            nameProduct = nameProduct.orEmpty(),
            imageProduct = imageProduct.orEmpty(),
            price = price ?: 0.0,
            categoryProduct = categoryProduct.orEmpty()
        )
    }

//    fun ProductResponse.toDomainProduct(): List<ProductList> {
//        return this.productList?.map {
//            it.toDomainProductList()
//        } ?: emptyList()
//    }
}