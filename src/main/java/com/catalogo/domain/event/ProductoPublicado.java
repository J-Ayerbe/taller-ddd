package com.catalogo.domain.event;

import com.catalogo.domain.model.Categoria;
import com.catalogo.domain.model.Temporada;

import java.util.List;

public class ProductoPublicado extends DomainEvent {
    private final String productoId;
    private final String tenantId;
    private final String productorId;
    private final Categoria categoria;
    private final String nombre;
    private final List<Temporada> temporadas;
    
    public ProductoPublicado(String productoId, String tenantId, String productorId,
                           Categoria categoria, String nombre, List<Temporada> temporadas) {
        super("ProductoPublicado");
        this.productoId = productoId;
        this.tenantId = tenantId;
        this.productorId = productorId;
        this.categoria = categoria;
        this.nombre = nombre;
        this.temporadas = temporadas;
    }
    
    public String getProductoId() { return productoId; }
    public String getTenantId() { return tenantId; }
    public String getProductorId() { return productorId; }
    public Categoria getCategoria() { return categoria; }
    public String getNombre() { return nombre; }
    public List<Temporada> getTemporadas() { return temporadas; }
}
