package com.catalogo.domain.model;

public enum Categoria {
    CAFE("Café"),
    FRUTAS("Frutas"),
    TUBERCULOS("Tubérculos"),
    GRANOS("Granos"),
    LACTEOS("Lácteos"),
    HORTALIZAS("Hortalizas"),
    PLANTAS_MEDICINALES("Plantas Medicinales");
    
    private final String displayName;
    
    Categoria(String displayName) {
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
