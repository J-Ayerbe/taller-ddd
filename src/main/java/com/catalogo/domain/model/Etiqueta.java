package com.catalogo.domain.model;

import java.util.Objects;

public class Etiqueta {
    private final String value;
    
    public Etiqueta(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("La etiqueta no puede ser nula o vacía");
        }
        if (value.length() > 50) {
            throw new IllegalArgumentException("La etiqueta no puede exceder 50 caracteres");
        }
        this.value = value.trim().toLowerCase();
    }
    
    public static Etiqueta of(String value) {
        return new Etiqueta(value);
    }
    
    public String getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Etiqueta etiqueta = (Etiqueta) o;
        return Objects.equals(value, etiqueta.value);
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
