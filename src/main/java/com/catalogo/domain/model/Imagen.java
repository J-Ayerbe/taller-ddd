package com.catalogo.domain.model;

import java.util.Objects;

public class Imagen {
    private final String url;
    private final String alt;
    private final int orden;
    
    public Imagen(String url, String alt, int orden) {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("La URL de la imagen no puede ser nula o vacía");
        }
        if (orden < 0) {
            throw new IllegalArgumentException("El orden debe ser mayor o igual a cero");
        }
        this.url = url;
        this.alt = alt != null ? alt : "";
        this.orden = orden;
    }
    
    public String getUrl() {
        return url;
    }
    
    public String getAlt() {
        return alt;
    }
    
    public int getOrden() {
        return orden;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Imagen imagen = (Imagen) o;
        return orden == imagen.orden && Objects.equals(url, imagen.url) && Objects.equals(alt, imagen.alt);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(url, alt, orden);
    }
    
    @Override
    public String toString() {
        return String.format("Imagen{url='%s', alt='%s', orden=%d}", url, alt, orden);
    }
}
