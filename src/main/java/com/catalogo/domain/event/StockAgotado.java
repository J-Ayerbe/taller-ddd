package com.catalogo.domain.event;

public class StockAgotado extends DomainEvent {
    private final String productoId;
    private final String tenantId;
    
    public StockAgotado(String productoId, String tenantId) {
        super("StockAgotado");
        this.productoId = productoId;
        this.tenantId = tenantId;
    }
    
    public String getProductoId() { return productoId; }
    public String getTenantId() { return tenantId; }
}
