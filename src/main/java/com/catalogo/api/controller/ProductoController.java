package com.catalogo.api.controller;

import com.catalogo.application.dto.CrearProductoRequest;
import com.catalogo.application.dto.ProductoResponse;
import com.catalogo.application.usecase.*;
import com.catalogo.domain.model.Categoria;
import com.catalogo.domain.model.Temporada;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
@CrossOrigin(origins = "*")
public class ProductoController {
    
    private final CrearProductoUseCase crearProductoUseCase;
    private final PublicarProductoUseCase publicarProductoUseCase;
    private final AjustarInventarioUseCase ajustarInventarioUseCase;
    private final BuscarProductosUseCase buscarProductosUseCase;
    
    public ProductoController(CrearProductoUseCase crearProductoUseCase,
                             PublicarProductoUseCase publicarProductoUseCase,
                             AjustarInventarioUseCase ajustarInventarioUseCase,
                             BuscarProductosUseCase buscarProductosUseCase) {
        this.crearProductoUseCase = crearProductoUseCase;
        this.publicarProductoUseCase = publicarProductoUseCase;
        this.ajustarInventarioUseCase = ajustarInventarioUseCase;
        this.buscarProductosUseCase = buscarProductosUseCase;
    }
    
    @PostMapping
    public ResponseEntity<ProductoResponse> crearProducto(@Valid @RequestBody CrearProductoRequest request) {
        try {
            ProductoResponse response = crearProductoUseCase.execute(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/{id}/publicar")
    public ResponseEntity<ProductoResponse> publicarProducto(@PathVariable String id) {
        try {
            ProductoResponse response = publicarProductoUseCase.execute(id);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/{id}/inventario/ajustar")
    public ResponseEntity<ProductoResponse> ajustarInventario(
            @PathVariable String id, 
            @RequestBody AjustarInventarioRequest request) {
        try {
            ProductoResponse response = ajustarInventarioUseCase.execute(id, request.getDelta());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponse> obtenerProducto(@PathVariable String id) {
        try {
            ProductoResponse response = buscarProductosUseCase.findById(id);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<ProductoResponse>> buscarProductos(
            @RequestParam(required = false) Categoria categoria,
            @RequestParam(required = false) Temporada temporada,
            @RequestParam(required = false) String tenantId,
            @RequestParam(required = false) String q) {
        
        List<ProductoResponse> productos = buscarProductosUseCase.execute(categoria, temporada, tenantId, q);
        return ResponseEntity.ok(productos);
    }
    
    // DTOs internos
    public static class AjustarInventarioRequest {
        private int delta;
        
        public AjustarInventarioRequest() {}
        
        public int getDelta() { return delta; }
        public void setDelta(int delta) { this.delta = delta; }
    }
}
