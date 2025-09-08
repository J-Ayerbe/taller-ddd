package com.catalogo.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Dinero {
    private final BigDecimal monto;
    private final String moneda;
    
    public Dinero(BigDecimal monto, String moneda) {
        if (monto == null || monto.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El monto debe ser mayor o igual a cero");
        }
        if (moneda == null || !moneda.equals("COP")) {
            throw new IllegalArgumentException("Solo se acepta moneda COP");
        }
        this.monto = monto;
        this.moneda = moneda;
    }
    
    public static Dinero of(BigDecimal monto) {
        return new Dinero(monto, "COP");
    }
    
    public static Dinero of(double monto) {
        return new Dinero(BigDecimal.valueOf(monto), "COP");
    }
    
    public BigDecimal getMonto() {
        return monto;
    }
    
    public String getMoneda() {
        return moneda;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dinero dinero = (Dinero) o;
        return Objects.equals(monto, dinero.monto) && Objects.equals(moneda, dinero.moneda);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(monto, moneda);
    }
    
    @Override
    public String toString() {
        return String.format("%s %s", monto, moneda);
    }
}
