package com.catalogo.application.usecase;

import com.catalogo.application.dto.ProductoResponse;
import com.catalogo.domain.model.Producto;
import com.catalogo.domain.model.ProductoId;
import com.catalogo.domain.repository.ProductoRepository;
import com.catalogo.domain.service.DisponibilidadService;
import com.catalogo.domain.service.PublicacionProductoService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PublicarProductoUseCase {
    
    private final ProductoRepository productoRepository;
    private final PublicacionProductoService publicacionService;
    private final DisponibilidadService disponibilidadService;
    
    public PublicarProductoUseCase(ProductoRepository productoRepository,
                                  PublicacionProductoService publicacionService,
                                  DisponibilidadService disponibilidadService) {
        this.productoRepository = productoRepository;
        this.publicacionService = publicacionService;
        this.disponibilidadService = disponibilidadService;
    }
    
    public ProductoResponse execute(String productoIdStr) {
        ProductoId productoId = ProductoId.of(productoIdStr);
        
        Producto producto = productoRepository.findById(productoId)
            .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + productoIdStr));
        
        // Publicar usando el servicio de dominio
        publicacionService.publicar(producto);
        
        // Guardar cambios
        Producto productoActualizado = productoRepository.save(producto);
        
        // Verificar disponibilidad
        boolean disponible = disponibilidadService.estaDisponible(productoActualizado);
        
        return ProductoResponse.from(productoActualizado, disponible);
    }
}
