package com.catalogo.domain.model;

import java.time.LocalDateTime;

public class Inventario {
    private int cantidad;
    private LocalDateTime ultimaActualizacion;
    
    public Inventario(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        this.cantidad = cantidad;
        this.ultimaActualizacion = LocalDateTime.now();
    }
    
    public void incrementar(int cantidadIncremento) {
        if (cantidadIncremento < 0) {
            throw new IllegalArgumentException("El incremento debe ser positivo");
        }
        this.cantidad += cantidadIncremento;
        this.ultimaActualizacion = LocalDateTime.now();
    }
    
    public void decrementar(int cantidadDecremento) {
        if (cantidadDecremento < 0) {
            throw new IllegalArgumentException("El decremento debe ser positivo");
        }
        if (this.cantidad - cantidadDecremento < 0) {
            throw new IllegalArgumentException("No hay suficiente inventario disponible");
        }
        this.cantidad -= cantidadDecremento;
        this.ultimaActualizacion = LocalDateTime.now();
    }
    
    public void ajustar(int delta) {
        if (delta > 0) {
            incrementar(delta);
        } else if (delta < 0) {
            decrementar(-delta);
        }
        // Si delta es 0, no hace nada
    }
    
    public boolean estaAgotado() {
        return cantidad == 0;
    }
    
    public boolean tieneStock() {
        return cantidad > 0;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public LocalDateTime getUltimaActualizacion() {
        return ultimaActualizacion;
    }
    
    // Para uso interno de JPA
    protected Inventario() {}
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) {
        this.ultimaActualizacion = ultimaActualizacion;
    }
}
