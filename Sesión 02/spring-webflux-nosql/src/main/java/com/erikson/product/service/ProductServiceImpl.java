package com.erikson.product.service;

import com.erikson.product.model.Product;
import com.erikson.product.model.ProductStatus;
import com.erikson.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Flux<Product> getAllProducts() {
        log.info("Obteniendo todos los productos");
        return productRepository.findAll()
                .doOnNext(product -> log.debug("Producto encontrado: {}", product.getId()));
    }

    @Override
    public Mono<Product> getProductById(String id) {
        log.info("Obteniendo producto con ID: {}", id);
        return productRepository.findById(id)
                .doOnSuccess(product -> log.debug("Producto encontrado: {}", product.getName()))
                .doOnError(error -> log.error("Error al obtener producto: {}", error.getMessage()));
    }

    @Override
    public Mono<Product> createProduct(Product product) {
        log.info("Creando nuevo producto: {}", product.getName());
        product.setId(null);
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        
        return productRepository.save(product)
                .doOnSuccess(savedProduct -> log.info("Producto creado exitosamente con ID: {}", savedProduct.getId()))
                .doOnError(error -> log.error("Error al crear producto: {}", error.getMessage()));
    }

    @Override
    public Mono<Product> updateProduct(String id, Product productUpdate) {
        log.info("Actualizando producto con ID: {}", id);
        
        return productRepository.findById(id)
                .flatMap(existingProduct -> {
                    existingProduct.setName(productUpdate.getName());
                    existingProduct.setDescription(productUpdate.getDescription());
                    existingProduct.setPrice(productUpdate.getPrice());
                    existingProduct.setStock(productUpdate.getStock());
                    existingProduct.setCategory(productUpdate.getCategory());
                    existingProduct.setSku(productUpdate.getSku());
                    existingProduct.setImageUrl(productUpdate.getImageUrl());
                    existingProduct.setStatus(productUpdate.getStatus());
                    existingProduct.setUpdatedAt(LocalDateTime.now());
                    
                    return productRepository.save(existingProduct);
                })
                .doOnSuccess(updated -> log.info("Producto actualizado exitosamente: {}", updated.getId()))
                .doOnError(error -> log.error("Error al actualizar producto: {}", error.getMessage()));
    }

    @Override
    public Mono<Void> deleteProduct(String id) {
        log.info("Eliminando producto con ID: {}", id);
        
        return productRepository.deleteById(id)
                .doOnSuccess(unused -> log.info("Producto eliminado exitosamente: {}", id))
                .doOnError(error -> log.error("Error al eliminar producto: {}", error.getMessage()));
    }

    @Override
    public Flux<Product> getProductsByCategory(String category) {
        log.info("Obteniendo productos de categoría: {}", category);
        return productRepository.findByCategory(category)
                .doOnNext(product -> log.debug("Producto en categoría: {}", product.getName()));
    }

    @Override
    public Flux<Product> searchProductsByName(String searchText) {
        log.info("Buscando productos por nombre: {}", searchText);
        return productRepository.searchByName(searchText)
                .doOnNext(product -> log.debug("Producto encontrado en búsqueda: {}", product.getName()));
    }

    @Override
    public Flux<Product> getProductsByStatus(ProductStatus status) {
        log.info("Obteniendo productos con estado: {}", status);
        return productRepository.findByStatus(status)
                .doOnNext(product -> log.debug("Producto con estado {}: {}", status, product.getName()));
    }

    @Override
    public Mono<Long> getTotalProductCount() {
        log.info("Obteniendo recuento total de productos");
        return productRepository.count();
    }

    @Override
    public Mono<Long> getProductCountByCategory(String category) {
        log.info("Obteniendo recuento de productos en categoría: {}", category);
        return productRepository.countByCategory(category);
    }

    @Override
    public Mono<Product> updateProductStock(String id, Integer newStock) {
        log.info("Actualizando stock del producto: {} a {}", id, newStock);
        
        return productRepository.findById(id)
                .flatMap(product -> {
                    product.setStock(newStock);
                    product.setUpdatedAt(LocalDateTime.now());
                    return productRepository.save(product);
                })
                .doOnSuccess(updated -> log.info("Stock actualizado exitosamente para: {}", id))
                .doOnError(error -> log.error("Error al actualizar stock: {}", error.getMessage()));
    }

    @Override
    public Mono<Void> deleteAllProducts() {
        log.warn("Eliminando todos los productos - OPERACIÓN DESTRUCTIVA");
        return productRepository.deleteAll();
    }
}
