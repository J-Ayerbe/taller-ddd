package com.catalogo.domain.service;

import com.catalogo.domain.model.Producto;
import com.catalogo.domain.model.Temporada;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Month;

@Service
public class DisponibilidadService {
    
    public boolean estaDisponible(Producto producto, LocalDate fecha) {
        if (producto == null || fecha == null) {
            return false;
        }
        
        // Si tiene inventario disponible, está disponible
        if (producto.getInventarioActual().tieneStock()) {
            return true;
        }
        
        // Si no tiene inventario, verificar si es temporada
        return esTemporadaActual(producto, fecha);
    }
    
    public boolean estaDisponible(Producto producto) {
        return estaDisponible(producto, LocalDate.now());
    }
    
    private boolean esTemporadaActual(Producto producto, LocalDate fecha) {
        if (producto.getTemporadas().isEmpty()) {
            return false;
        }
        
        // Si tiene "TODO_EL_ANO", siempre está disponible
        if (producto.getTemporadas().contains(Temporada.TODO_EL_ANO)) {
            return true;
        }
        
        // Determinar temporada actual basada en el mes
        // En Colombia (Cauca): Verano (diciembre-marzo), Invierno (abril-noviembre)
        Temporada temporadaActual = determinarTemporadaActual(fecha);
        
        return producto.getTemporadas().contains(temporadaActual);
    }
    
    private Temporada determinarTemporadaActual(LocalDate fecha) {
        Month mes = fecha.getMonth();
        
        // Temporada de verano: diciembre, enero, febrero, marzo
        if (mes == Month.DECEMBER || mes == Month.JANUARY || 
            mes == Month.FEBRUARY || mes == Month.MARCH) {
            return Temporada.VERANO;
        } else {
            // Temporada de invierno: abril a noviembre
            return Temporada.INVIERNO;
        }
    }
}
