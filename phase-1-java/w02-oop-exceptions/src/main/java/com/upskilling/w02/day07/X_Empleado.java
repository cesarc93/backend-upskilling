package com.upskilling.w02.day07;
import java.util.Objects;

public class X_Empleado {
    private final String id;
    private String nombre;
    private double salarioBase;

    public X_Empleado(String id, String nombre, double salarioBase) {
        this.id = validarTextoObligatorio(id, "El identificador del empleado");
        establecerNombre(nombre);
        establecerSalarioBase(salarioBase);
    }

    public String obtenerId() {
        return id;
    }
    public String obtenerNombre() {
        return nombre;
    }
    public double obtenerSalarioBase() {
        return salarioBase;
    }
    public double calcularSalarioTotal() {
        return salarioBase;
    }

    public void establecerNombre(String nombre) {
        this.nombre = validarTextoObligatorio(nombre, "El nombre del empleado");
    }


    public void establecerSalarioBase(double salarioBase) {
        if (Double.isNaN(salarioBase) || Double.isInfinite(salarioBase) || salarioBase <= 0.0) {
            throw new IllegalArgumentException("El salario base debe ser un número positivo mayor que cero");
        }
        this.salarioBase = salarioBase;
    }


    protected String validarTextoObligatorio(String valor, String nombreCampo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(nombreCampo + " no puede ser nulo ni estar vacío");
        }
        return valor.trim();
    }

    protected void validarMontoNoNegativo(double monto, String nombreCampo) {
        if (Double.isNaN(monto) || Double.isInfinite(monto) || monto < 0.0) {
            throw new IllegalArgumentException(nombreCampo + " no puede ser negativo");
        }
    }

    @Override
    public String toString() {
        return "Empleado{id='" + id + "', nombre='" + nombre + "', salarioBase=" + salarioBase + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        X_Empleado otro = (X_Empleado) o;
        return Objects.equals(id, otro.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), id);
    }
}
