package com.catalogo.domain.event;

public class ProductoDespublicado extends DomainEvent {
    private final String productoId;
    private final String motivo;
    
    public ProductoDespublicado(String productoId, String motivo) {
        super("ProductoDespublicado");
        this.productoId = productoId;
        this.motivo = motivo;
    }
    
    public String getProductoId() { return productoId; }
    public String getMotivo() { return motivo; }
}
