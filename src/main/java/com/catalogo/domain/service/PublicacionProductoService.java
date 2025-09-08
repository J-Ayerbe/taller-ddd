package com.catalogo.domain.service;

import com.catalogo.domain.model.Producto;
import org.springframework.stereotype.Service;

@Service
public class PublicacionProductoService {
    
    public void publicar(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        
        // La validación de invariantes se hace dentro del método publicar() del agregado
        producto.publicar();
    }
    
    public boolean puedeSerPublicado(Producto producto) {
        if (producto == null) {
            return false;
        }
        
        try {
            // Intentamos validar las invariantes sin modificar el estado
            return producto.getNombre() != null &&
                   producto.getCategoria() != null &&
                   producto.getProductorId() != null &&
                   producto.getTenantId() != null &&
                   producto.getUnidad() != null &&
                   producto.getPrecio() != null &&
                   (producto.getInventarioActual().tieneStock() || !producto.getTemporadas().isEmpty());
        } catch (Exception e) {
            return false;
        }
    }
}
