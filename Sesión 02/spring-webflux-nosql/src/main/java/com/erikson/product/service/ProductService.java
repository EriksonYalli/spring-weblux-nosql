package com.erikson.product.service;

import com.erikson.product.model.Product;
import com.erikson.product.model.ProductStatus;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {

    /**
     * Obtiene todos los productos
     */
    Flux<Product> getAllProducts();

    /**
     * Obtiene un producto por ID
     */
    Mono<Product> getProductById(String id);

    /**
     * Crea un nuevo producto
     */
    Mono<Product> createProduct(Product product);

    /**
     * Actualiza un producto existente
     */
    Mono<Product> updateProduct(String id, Product product);

    /**
     * Elimina un producto por ID
     */
    Mono<Void> deleteProduct(String id);

    /**
     * Busca productos por categoría
     */
    Flux<Product> getProductsByCategory(String category);

    /**
     * Busca productos por nombre
     */
    Flux<Product> searchProductsByName(String searchText);

    /**
     * Obtiene productos por estado
     */
    Flux<Product> getProductsByStatus(ProductStatus status);

    /**
     * Obtiene el recuento total de productos
     */
    Mono<Long> getTotalProductCount();

    /**
     * Obtiene el recuento de productos por categoría
     */
    Mono<Long> getProductCountByCategory(String category);

    /**
     * Actualiza el stock de un producto
     */
    Mono<Product> updateProductStock(String id, Integer newStock);

    /**
     * Elimina todos los productos
     */
    Mono<Void> deleteAllProducts();
}
