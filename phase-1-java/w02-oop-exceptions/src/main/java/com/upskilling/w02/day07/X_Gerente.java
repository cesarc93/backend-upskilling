package com.upskilling.w02.day07;
import java.util.Objects;

public class X_Gerente extends X_Empleado{
    private double bonoGestion;

    public X_Gerente(String id, String nombre, double salarioBase, double bonoGestion) {
        super(id, nombre, salarioBase);
        establecerBonoGestion(bonoGestion);
    }

    public double obtenerBonoGestion() {
        return bonoGestion;
    }

    public void establecerBonoGestion(double bonoGestion) {
        validarMontoNoNegativo(bonoGestion, "El bono de gestión");
        this.bonoGestion = bonoGestion;
    }

    @Override
    public double calcularSalarioTotal() {
        return obtenerSalarioBase() + bonoGestion;
    }

    @Override
    public String toString() {
        return "Gerente{id='" + obtenerId() + "', nombre='" + obtenerNombre()
                + "', salarioBase=" + obtenerSalarioBase() + ", bonoGestion=" + bonoGestion + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        X_Gerente otro = (X_Gerente) o;
        return Double.compare(otro.bonoGestion, bonoGestion) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), bonoGestion);
    }
}
