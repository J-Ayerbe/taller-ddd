package com.catalogo.application.usecase;

import com.catalogo.application.dto.ProductoResponse;
import com.catalogo.domain.model.*;
import com.catalogo.domain.repository.ProductoRepository;
import com.catalogo.domain.service.DisponibilidadService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class BuscarProductosUseCase {
    
    private final ProductoRepository productoRepository;
    private final DisponibilidadService disponibilidadService;
    
    public BuscarProductosUseCase(ProductoRepository productoRepository,
                                 DisponibilidadService disponibilidadService) {
        this.productoRepository = productoRepository;
        this.disponibilidadService = disponibilidadService;
    }
    
    public List<ProductoResponse> execute(Categoria categoria, Temporada temporada, 
                                        String tenantId, String texto) {
        ZonaVeredalId zonaVeredal = tenantId != null ? ZonaVeredalId.of(tenantId) : null;
        
        List<Producto> productos = productoRepository.findByFiltros(categoria, temporada, zonaVeredal, texto);
        
        return productos.stream()
            .map(producto -> {
                boolean disponible = disponibilidadService.estaDisponible(producto);
                return ProductoResponse.from(producto, disponible);
            })
            .collect(Collectors.toList());
    }
    
    public ProductoResponse findById(String productoIdStr) {
        ProductoId productoId = ProductoId.of(productoIdStr);
        
        Producto producto = productoRepository.findById(productoId)
            .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + productoIdStr));
        
        boolean disponible = disponibilidadService.estaDisponible(producto);
        return ProductoResponse.from(producto, disponible);
    }
}
