package com.catalogo.domain.model;

public enum EstadoPublicacion {
    BORRADOR("Borrador"),
    PUBLICADO("Publicado"),
    NO_DISPONIBLE("No Disponible");
    
    private final String displayName;
    
    EstadoPublicacion(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
