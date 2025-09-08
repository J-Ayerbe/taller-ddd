package com.catalogo.application.dto;

import com.catalogo.domain.model.Categoria;
import com.catalogo.domain.model.Temporada;
import com.catalogo.domain.model.UnidadComercializacion;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.Set;

public class CrearProductoRequest {
    
    @NotBlank(message = "El nombre es requerido")
    private String nombre;
    
    @NotNull(message = "La categoría es requerida")
    private Categoria categoria;
    
    private String descripcion;
    
    @NotBlank(message = "El productorId es requerido")
    private String productorId;
    
    @NotBlank(message = "El tenantId es requerido")
    private String tenantId;
    
    @NotNull(message = "La unidad es requerida")
    private UnidadComercializacion unidad;
    
    @Valid
    @NotNull(message = "El precio es requerido")
    private DineroDto precio;
    
    private Set<Temporada> temporadas;
    
    private Set<String> etiquetas;
    
    @Valid
    private InventarioDto inventario;
    
    // Constructors
    public CrearProductoRequest() {}
    
    // Getters and Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public String getProductorId() { return productorId; }
    public void setProductorId(String productorId) { this.productorId = productorId; }
    
    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }
    
    public UnidadComercializacion getUnidad() { return unidad; }
    public void setUnidad(UnidadComercializacion unidad) { this.unidad = unidad; }
    
    public DineroDto getPrecio() { return precio; }
    public void setPrecio(DineroDto precio) { this.precio = precio; }
    
    public Set<Temporada> getTemporadas() { return temporadas; }
    public void setTemporadas(Set<Temporada> temporadas) { this.temporadas = temporadas; }
    
    public Set<String> getEtiquetas() { return etiquetas; }
    public void setEtiquetas(Set<String> etiquetas) { this.etiquetas = etiquetas; }
    
    public InventarioDto getInventario() { return inventario; }
    public void setInventario(InventarioDto inventario) { this.inventario = inventario; }
    
    public static class DineroDto {
        @NotNull(message = "El monto es requerido")
        @PositiveOrZero(message = "El monto debe ser mayor o igual a cero")
        private BigDecimal monto;
        
        private String moneda = "COP";
        
        public DineroDto() {}
        
        public BigDecimal getMonto() { return monto; }
        public void setMonto(BigDecimal monto) { this.monto = monto; }
        
        public String getMoneda() { return moneda; }
        public void setMoneda(String moneda) { this.moneda = moneda; }
    }
    
    public static class InventarioDto {
        @PositiveOrZero(message = "La cantidad debe ser mayor o igual a cero")
        private int cantidad = 0;
        
        public InventarioDto() {}
        
        public int getCantidad() { return cantidad; }
        public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    }
}
