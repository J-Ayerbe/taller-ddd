package com.catalogo.infrastructure.persistence;

import com.catalogo.domain.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JpaProductoRepository extends JpaRepository<ProductoEntity, String> {
    
    List<ProductoEntity> findByCategoria(Categoria categoria);
    
    List<ProductoEntity> findByTenantId(String tenantId);
    
    List<ProductoEntity> findByEstadoPublicacion(EstadoPublicacion estado);
    
    @Query("SELECT p FROM ProductoEntity p WHERE " +
           "(:categoria IS NULL OR p.categoria = :categoria) AND " +
           "(:tenantId IS NULL OR p.tenantId = :tenantId) AND " +
           "(:texto IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :texto, '%')) OR " +
           " LOWER(p.descripcion) LIKE LOWER(CONCAT('%', :texto, '%'))) AND " +
           "(:temporada IS NULL OR p.temporadasJson LIKE CONCAT('%', :temporada, '%'))")
    List<ProductoEntity> findByFiltros(
        @Param("categoria") Categoria categoria,
        @Param("temporada") String temporada,
        @Param("tenantId") String tenantId,
        @Param("texto") String texto
    );
}
