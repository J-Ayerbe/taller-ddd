package com.catalogo.infrastructure.persistence;

import com.catalogo.domain.model.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Table(name = "productos")
public class ProductoEntity {
    
    @Id
    @Column(name = "producto_id")
    private String productoId;
    
    @Column(name = "nombre", nullable = false)
    private String nombre;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "categoria", nullable = false)
    private Categoria categoria;
    
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;
    
    @Column(name = "productor_id", nullable = false)
    private String productorId;
    
    @Column(name = "tenant_id", nullable = false)
    private String tenantId;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "unidad", nullable = false)
    private UnidadComercializacion unidad;
    
    @Column(name = "precio_monto", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioMonto;
    
    @Column(name = "precio_moneda", nullable = false)
    private String precioMoneda = "COP";
    
    @Column(name = "temporadas", columnDefinition = "TEXT")
    private String temporadasJson;
    
    @Column(name = "etiquetas", columnDefinition = "TEXT")
    private String etiquetasJson;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoPublicacion estadoPublicacion;
    
    @OneToOne(mappedBy = "producto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private InventarioEntity inventario;
    
    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ImagenEntity> imagenes;
    
    @Column(name = "creado_en", nullable = false)
    private LocalDateTime creadoEn;
    
    @Column(name = "actualizado_en", nullable = false)
    private LocalDateTime actualizadoEn;
    
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    // Constructors
    public ProductoEntity() {}
    
    public static ProductoEntity fromDomain(Producto producto) {
        ProductoEntity entity = new ProductoEntity();
        entity.productoId = producto.getProductoId().getValue();
        entity.nombre = producto.getNombre().getValue();
        entity.categoria = producto.getCategoria();
        entity.descripcion = producto.getDescripcion();
        entity.productorId = producto.getProductorId().getValue();
        entity.tenantId = producto.getTenantId().getValue();
        entity.unidad = producto.getUnidad();
        entity.precioMonto = producto.getPrecio().getMonto();
        entity.precioMoneda = producto.getPrecio().getMoneda();
        entity.estadoPublicacion = producto.getEstadoPublicacion();
        entity.creadoEn = producto.getCreadoEn();
        entity.actualizadoEn = producto.getActualizadoEn();
        
        // Serializar temporadas
        try {
            entity.temporadasJson = objectMapper.writeValueAsString(producto.getTemporadas());
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializando temporadas", e);
        }
        
        // Serializar etiquetas
        try {
            Set<String> etiquetasStr = producto.getEtiquetas().stream()
                .map(Etiqueta::getValue)
                .collect(Collectors.toSet());
            entity.etiquetasJson = objectMapper.writeValueAsString(etiquetasStr);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializando etiquetas", e);
        }
        
        // Crear inventario entity
        entity.inventario = InventarioEntity.fromDomain(producto.getInventarioActual(), entity);
        
        // Crear imagenes entities
        entity.imagenes = producto.getImagenes().stream()
            .map(imagen -> ImagenEntity.fromDomain(imagen, entity))
            .collect(Collectors.toList());
        
        return entity;
    }
    
    public Producto toDomain() {
        // Deserializar temporadas
        Set<Temporada> temporadas;
        try {
            temporadas = objectMapper.readValue(temporadasJson, new TypeReference<Set<Temporada>>() {});
        } catch (JsonProcessingException e) {
            temporadas = new HashSet<>();
        }
        
        // Deserializar etiquetas
        Set<Etiqueta> etiquetas;
        try {
            Set<String> etiquetasStr = objectMapper.readValue(etiquetasJson, new TypeReference<Set<String>>() {});
            etiquetas = etiquetasStr.stream()
                .map(Etiqueta::of)
                .collect(Collectors.toSet());
        } catch (JsonProcessingException e) {
            etiquetas = new HashSet<>();
        }
        
        // Crear inventario domain
        Inventario inventarioDomain = inventario != null ? inventario.toDomain() : new Inventario(0);
        
        // Crear producto domain
        Producto producto = new Producto(
            new NombreProducto(nombre),
            categoria,
            descripcion,
            ProductorId.of(productorId),
            ZonaVeredalId.of(tenantId),
            unidad,
            Dinero.of(precioMonto),
            temporadas,
            etiquetas,
            inventarioDomain
        );
        
        // Setear campos que no se pueden cambiar en constructor
        producto.setProductoId(ProductoId.of(productoId));
        producto.setCreadoEn(creadoEn);
        producto.setActualizadoEn(actualizadoEn);
        
        // Agregar imágenes
        if (imagenes != null) {
            imagenes.forEach(imagenEntity -> {
                Imagen imagen = imagenEntity.toDomain();
                producto.agregarImagen(imagen);
            });
        }
        
        return producto;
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
    
    public BigDecimal getPrecioMonto() { return precioMonto; }
    public void setPrecioMonto(BigDecimal precioMonto) { this.precioMonto = precioMonto; }
    
    public String getPrecioMoneda() { return precioMoneda; }
    public void setPrecioMoneda(String precioMoneda) { this.precioMoneda = precioMoneda; }
    
    public String getTemporadasJson() { return temporadasJson; }
    public void setTemporadasJson(String temporadasJson) { this.temporadasJson = temporadasJson; }
    
    public String getEtiquetasJson() { return etiquetasJson; }
    public void setEtiquetasJson(String etiquetasJson) { this.etiquetasJson = etiquetasJson; }
    
    public EstadoPublicacion getEstadoPublicacion() { return estadoPublicacion; }
    public void setEstadoPublicacion(EstadoPublicacion estadoPublicacion) { this.estadoPublicacion = estadoPublicacion; }
    
    public InventarioEntity getInventario() { return inventario; }
    public void setInventario(InventarioEntity inventario) { this.inventario = inventario; }
    
    public List<ImagenEntity> getImagenes() { return imagenes; }
    public void setImagenes(List<ImagenEntity> imagenes) { this.imagenes = imagenes; }
    
    public LocalDateTime getCreadoEn() { return creadoEn; }
    public void setCreadoEn(LocalDateTime creadoEn) { this.creadoEn = creadoEn; }
    
    public LocalDateTime getActualizadoEn() { return actualizadoEn; }
    public void setActualizadoEn(LocalDateTime actualizadoEn) { this.actualizadoEn = actualizadoEn; }
}
