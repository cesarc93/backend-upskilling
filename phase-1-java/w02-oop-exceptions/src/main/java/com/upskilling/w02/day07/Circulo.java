package com.upskilling.w02.day07;

import java.util.Objects;

public class Circulo extends Figura {

    private final double radio;

    public Circulo(String nombre, double radio) {
        super(nombre);
        validarDimensionPositiva(radio, "El radio");
        this.radio = radio;
    }

    public double obtenerRadio() {
        return radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2.0 * Math.PI * radio;
    }

    @Override
    public String toString() {return "Circulo{nombre='" + obtenerNombre() + "', radio=" + radio + "}";}

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        Circulo otro = (Circulo) o;
        return Double.compare(otro.radio, radio) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), radio);
    }
}