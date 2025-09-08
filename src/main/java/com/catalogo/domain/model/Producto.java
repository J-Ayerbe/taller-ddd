package com.catalogo.domain.model;

import com.catalogo.domain.event.DomainEvent;
import com.catalogo.domain.event.ProductoPublicado;
import com.catalogo.domain.event.ProductoDespublicado;
import com.catalogo.domain.event.StockAgotado;

import java.time.LocalDateTime;
import java.util.*;

public class Producto {
    private ProductoId productoId;
    private NombreProducto nombre;
    private Categoria categoria;
    private String descripcion;
    private ProductorId productorId;
    private ZonaVeredalId tenantId;
    private UnidadComercializacion unidad;
    private Dinero precio;
    private Set<Temporada> temporadas;
    private Set<Etiqueta> etiquetas;
    private EstadoPublicacion estadoPublicacion;
    private Inventario inventarioActual;
    private List<Imagen> imagenes;
    private LocalDateTime creadoEn;
    private LocalDateTime actualizadoEn;
    
    // Eventos de dominio
    private List<DomainEvent> domainEvents = new ArrayList<>();
    
    public Producto(NombreProducto nombre, Categoria categoria, String descripcion,
                   ProductorId productorId, ZonaVeredalId tenantId, UnidadComercializacion unidad,
                   Dinero precio, Set<Temporada> temporadas, Set<Etiqueta> etiquetas,
                   Inventario inventario) {
        this.productoId = ProductoId.generate();
        this.nombre = Objects.requireNonNull(nombre, "El nombre es requerido");
        this.categoria = Objects.requireNonNull(categoria, "La categoría es requerida");
        this.descripcion = descripcion;
        this.productorId = Objects.requireNonNull(productorId, "El productorId es requerido");
        this.tenantId = Objects.requireNonNull(tenantId, "El tenantId es requerido");
        this.unidad = Objects.requireNonNull(unidad, "La unidad es requerida");
        this.precio = Objects.requireNonNull(precio, "El precio es requerido");
        this.temporadas = temporadas != null ? new HashSet<>(temporadas) : new HashSet<>();
        this.etiquetas = etiquetas != null ? new HashSet<>(etiquetas) : new HashSet<>();
        this.estadoPublicacion = EstadoPublicacion.BORRADOR;
        this.inventarioActual = Objects.requireNonNull(inventario, "El inventario es requerido");
        this.imagenes = new ArrayList<>();
        this.creadoEn = LocalDateTime.now();
        this.actualizadoEn = LocalDateTime.now();
    }
    
    public void publicar() {
        validarInvariantesParaPublicacion();
        this.estadoPublicacion = EstadoPublicacion.PUBLICADO;
        this.actualizadoEn = LocalDateTime.now();
        
        // Emitir evento de dominio
        ProductoPublicado evento = new ProductoPublicado(
            this.productoId.getValue(),
            this.tenantId.getValue(),
            this.productorId.getValue(),
            this.categoria,
            this.nombre.getValue(),
            new ArrayList<>(this.temporadas)
        );
        addDomainEvent(evento);
    }
    
    public void despublicar(String motivo) {
        if (this.estadoPublicacion != EstadoPublicacion.PUBLICADO) {
            throw new IllegalStateException("Solo se pueden despublicar productos publicados");
        }
        this.estadoPublicacion = EstadoPublicacion.NO_DISPONIBLE;
        this.actualizadoEn = LocalDateTime.now();
        
        // Emitir evento de dominio
        ProductoDespublicado evento = new ProductoDespublicado(
            this.productoId.getValue(),
            motivo != null ? motivo : "Sin motivo especificado"
        );
        addDomainEvent(evento);
    }
    
    public void actualizarInventario(int delta) {
        int cantidadAnterior = this.inventarioActual.getCantidad();
        this.inventarioActual.ajustar(delta);
        this.actualizadoEn = LocalDateTime.now();
        
        // Si el stock se agota, emitir evento
        if (cantidadAnterior > 0 && this.inventarioActual.estaAgotado()) {
            StockAgotado evento = new StockAgotado(
                this.productoId.getValue(),
                this.tenantId.getValue()
            );
            addDomainEvent(evento);
        }
    }
    
    public void actualizarDatos(NombreProducto nombre, String descripcion, Dinero precio,
                               Set<Temporada> temporadas, Set<Etiqueta> etiquetas) {
        if (nombre != null) this.nombre = nombre;
        this.descripcion = descripcion;
        if (precio != null) this.precio = precio;
        if (temporadas != null) this.temporadas = new HashSet<>(temporadas);
        if (etiquetas != null) this.etiquetas = new HashSet<>(etiquetas);
        this.actualizadoEn = LocalDateTime.now();
    }
    
    public void agregarImagen(Imagen imagen) {
        Objects.requireNonNull(imagen, "La imagen no puede ser nula");
        this.imagenes.add(imagen);
        this.actualizadoEn = LocalDateTime.now();
    }
    
    public void removerImagen(int orden) {
        this.imagenes.removeIf(img -> img.getOrden() == orden);
        this.actualizadoEn = LocalDateTime.now();
    }
    
    private void validarInvariantesParaPublicacion() {
        if (nombre == null) {
            throw new IllegalStateException("El nombre es requerido para publicar");
        }
        if (categoria == null) {
            throw new IllegalStateException("La categoría es requerida para publicar");
        }
        if (productorId == null) {
            throw new IllegalStateException("El productorId es requerido para publicar");
        }
        if (tenantId == null) {
            throw new IllegalStateException("El tenantId es requerido para publicar");
        }
        if (unidad == null) {
            throw new IllegalStateException("La unidad es requerida para publicar");
        }
        if (precio == null) {
            throw new IllegalStateException("El precio es requerido para publicar");
        }
        
        // Al menos debe tener inventario > 0 O ser un producto de temporada
        if (!inventarioActual.tieneStock() && temporadas.isEmpty()) {
            throw new IllegalStateException(
                "Para publicar debe tener inventario disponible o ser un producto de temporada");
        }
    }
    
    // Gestión de eventos de dominio
    private void addDomainEvent(DomainEvent event) {
        this.domainEvents.add(event);
    }
    
    public List<DomainEvent> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }
    
    public void clearDomainEvents() {
        this.domainEvents.clear();
    }
    
    // Getters
    public ProductoId getProductoId() { return productoId; }
    public NombreProducto getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
    public String getDescripcion() { return descripcion; }
    public ProductorId getProductorId() { return productorId; }
    public ZonaVeredalId getTenantId() { return tenantId; }
    public UnidadComercializacion getUnidad() { return unidad; }
    public Dinero getPrecio() { return precio; }
    public Set<Temporada> getTemporadas() { return Collections.unmodifiableSet(temporadas); }
    public Set<Etiqueta> getEtiquetas() { return Collections.unmodifiableSet(etiquetas); }
    public EstadoPublicacion getEstadoPublicacion() { return estadoPublicacion; }
    public Inventario getInventarioActual() { return inventarioActual; }
    public List<Imagen> getImagenes() { return Collections.unmodifiableList(imagenes); }
    public LocalDateTime getCreadoEn() { return creadoEn; }
    public LocalDateTime getActualizadoEn() { return actualizadoEn; }
    
    // Para uso interno de JPA
    protected Producto() {}
    
    public void setProductoId(ProductoId productoId) { this.productoId = productoId; }
    public void setCreadoEn(LocalDateTime creadoEn) { this.creadoEn = creadoEn; }
    public void setActualizadoEn(LocalDateTime actualizadoEn) { this.actualizadoEn = actualizadoEn; }
}
