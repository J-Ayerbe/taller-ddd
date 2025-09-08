package com.catalogo.infrastructure.persistence;

import com.catalogo.domain.model.Imagen;

import jakarta.persistence.*;

@Entity
@Table(name = "imagenes_producto")
public class ImagenEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "imagen_id")
    private Long imagenId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private ProductoEntity producto;
    
    @Column(name = "url", nullable = false)
    private String url;
    
    @Column(name = "alt")
    private String alt;
    
    @Column(name = "orden", nullable = false)
    private int orden;
    
    // Constructors
    public ImagenEntity() {}
    
    public static ImagenEntity fromDomain(Imagen imagen, ProductoEntity producto) {
        ImagenEntity entity = new ImagenEntity();
        entity.producto = producto;
        entity.url = imagen.getUrl();
        entity.alt = imagen.getAlt();
        entity.orden = imagen.getOrden();
        return entity;
    }
    
    public Imagen toDomain() {
        return new Imagen(url, alt, orden);
    }
    
    // Getters and Setters
    public Long getImagenId() { return imagenId; }
    public void setImagenId(Long imagenId) { this.imagenId = imagenId; }
    
    public ProductoEntity getProducto() { return producto; }
    public void setProducto(ProductoEntity producto) { this.producto = producto; }
    
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    
    public String getAlt() { return alt; }
    public void setAlt(String alt) { this.alt = alt; }
    
    public int getOrden() { return orden; }
    public void setOrden(int orden) { this.orden = orden; }
}
