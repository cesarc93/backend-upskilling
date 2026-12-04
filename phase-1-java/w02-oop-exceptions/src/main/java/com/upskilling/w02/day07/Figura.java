package com.upskilling.w02.day07;

import java.util.Objects;

public abstract class Figura {

    private final String nombre;

    protected Figura(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la figura no puede ser nulo ni estar vacío");
        }
        this.nombre = nombre.trim();
    }

    public String obtenerNombre() {
        return nombre;
    }

    public abstract double calcularArea();

    public abstract double calcularPerimetro();

    protected void validarDimensionPositiva(double valor, String nombreDimension) {
        if (Double.isNaN(valor) || Double.isInfinite(valor) || valor <= 0.0) {
            throw new IllegalArgumentException(nombreDimension + " debe ser un número positivo mayor que cero");
        }
    }

    @Override
    public String toString() {
        return "Figura{nombre='" + nombre + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Figura otra = (Figura) o;
        return Objects.equals(nombre, otra.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), nombre);
    }
}