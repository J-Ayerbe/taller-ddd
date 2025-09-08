package com.catalogo.infrastructure.persistence;

import com.catalogo.domain.model.Inventario;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventarios")
public class InventarioEntity {
    
    @Id
    @Column(name = "producto_id")
    private String productoId;
    
    @OneToOne
    @MapsId
    @JoinColumn(name = "producto_id")
    private ProductoEntity producto;
    
    @Column(name = "cantidad", nullable = false)
    private int cantidad;
    
    @Column(name = "ultima_actualizacion", nullable = false)
    private LocalDateTime ultimaActualizacion;
    
    // Constructors
    public InventarioEntity() {}
    
    public static InventarioEntity fromDomain(Inventario inventario, ProductoEntity producto) {
        InventarioEntity entity = new InventarioEntity();
        entity.producto = producto;
        entity.productoId = producto.getProductoId();
        entity.cantidad = inventario.getCantidad();
        entity.ultimaActualizacion = inventario.getUltimaActualizacion();
        return entity;
    }
    
    public Inventario toDomain() {
        Inventario inventario = new Inventario(0); // Crear con 0 y luego setear
        inventario.setCantidad(cantidad);
        inventario.setUltimaActualizacion(ultimaActualizacion);
        return inventario;
    }
    
    // Getters and Setters
    public String getProductoId() { return productoId; }
    public void setProductoId(String productoId) { this.productoId = productoId; }
    
    public ProductoEntity getProducto() { return producto; }
    public void setProducto(ProductoEntity producto) { this.producto = producto; }
    
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    
    public LocalDateTime getUltimaActualizacion() { return ultimaActualizacion; }
    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }
}
