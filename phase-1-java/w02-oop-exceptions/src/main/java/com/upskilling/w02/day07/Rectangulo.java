package com.upskilling.w02.day07;

import java.util.Objects;

public class Rectangulo extends Figura {

    private final double base;
    private final double altura;

    public Rectangulo(String nombre, double base, double altura) {
        super(nombre);
        validarDimensionPositiva(base, "La base");
        validarDimensionPositiva(altura, "La altura");
        this.base = base;
        this.altura = altura;
    }

    public double obtenerBase() {
        return base;
    }

    public double obtenerAltura() {
        return altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2.0 * (base + altura);
    }

    @Override
    public String toString() {
        return "Rectangulo{nombre='" + obtenerNombre() + "', base=" + base + ", altura=" + altura + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        Rectangulo otro = (Rectangulo) o;
        return Double.compare(otro.base, base) == 0 && Double.compare(otro.altura, altura) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), base, altura);
    }
}