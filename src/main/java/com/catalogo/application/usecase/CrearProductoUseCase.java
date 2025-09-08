package com.catalogo.application.usecase;

import com.catalogo.application.dto.CrearProductoRequest;
import com.catalogo.application.dto.ProductoResponse;
import com.catalogo.domain.model.*;
import com.catalogo.domain.repository.ProductoRepository;
import com.catalogo.domain.service.DisponibilidadService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class CrearProductoUseCase {
    
    private final ProductoRepository productoRepository;
    private final DisponibilidadService disponibilidadService;
    
    public CrearProductoUseCase(ProductoRepository productoRepository, 
                               DisponibilidadService disponibilidadService) {
        this.productoRepository = productoRepository;
        this.disponibilidadService = disponibilidadService;
    }
    
    public ProductoResponse execute(CrearProductoRequest request) {
        // Crear Value Objects
        NombreProducto nombre = new NombreProducto(request.getNombre());
        ProductorId productorId = ProductorId.of(request.getProductorId());
        ZonaVeredalId tenantId = ZonaVeredalId.of(request.getTenantId());
        Dinero precio = Dinero.of(request.getPrecio().getMonto());
        
        // Crear temporadas
        Set<Temporada> temporadas = request.getTemporadas() != null ? 
            request.getTemporadas() : new HashSet<>();
        
        // Crear etiquetas
        Set<Etiqueta> etiquetas = request.getEtiquetas() != null ?
            request.getEtiquetas().stream()
                .map(Etiqueta::of)
                .collect(Collectors.toSet()) : new HashSet<>();
        
        // Crear inventario
        int cantidadInventario = request.getInventario() != null ? 
            request.getInventario().getCantidad() : 0;
        Inventario inventario = new Inventario(cantidadInventario);
        
        // Crear el producto
        Producto producto = new Producto(
            nombre,
            request.getCategoria(),
            request.getDescripcion(),
            productorId,
            tenantId,
            request.getUnidad(),
            precio,
            temporadas,
            etiquetas,
            inventario
        );
        
        // Guardar
        Producto productoGuardado = productoRepository.save(producto);
        
        // Verificar disponibilidad
        boolean disponible = disponibilidadService.estaDisponible(productoGuardado);
        
        return ProductoResponse.from(productoGuardado, disponible);
    }
}
