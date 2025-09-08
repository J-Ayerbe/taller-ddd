package com.catalogo.domain.model;

import java.util.Objects;

public class ZonaVeredalId {
    private final String value;
    
    public ZonaVeredalId(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("ZonaVeredalId no puede ser nulo o vacío");
        }
        this.value = value;
    }
    
    public static ZonaVeredalId of(String value) {
        return new ZonaVeredalId(value);
    }
    
    public String getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ZonaVeredalId that = (ZonaVeredalId) o;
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
