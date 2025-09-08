package com.catalogo.domain.model;

import java.util.Objects;

public class ProductorId {
    private final String value;
    
    public ProductorId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("ProductorId no puede ser nulo o vacío");
        }
        this.value = value;
    }
    
    public static ProductorId of(String value) {
        return new ProductorId(value);
    }
    
    public String getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductorId that = (ProductorId) o;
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
