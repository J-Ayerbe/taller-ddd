package com.catalogo.domain.model;

public enum UnidadComercializacion {
    KILO("Kilo"),
    LIBRA("Libra"),
    BULTO("Bulto"),
    ATADO("Atado"),
    CANASTILLA("Canastilla"),
    UNIDAD("Unidad");
    
    private final String displayName;
    
    UnidadComercializacion(String displayName) {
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
