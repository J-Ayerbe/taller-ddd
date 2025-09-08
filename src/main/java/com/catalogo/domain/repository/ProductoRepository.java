package com.catalogo.domain.repository;

import com.catalogo.domain.model.*;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository {
    Producto save(Producto producto);
    Optional<Producto> findById(ProductoId productoId);
    List<Producto> findAll();
    List<Producto> findByCategoria(Categoria categoria);
    List<Producto> findByTenantId(ZonaVeredalId tenantId);
    List<Producto> findByEstadoPublicacion(EstadoPublicacion estado);
    List<Producto> findByFiltros(Categoria categoria, Temporada temporada, ZonaVeredalId tenantId, String texto);
    void delete(ProductoId productoId);
}
