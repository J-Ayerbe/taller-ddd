package com.catalogo.infrastructure.repository;

import com.catalogo.domain.model.*;
import com.catalogo.domain.repository.ProductoRepository;
import com.catalogo.infrastructure.persistence.JpaProductoRepository;
import com.catalogo.infrastructure.persistence.ProductoEntity;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ProductoRepositoryImpl implements ProductoRepository {
    
    private final JpaProductoRepository jpaRepository;
    
    public ProductoRepositoryImpl(JpaProductoRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }
    
    @Override
    public Producto save(Producto producto) {
        ProductoEntity entity = ProductoEntity.fromDomain(producto);
        ProductoEntity savedEntity = jpaRepository.save(entity);
        return savedEntity.toDomain();
    }
    
    @Override
    public Optional<Producto> findById(ProductoId productoId) {
        return jpaRepository.findById(productoId.getValue())
            .map(ProductoEntity::toDomain);
    }
    
    @Override
    public List<Producto> findAll() {
        return jpaRepository.findAll().stream()
            .map(ProductoEntity::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Producto> findByCategoria(Categoria categoria) {
        return jpaRepository.findByCategoria(categoria).stream()
            .map(ProductoEntity::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Producto> findByTenantId(ZonaVeredalId tenantId) {
        return jpaRepository.findByTenantId(tenantId.getValue()).stream()
            .map(ProductoEntity::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Producto> findByEstadoPublicacion(EstadoPublicacion estado) {
        return jpaRepository.findByEstadoPublicacion(estado).stream()
            .map(ProductoEntity::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Producto> findByFiltros(Categoria categoria, Temporada temporada, 
                                       ZonaVeredalId tenantId, String texto) {
        String temporadaStr = temporada != null ? temporada.name() : null;
        String tenantIdStr = tenantId != null ? tenantId.getValue() : null;
        
        return jpaRepository.findByFiltros(categoria, temporadaStr, tenantIdStr, texto).stream()
            .map(ProductoEntity::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public void delete(ProductoId productoId) {
        jpaRepository.deleteById(productoId.getValue());
    }
}
