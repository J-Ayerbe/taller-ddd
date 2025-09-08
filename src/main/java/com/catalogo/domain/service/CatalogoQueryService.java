package com.catalogo.domain.service;

import com.catalogo.domain.model.*;
import com.catalogo.domain.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CatalogoQueryService {
    
    private final ProductoRepository productoRepository;
    private final DisponibilidadService disponibilidadService;
    
    public CatalogoQueryService(ProductoRepository productoRepository, 
                               DisponibilidadService disponibilidadService) {
        this.productoRepository = productoRepository;
        this.disponibilidadService = disponibilidadService;
    }
    
    public List<Producto> buscar(Categoria categoria, Temporada temporada, 
                                ZonaVeredalId zona, String texto) {
        return productoRepository.findByFiltros(categoria, temporada, zona, texto)
            .stream()
            .filter(producto -> producto.getEstadoPublicacion() == EstadoPublicacion.PUBLICADO)
            .collect(Collectors.toList());
    }
    
    public List<Producto> buscarDisponibles(Categoria categoria, Temporada temporada, 
                                          ZonaVeredalId zona, String texto) {
        return buscar(categoria, temporada, zona, texto)
            .stream()
            .filter(disponibilidadService::estaDisponible)
            .collect(Collectors.toList());
    }
    
    public List<Producto> buscarPorCategoria(Categoria categoria) {
        return productoRepository.findByCategoria(categoria)
            .stream()
            .filter(producto -> producto.getEstadoPublicacion() == EstadoPublicacion.PUBLICADO)
            .collect(Collectors.toList());
    }
    
    public List<Producto> buscarPorZona(ZonaVeredalId zona) {
        return productoRepository.findByTenantId(zona)
            .stream()
            .filter(producto -> producto.getEstadoPublicacion() == EstadoPublicacion.PUBLICADO)
            .collect(Collectors.toList());
    }
}
