package com.catalogo.application.dto;

import com.catalogo.domain.model.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ProductoResponse {
    private String productoId;
    private String nombre;
    private Categoria categoria;
    private String descripcion;
    private String productorId;
    private String tenantId;
    private UnidadComercializacion unidad;
    private DineroDto precio;
    private Set<Temporada> temporadas;
    private Set<String> etiquetas;
    private EstadoPublicacion estadoPublicacion;
    private InventarioDto inventario;
    private List<ImagenDto> imagenes;
    private boolean disponible;
    private LocalDateTime creadoEn;
    private LocalDateTime actualizadoEn;
    
    public ProductoResponse() {}
    
    public static ProductoResponse from(Producto producto, boolean disponible) {
        ProductoResponse response = new ProductoResponse();
        response.productoId = producto.getProductoId().getValue();
        response.nombre = producto.getNombre().getValue();
        response.categoria = producto.getCategoria();
        response.descripcion = producto.getDescripcion();
        response.productorId = producto.getProductorId().getValue();
        response.tenantId = producto.getTenantId().getValue();
        response.unidad = producto.getUnidad();
        response.precio = new DineroDto(producto.getPrecio().getMonto(), producto.getPrecio().getMoneda());
        response.temporadas = producto.getTemporadas();
        response.etiquetas = producto.getEtiquetas().stream()
            .map(Etiqueta::getValue)
            .collect(Collectors.toSet());
        response.estadoPublicacion = producto.getEstadoPublicacion();
        response.inventario = new InventarioDto(
            producto.getInventarioActual().getCantidad(),
            producto.getInventarioActual().getUltimaActualizacion()
        );
        response.imagenes = producto.getImagenes().stream()
            .map(img -> new ImagenDto(img.getUrl(), img.getAlt(), img.getOrden()))
            .collect(Collectors.toList());
        response.disponible = disponible;
        response.creadoEn = producto.getCreadoEn();
        response.actualizadoEn = producto.getActualizadoEn();
        return response;
    }
    
    // Getters and Setters
    public String getProductoId() { return productoId; }
    public void setProductoId(String productoId) { this.productoId = productoId; }
    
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
    
    public EstadoPublicacion getEstadoPublicacion() { return estadoPublicacion; }
    public void setEstadoPublicacion(EstadoPublicacion estadoPublicacion) { this.estadoPublicacion = estadoPublicacion; }
    
    public InventarioDto getInventario() { return inventario; }
    public void setInventario(InventarioDto inventario) { this.inventario = inventario; }
    
    public List<ImagenDto> getImagenes() { return imagenes; }
    public void setImagenes(List<ImagenDto> imagenes) { this.imagenes = imagenes; }
    
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
    
    public LocalDateTime getCreadoEn() { return creadoEn; }
    public void setCreadoEn(LocalDateTime creadoEn) { this.creadoEn = creadoEn; }
    
    public LocalDateTime getActualizadoEn() { return actualizadoEn; }
    public void setActualizadoEn(LocalDateTime actualizadoEn) { this.actualizadoEn = actualizadoEn; }
    
    public static class DineroDto {
        private BigDecimal monto;
        private String moneda;
        
        public DineroDto() {}
        
        public DineroDto(BigDecimal monto, String moneda) {
            this.monto = monto;
            this.moneda = moneda;
        }
        
        public BigDecimal getMonto() { return monto; }
        public void setMonto(BigDecimal monto) { this.monto = monto; }
        
        public String getMoneda() { return moneda; }
        public void setMoneda(String moneda) { this.moneda = moneda; }
    }
    
    public static class InventarioDto {
        private int cantidad;
        private LocalDateTime ultimaActualizacion;
        
        public InventarioDto() {}
        
        public InventarioDto(int cantidad, LocalDateTime ultimaActualizacion) {
            this.cantidad = cantidad;
            this.ultimaActualizacion = ultimaActualizacion;
        }
        
        public int getCantidad() { return cantidad; }
        public void setCantidad(int cantidad) { this.cantidad = cantidad; }
        
        public LocalDateTime getUltimaActualizacion() { return ultimaActualizacion; }
        public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) { this.ultimaActualizacion = ultimaActualizacion; }
    }
    
    public static class ImagenDto {
        private String url;
        private String alt;
        private int orden;
        
        public ImagenDto() {}
        
        public ImagenDto(String url, String alt, int orden) {
            this.url = url;
            this.alt = alt;
            this.orden = orden;
        }
        
        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }
        
        public String getAlt() { return alt; }
        public void setAlt(String alt) { this.alt = alt; }
        
        public int getOrden() { return orden; }
        public void setOrden(int orden) { this.orden = orden; }
    }
}
