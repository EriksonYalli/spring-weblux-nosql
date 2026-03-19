package com.erikson.product.repository;

import com.erikson.product.model.Product;
import com.erikson.product.model.ProductStatus;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface ProductRepository extends ReactiveMongoRepository<Product, String> {

    /**
     * Busca un producto por su SKU
     */
    Mono<Product> findBySku(String sku);

    /**
     * Busca productos por categoría
     */
    Flux<Product> findByCategory(String category);

    /**
     * Busca productos por nombre (case-insensitive)
     */
    Flux<Product> findByNameIgnoreCase(String name);

    /**
     * Busca productos por estado
     */
    Flux<Product> findByStatus(ProductStatus status);

    /**
     * Búsqueda de productos activos por categoría
     */
    Flux<Product> findByCategoryAndStatus(String category, ProductStatus status);

    /**
     * Busca productos cuyo nombre contiene el texto (case-insensitive)
     */
    @Query("{ 'name': { $regex: '?0', $options: 'i' } }")
    Flux<Product> searchByName(String searchText);

    /**
     * Cuenta productos por categoría
     */
    Mono<Long> countByCategory(String category);

    /**
     * Verifica si existe un producto con cierto SKU
     */
    Mono<Boolean> existsBySku(String sku);
}
