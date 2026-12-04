package com.upskilling.w02.day07;
import java.util.Objects;

public class X_Desarrollador  extends X_Empleado{
    private int horasExtra;
    private double tarifaHoraExtra;

    public X_Desarrollador(String id, String nombre, double salarioBase, int horasExtra, double tarifaHoraExtra) {
        super(id, nombre, salarioBase);
        establecerHorasExtra(horasExtra);
        establecerTarifaHoraExtra(tarifaHoraExtra);
    }

    public int obtenerHorasExtra() {return horasExtra;}

    public void establecerHorasExtra(int horasExtra) {
        if (horasExtra < 0) {
            throw new IllegalArgumentException("Las horas extra no pueden ser negativas");
        }
        this.horasExtra = horasExtra;
    }

    public double obtenerTarifaHoraExtra() {return tarifaHoraExtra;}

    public void establecerTarifaHoraExtra(double tarifaHoraExtra) {
        validarMontoNoNegativo(tarifaHoraExtra, "La tarifa por hora extra");
        this.tarifaHoraExtra = tarifaHoraExtra;
    }

    @Override
    public double calcularSalarioTotal() {
        return obtenerSalarioBase() + (horasExtra * tarifaHoraExtra);
    }

    @Override
    public String toString() {
        return "Desarrollador{id='" + obtenerId() + "', nombre='" + obtenerNombre()
                + "', salarioBase=" + obtenerSalarioBase() + ", horasExtra=" + horasExtra
                + ", tarifaHoraExtra=" + tarifaHoraExtra + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!super.equals(o)) {
            return false;
        }
        X_Desarrollador otro = (X_Desarrollador) o;
        return horasExtra == otro.horasExtra && Double.compare(otro.tarifaHoraExtra, tarifaHoraExtra) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), horasExtra, tarifaHoraExtra);
    }
}

/*void deberiaCalcularSalarioTotalDeEmpleadoBase()
void deberiaCalcularSalarioTotalDeGerenteConBono()
void deberiaCalcularSalarioTotalDeDesarrolladorConHorasExtra()
void deberiaCalcularNominaTotalConPolimorfismo()
void deberiaRechazarDatosInvalidosEnNomina()
void deberiaCumplirContratoEqualsYHashCodeEnGerenteYDesarrollador()

* */
