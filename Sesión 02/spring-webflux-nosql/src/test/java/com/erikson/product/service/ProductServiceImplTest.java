package com.erikson.product.service;

import com.erikson.product.model.Product;
import com.erikson.product.model.ProductStatus;
import com.erikson.product.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    private Product testProduct;

    @BeforeEach
    void setUp() {
        testProduct = Product.builder()
                .id("507f1f77bcf86cd799439011")
                .name("Test Product")
                .description("This is a test product for unit testing")
                .price(BigDecimal.valueOf(99.99))
                .stock(100)
                .category("Electronics")
                .sku("TEST-SKU-001")
                .imageUrl("https://example.com/image.jpg")
                .status(ProductStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    void testGetAllProducts() {
        when(productRepository.findAll()).thenReturn(Flux.just(testProduct));

        StepVerifier.create(productService.getAllProducts())
                .expectNext(testProduct)
                .verifyComplete();

        verify(productRepository, times(1)).findAll();
    }

    @Test
    void testGetProductById_Found() {
        when(productRepository.findById("507f1f77bcf86cd799439011"))
                .thenReturn(Mono.just(testProduct));

        StepVerifier.create(productService.getProductById("507f1f77bcf86cd799439011"))
                .expectNext(testProduct)
                .verifyComplete();

        verify(productRepository, times(1)).findById("507f1f77bcf86cd799439011");
    }

    @Test
    void testGetProductById_NotFound() {
        when(productRepository.findById("nonexistent"))
                .thenReturn(Mono.empty());

        StepVerifier.create(productService.getProductById("nonexistent"))
                .verifyComplete();

        verify(productRepository, times(1)).findById("nonexistent");
    }

    @Test
    void testCreateProduct() {
        Product productToCreate = Product.builder()
                .name("New Product")
                .description("Description of new product for testing purposes")
                .price(BigDecimal.valueOf(49.99))
                .stock(50)
                .category("Gadgets")
                .sku("NEW-SKU-001")
                .imageUrl("https://example.com/new-image.jpg")
                .status(ProductStatus.ACTIVE)
                .build();

        when(productRepository.save(any(Product.class))).thenReturn(Mono.just(testProduct));

        StepVerifier.create(productService.createProduct(productToCreate))
                .expectNext(testProduct)
                .verifyComplete();

        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    void testDeleteProduct() {
        when(productRepository.deleteById("507f1f77bcf86cd799439011"))
                .thenReturn(Mono.empty());

        StepVerifier.create(productService.deleteProduct("507f1f77bcf86cd799439011"))
                .verifyComplete();

        verify(productRepository, times(1)).deleteById("507f1f77bcf86cd799439011");
    }

    @Test
    void testGetProductsByCategory() {
        when(productRepository.findByCategory("Electronics"))
                .thenReturn(Flux.just(testProduct));

        StepVerifier.create(productService.getProductsByCategory("Electronics"))
                .expectNext(testProduct)
                .verifyComplete();

        verify(productRepository, times(1)).findByCategory("Electronics");
    }

    @Test
    void testSearchProductsByName() {
        when(productRepository.searchByName("Test"))
                .thenReturn(Flux.just(testProduct));

        StepVerifier.create(productService.searchProductsByName("Test"))
                .expectNext(testProduct)
                .verifyComplete();

        verify(productRepository, times(1)).searchByName("Test");
    }

    @Test
    void testGetTotalProductCount() {
        when(productRepository.count()).thenReturn(Mono.just(1L));

        StepVerifier.create(productService.getTotalProductCount())
                .expectNext(1L)
                .verifyComplete();

        verify(productRepository, times(1)).count();
    }
}
