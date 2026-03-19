package com.erikson.product.model;

public enum ProductStatus {
    ACTIVE("Activo"),
    INACTIVE("Inactivo");

    private final String description;

    ProductStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
