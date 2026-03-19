package com.erikson.product.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.hibernate.validator.constraints.URL;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "product")
@Schema(description = "Modelo de Producto con mínimo 8 campos")
public class Product {

    @Id
    @Schema(description = "ID único del producto (generado automáticamente)", example = "507f1f77bcf86cd799439011")
    private String id;

    @NotBlank(message = "El nombre del producto no puede estar vacío")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Schema(description = "Nombre del producto", example = "Laptop Dell XPS 13")
    private String name;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Size(min = 10, max = 500, message = "La descripción debe tener entre 10 y 500 caracteres")
    @Schema(description = "Descripción detallada del producto")
    private String description;

    @NotNull(message = "El precio no puede ser nulo")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
    @Schema(description = "Precio del producto", example = "1299.99")
    private BigDecimal price;

    @NotNull(message = "La cantidad en stock no puede ser nula")
    @Min(value = 0, message = "La cantidad no puede ser negativa")
    @Schema(description = "Cantidad disponible en stock", example = "50")
    private Integer stock;

    @NotBlank(message = "La categoría no puede estar vacía")
    @Schema(description = "Categoría del producto", example = "Electrónica")
    private String category;

    @NotBlank(message = "El SKU no puede estar vacío")
    @Pattern(regexp = "^[A-Z0-9-]+$", message = "El SKU debe contener solo letras mayúsculas, números y guienes")
    @Schema(description = "SKU único del producto", example = "DELL-XPS-13-2024")
    private String sku;

    @URL(message = "La URL de la imagen debe ser válida")
    @Schema(description = "URL de la imagen del producto")
    private String imageUrl;

    @NotNull(message = "El estado del producto no puede ser nulo")
    @Schema(description = "Estado del producto (ACTIVE o INACTIVE)", example = "ACTIVE")
    private ProductStatus status;

    @Builder.Default
    @Schema(description = "Fecha de creación del producto")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Builder.Default
    @Schema(description = "Fecha de última actualización")
    private LocalDateTime updatedAt = LocalDateTime.now();
}
