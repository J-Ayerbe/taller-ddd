package com.catalogo.application.usecase;

import com.catalogo.application.dto.ProductoResponse;
import com.catalogo.domain.model.Producto;
import com.catalogo.domain.model.ProductoId;
import com.catalogo.domain.repository.ProductoRepository;
import com.catalogo.domain.service.DisponibilidadService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AjustarInventarioUseCase {
    
    private final ProductoRepository productoRepository;
    private final DisponibilidadService disponibilidadService;
    
    public AjustarInventarioUseCase(ProductoRepository productoRepository,
                                   DisponibilidadService disponibilidadService) {
        this.productoRepository = productoRepository;
        this.disponibilidadService = disponibilidadService;
    }
    
    public ProductoResponse execute(String productoIdStr, int delta) {
        ProductoId productoId = ProductoId.of(productoIdStr);
        
        Producto producto = productoRepository.findById(productoId)
            .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + productoIdStr));
        
        // Ajustar inventario (esto puede emitir eventos de dominio)
        producto.actualizarInventario(delta);
        
        // Guardar cambios
        Producto productoActualizado = productoRepository.save(producto);
        
        // Verificar disponibilidad
        boolean disponible = disponibilidadService.estaDisponible(productoActualizado);
        
        return ProductoResponse.from(productoActualizado, disponible);
    }
}
