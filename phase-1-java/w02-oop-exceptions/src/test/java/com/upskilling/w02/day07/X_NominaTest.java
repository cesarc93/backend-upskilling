package com.upskilling.w02.day07;

import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class X_NominaTest {

    @Test
    void deberiaCalcularSalarioTotalDeEmpleadoBase(){
        X_Empleado emp = new X_Empleado("E-01", "Juan López", 5000.0);

        assertEquals(5000.0, emp.calcularSalarioTotal(), 0.0001);
        assertTrue(emp.toString().contains("Juan López"));
    }

    @Test
    void deberiaCalcularSalarioTotalDeGerenteConBono(){
        X_Gerente gerente = new X_Gerente("G-01", "Arturo Ramírez", 8000.0, 600.0);

        assertEquals(8600.0, gerente.calcularSalarioTotal());
        assertTrue(gerente.toString().contains("G-01"));

    }

    @Test
    void deberiaCalcularSalarioTotalDeDesarrolladorConHorasExtra(){
        X_Desarrollador developer = new X_Desarrollador("D-01", "Pedro Pérez", 6000.0, 4,100.0);

        assertEquals(6400, developer.calcularSalarioTotal());
        assertTrue(developer.toString().contains("Pedro Pérez"));
    }

    @Test
    void deberiaCalcularNominaTotalConPolimorfismo(){
        List<X_Empleado> empleados = List.of(
                new X_Gerente("G-02", "Nombre Gerente", 9500.0, 550.0),
                new X_Desarrollador("D-02", "Desarrollador Apellido", 6700.0, 3, 80)
        );

        double salariotodos=0.0;

        for (X_Empleado empleado: empleados){
            salariotodos+=empleado.calcularSalarioTotal();
        }

        double valor_esperado=9500+550+6700+(3*80);
        assertEquals(valor_esperado,salariotodos,0.0001);
    }

    @Test
    void deberiaRechazarDatosInvalidosEnNomina(){
        assertThrows(IllegalArgumentException.class, () -> new X_Empleado("E-03", "Salario Negativo", -5.0));
        assertThrows(IllegalArgumentException.class, () -> new X_Empleado("NombreVacio", " ", 0.0));
        assertThrows(IllegalArgumentException.class, () -> new X_Empleado("  ", "ID Vacio", 3500.0));
        assertThrows(IllegalArgumentException.class, () -> new X_Gerente("G-04", "Mateo López", -8700.0, 780.0));
        assertThrows(IllegalArgumentException.class, ()-> new X_Desarrollador("D-04","Iván Mendoza", 4500.0, 3, -80));
    }

    @Test
    void deberiaCumplirContratoEqualsYHashCodeEnGerenteYDesarrollador() {
        X_Gerente g1 = new X_Gerente("GER-10", "Valeria Soto", 3000.0, 800.0);
        X_Gerente g2 = new X_Gerente("GER-10", "Valeria Soto", 3000.0, 800.0);
        X_Gerente g3 = new X_Gerente("GER-10", "Valeria Soto", 3000.0, 800.0);
        X_Gerente gDistinto = new X_Gerente("GER-10", "Valeria Soto", 3000.0, 500.0);

        assertNotSame(g1, g2);
        assertEquals(g1, g2);
        assertEquals(g2, g1);
        assertEquals(g2, g3);
        assertEquals(g1, g3);
        assertEquals(g1.hashCode(), g2.hashCode());
        assertNotEquals(g1, gDistinto);
        assertNotEquals(null, g1);

        X_Desarrollador d1 = new X_Desarrollador("DEV-10", "Diego León", 2200.0, 6, 30.0);
        X_Desarrollador d2 = new X_Desarrollador("DEV-10", "Diego León", 2200.0, 6, 30.0);
        assertEquals(d1, d2);
        assertEquals(d2, d1);
        assertEquals(d1.hashCode(), d2.hashCode());
        assertNotEquals(g1, d1);
    }

}