package com.catalogo.domain.model;

public enum Temporada {
    VERANO("Verano"),
    INVIERNO("Invierno"),
    TODO_EL_ANO("Todo el año");
    
    private final String displayName;
    
    Temporada(String displayName) {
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
