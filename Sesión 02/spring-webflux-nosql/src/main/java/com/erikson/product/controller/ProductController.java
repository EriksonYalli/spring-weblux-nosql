package com.erikson.product.controller;

import com.erikson.product.model.Product;
import com.erikson.product.model.ProductStatus;
import com.erikson.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Product", description = "Endpoints para gestionar productos")
public class ProductController {

    private final ProductService productService;

    /**
     * OBTENER TODOS LOS PRODUCTOS - GET /api/products
     */
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Obtener todos los productos", description = "Retorna una lista de todos los productos disponibles")
    @ApiResponse(responseCode = "200", description = "Lista de productos obtenida exitosamente",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Product.class)))
    public Flux<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    /**
     * OBTENER PRODUCTO POR ID - GET /api/products/{id}
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID", description = "Retorna un producto específico por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public Mono<ResponseEntity<Product>> getProductById(
            @PathVariable
            @Parameter(description = "ID del producto", example = "507f1f77bcf86cd799439011")
            String id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    /**
     * CREAR NUEVO PRODUCTO - POST /api/products
     */
    @PostMapping
    @Operation(summary = "Crear nuevo producto", description = "Crea un nuevo producto en la base de datos")
    @ApiResponse(responseCode = "201", description = "Producto creado exitosamente")
    public Mono<ResponseEntity<Product>> createProduct(
            @Valid @RequestBody
            @Parameter(description = "Datos del nuevo producto")
            Product product) {
        return productService.createProduct(product)
                .map(createdProduct -> ResponseEntity.status(HttpStatus.CREATED).body(createdProduct));
    }

    /**
     * ACTUALIZAR PRODUCTO - PUT /api/products/{id}
     */
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto", description = "Actualiza los datos de un producto existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Producto actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public Mono<ResponseEntity<Product>> updateProduct(
            @PathVariable
            @Parameter(description = "ID del producto a actualizar")
            String id,
            @Valid @RequestBody
            @Parameter(description = "Nuevos datos del producto")
            Product productUpdate) {
        return productService.updateProduct(id, productUpdate)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> Mono.just(ResponseEntity.notFound().build()));
    }

    /**
     * ELIMINAR PRODUCTO - DELETE /api/products/{id}
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar producto", description = "Elimina un producto de la base de datos")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Producto eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public Mono<ResponseEntity<Void>> deleteProduct(
            @PathVariable
            @Parameter(description = "ID del producto a eliminar")
            String id) {
        return productService.deleteProduct(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()))
                .onErrorResume(error -> Mono.just(ResponseEntity.notFound().build()));
    }

    /**
     * BUSCAR POR CATEGORÍA - GET /api/products/category/{categoryName}
     */
    @GetMapping("/category/{categoryName}")
    @Operation(summary = "Buscar productos por categoría", description = "Retorna todos los productos de una categoría específica")
    @ApiResponse(responseCode = "200", description = "Lista de productos de la categoría")
    public Flux<Product> getProductsByCategory(
            @PathVariable
            @Parameter(description = "Nombre de la categoría")
            String categoryName) {
        return productService.getProductsByCategory(categoryName);
    }

    /**
     * BUSCAR POR NOMBRE - GET /api/products/search?query=nombre
     */
    @GetMapping("/search")
    @Operation(summary = "Buscar productos por nombre", description = "Busca productos cuyo nombre contenga el texto especificado")
    @ApiResponse(responseCode = "200", description = "Lista de productos encontrados")
    public Flux<Product> searchProducts(
            @RequestParam
            @Parameter(description = "Texto a buscar en el nombre del producto")
            String query) {
        return productService.searchProductsByName(query);
    }

    /**
     * OBTENER POR ESTADO - GET /api/products/status/{status}
     */
    @GetMapping("/status/{status}")
    @Operation(summary = "Obtener productos por estado", description = "Retorna productos filtrados por estado (ACTIVE o INACTIVE)")
    @ApiResponse(responseCode = "200", description = "Lista de productos con el estado especificado")
    public Flux<Product> getProductsByStatus(
            @PathVariable
            @Parameter(description = "Estado del producto (ACTIVE o INACTIVE)")
            ProductStatus status) {
        return productService.getProductsByStatus(status);
    }

    /**
     * CONTAR TOTAL DE PRODUCTOS - GET /api/products/count/total
     */
    @GetMapping("/count/total")
    @Operation(summary = "Contar total de productos", description = "Retorna el número total de productos en la base de datos")
    @ApiResponse(responseCode = "200", description = "Número total de productos")
    public Mono<Long> getTotalCount() {
        return productService.getTotalProductCount();
    }

    /**
     * CONTAR POR CATEGORÍA - GET /api/products/count/category/{categoryName}
     */
    @GetMapping("/count/category/{categoryName}")
    @Operation(summary = "Contar productos por categoría", description = "Retorna el número de productos en una categoría específica")
    @ApiResponse(responseCode = "200", description = "Número de productos en la categoría")
    public Mono<Long> getCountByCategory(
            @PathVariable
            @Parameter(description = "Nombre de la categoría")
            String categoryName) {
        return productService.getProductCountByCategory(categoryName);
    }

    /**
     * ACTUALIZAR STOCK - PATCH /api/products/{id}/stock
     */
    @PatchMapping("/{id}/stock")
    @Operation(summary = "Actualizar stock de producto", description = "Actualiza solo el stock de un producto")
    @ApiResponse(responseCode = "200", description = "Stock actualizado exitosamente")
    public Mono<ResponseEntity<Product>> updateStock(
            @PathVariable
            @Parameter(description = "ID del producto")
            String id,
            @RequestParam
            @Parameter(description = "Nueva cantidad en stock")
            Integer newStock) {
        return productService.updateProductStock(id, newStock)
                .map(ResponseEntity::ok)
                .onErrorResume(error -> Mono.just(ResponseEntity.notFound().build()));
    }

    /**
     * HEALTH CHECK - GET /api/products/health
     */
    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Verifica que el servicio está funcionando correctamente")
    @ApiResponse(responseCode = "200", description = "Servicio disponible")
    public Mono<ResponseEntity<String>> health() {
        return Mono.just(ResponseEntity.ok("Product Service is running!"));
    }
}
