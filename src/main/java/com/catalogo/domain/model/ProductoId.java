package com.catalogo.domain.model;

import java.util.Objects;
import java.util.UUID;

public class ProductoId {
    private final String value;
    
    public ProductoId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("ProductoId no puede ser nulo o vacío");
        }
        this.value = value;
    }
    
    public static ProductoId generate() {
        return new ProductoId("CAT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
    }
    
    public static ProductoId of(String value) {
        return new ProductoId(value);
    }
    
    public String getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductoId that = (ProductoId) o;
        return Objects.equals(value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return value;
    }
}
