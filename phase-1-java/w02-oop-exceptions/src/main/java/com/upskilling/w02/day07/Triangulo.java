package com.upskilling.w02.day07;

import java.util.Objects;

public class Triangulo extends Figura {
    private double base;
    private double altura;

    public Triangulo(String nombre, double base, double altura){
        super(nombre);
        validarDimensionPositiva(base, "Base");
        this.base=base;
        validarDimensionPositiva(altura, "Altura");
        this.altura=altura;
    }

    @Override
    public double calcularArea() {return (base*altura)/2;}

    @Override
    public double calcularPerimetro() {return (base*3);}

    public double obtenerBase(){return base;}

    public double obtenerAltura(){return altura;}

    public String toString(){return "Triangulo{nombre:'" +obtenerNombre()+"', Base:"+base+", Altura:"+altura+"}";}

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        Triangulo otro = (Triangulo) o;
        return Double.compare(otro.base, base) == 0 && Double.compare(otro.altura, altura) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), base, altura);
    }

}
