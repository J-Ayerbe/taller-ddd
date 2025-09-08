package com.catalogo.domain.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ProductoTest {
    
    @Test
    void deberiaCrearProductoEnBorrador() {
        // Given
        NombreProducto nombre = new NombreProducto("Café madurito");
        Categoria categoria = Categoria.CAFE;
        ProductorId productorId = ProductorId.of("PROD-9");
        ZonaVeredalId tenantId = ZonaVeredalId.of("ZV-CAUCA-POPAYAN");
        UnidadComercializacion unidad = UnidadComercializacion.LIBRA;
        Dinero precio = Dinero.of(BigDecimal.valueOf(12000));
        Set<Temporada> temporadas = Set.of(Temporada.VERANO);
        Set<Etiqueta> etiquetas = Set.of(Etiqueta.of("orgánico"));
        Inventario inventario = new Inventario(25);
        
        // When
        Producto producto = new Producto(nombre, categoria, null, productorId, tenantId, 
                                       unidad, precio, temporadas, etiquetas, inventario);
        
        // Then
        assertEquals(EstadoPublicacion.BORRADOR, producto.getEstadoPublicacion());
        assertEquals(nombre, producto.getNombre());
        assertEquals(categoria, producto.getCategoria());
        assertEquals(25, producto.getInventarioActual().getCantidad());
        assertNotNull(producto.getProductoId());
    }
    
    @Test
    void deberiaPublicarProductoConInventario() {
        // Given
        Producto producto = crearProductoValido();
        
        // When
        producto.publicar();
        
        // Then
        assertEquals(EstadoPublicacion.PUBLICADO, producto.getEstadoPublicacion());
        assertEquals(1, producto.getDomainEvents().size());
        assertEquals("ProductoPublicado", producto.getDomainEvents().get(0).getType());
    }
    
    @Test
    void deberiaPublicarProductoDeTemporadaSinInventario() {
        // Given
        Producto producto = crearProductoConTemporadaSinInventario();
        
        // When
        producto.publicar();
        
        // Then
        assertEquals(EstadoPublicacion.PUBLICADO, producto.getEstadoPublicacion());
    }
    
    @Test
    void noDeberiaPublicarProductoSinInventarioNiTemporada() {
        // Given
        Producto producto = crearProductoSinInventarioNiTemporada();
        
        // When & Then
        assertThrows(IllegalStateException.class, () -> producto.publicar());
    }
    
    @Test
    void deberiaActualizarInventarioYEmitirEventoSiSeAgota() {
        // Given
        Producto producto = crearProductoValido();
        producto.publicar();
        producto.clearDomainEvents(); // Limpiar eventos previos
        
        // When
        producto.actualizarInventario(-25); // Agotar todo el inventario
        
        // Then
        assertEquals(0, producto.getInventarioActual().getCantidad());
        assertEquals(1, producto.getDomainEvents().size());
        assertEquals("StockAgotado", producto.getDomainEvents().get(0).getType());
    }
    
    @Test
    void noDeberiaPermitirInventarioNegativo() {
        // Given
        Producto producto = crearProductoValido();
        
        // When & Then
        assertThrows(IllegalArgumentException.class, 
                    () -> producto.actualizarInventario(-30));
    }
    
    @Test
    void deberiaDespublicarProducto() {
        // Given
        Producto producto = crearProductoValido();
        producto.publicar();
        producto.clearDomainEvents();
        
        // When
        producto.despublicar("Sin stock");
        
        // Then
        assertEquals(EstadoPublicacion.NO_DISPONIBLE, producto.getEstadoPublicacion());
        assertEquals(1, producto.getDomainEvents().size());
        assertEquals("ProductoDespublicado", producto.getDomainEvents().get(0).getType());
    }
    
    private Producto crearProductoValido() {
        return new Producto(
            new NombreProducto("Café madurito"),
            Categoria.CAFE,
            "Descripción",
            ProductorId.of("PROD-9"),
            ZonaVeredalId.of("ZV-CAUCA-POPAYAN"),
            UnidadComercializacion.LIBRA,
            Dinero.of(BigDecimal.valueOf(12000)),
            Set.of(Temporada.VERANO),
            Set.of(Etiqueta.of("orgánico")),
            new Inventario(25)
        );
    }
    
    private Producto crearProductoConTemporadaSinInventario() {
        return new Producto(
            new NombreProducto("Mango de temporada"),
            Categoria.FRUTAS,
            "Mango de temporada",
            ProductorId.of("PROD-5"),
            ZonaVeredalId.of("ZV-CAUCA-POPAYAN"),
            UnidadComercializacion.KILO,
            Dinero.of(BigDecimal.valueOf(5000)),
            Set.of(Temporada.VERANO),
            new HashSet<>(),
            new Inventario(0)
        );
    }
    
    private Producto crearProductoSinInventarioNiTemporada() {
        return new Producto(
            new NombreProducto("Producto sin disponibilidad"),
            Categoria.FRUTAS,
            "Sin disponibilidad",
            ProductorId.of("PROD-1"),
            ZonaVeredalId.of("ZV-CAUCA-POPAYAN"),
            UnidadComercializacion.KILO,
            Dinero.of(BigDecimal.valueOf(1000)),
            new HashSet<>(),
            new HashSet<>(),
            new Inventario(0)
        );
    }
}
