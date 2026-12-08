package com.upskilling.w02.day07;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FiguraTest {

    @Test
    void deberiaCalcularAreaYPerimetroDeCirculo() {
        Figura circulo = new Circulo("Círculo unitario", 3.5);

        //assertEquals(Math.PI, circulo.calcularArea(), 0.0001);
        assertEquals(Math.PI*3.5*3.5, circulo.calcularArea(), 0.0001);
        assertEquals(2.0 * Math.PI*3.5, circulo.calcularPerimetro(), 0.0001);

    }

    @Test
    void deberiaCalcularAreaYPerimetroDeRectangulo() {
        Figura rectangulo = new Rectangulo("Rectángulo base", 4.0, 5.0);

        assertEquals(20.0, rectangulo.calcularArea(), 0.0001);
        assertEquals(18.0, rectangulo.calcularPerimetro(), 0.0001);
    }
    @Test
    void deberiaCalcularAreaYPerimetroDeTriangulo(){
        Figura triangulo = new Triangulo("Triángulo equilátero", 5, 4.5);

        assertEquals(11.25, triangulo.calcularArea(), 0.0001);
        assertEquals(15, triangulo.calcularPerimetro(), 0.0001);
    }

    @Test
    void deberiaAplicarPolimorfismoEnColeccionDeFiguras() {
        List<Figura> figuras = List.of(
                new Circulo("Círculo pequeño", 2.0),
                new Rectangulo("Rectángulo mediano", 3.0, 4.0),
                new Triangulo ("Triángulo equilatero", 7.4, 6.5)
        );

        double areaTotal = 0.0;
        for (Figura figura : figuras) {
            areaTotal += figura.calcularArea();
        }

        double esperado = (Math.PI * 4.0) + 12.0+24.05;
        assertEquals(esperado, areaTotal, 0.0001);
    }

    @Test
    void deberiaRechazarDimensionesONombresInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new Circulo("   ", 2.0));
        assertThrows(IllegalArgumentException.class, () -> new Circulo("Círculo inválido", 0.0));
        assertThrows(IllegalArgumentException.class, () -> new Circulo("Círculo negativo", -3.0));
        assertThrows(IllegalArgumentException.class, () -> new Rectangulo("Rectángulo inválido", 5.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> new Rectangulo("Rectángulo negativo", -2.0, 4.0));
        assertThrows(IllegalArgumentException.class,() -> new Triangulo("Triangulo inválido",6.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> new Triangulo("Triángulo negativo", -3.0, 2.4));
        assertThrows(IllegalArgumentException.class, () -> new Triangulo("  ", 7.0, 6.5));
    }

    @Test
    void deberiaCumplirContratoEqualsYHashCodeEnCirculo() {
        Circulo c1 = new Circulo("Rueda", 5.0);
        Circulo c2 = new Circulo("Rueda", 5.0);
        Circulo c3 = new Circulo("Rueda", 5.0);
        Circulo distintoRadio = new Circulo("Rueda", 8.0);
        Circulo distintoNombre = new Circulo("Engranaje", 5.0);

        assertNotSame(c1, c2);

        // Reflexividad y simetría
        //assertEquals(c1, c1);
        assertEquals(c1, c2);
        assertEquals(c2, c1);

        // Transitividad
        assertEquals(c2, c3);
        assertEquals(c1, c3);

        // Coherencia con hashCode
        assertEquals(c1.hashCode(), c2.hashCode());
        assertEquals(c1.hashCode(), c3.hashCode());

        // Diferencias, null y otro tipo
        assertNotEquals(c1, distintoRadio);
        assertNotEquals(c1, distintoNombre);
        assertNotEquals(null, c1);
        assertTrue(c1.toString().contains("Rueda"));
    }

    @Test
    void deberiaCumplirContratoEqualsYHashCodeEnRectangulo() {
        Rectangulo r1 = new Rectangulo("Mesa", 2.0, 3.0);
        Rectangulo r2 = new Rectangulo("Mesa", 2.0, 3.0);
        Rectangulo r3 = new Rectangulo("Mesa", 2.0, 3.0);
        Rectangulo diferente = new Rectangulo("Mesa", 3.0, 2.0);

        assertNotSame(r1, r2);
        //assertEquals(r1, r1);
        assertEquals(r1, r2);
        assertEquals(r2, r1);
        assertEquals(r2, r3);
        assertEquals(r1, r3);
        assertEquals(r1.hashCode(), r2.hashCode());
        assertNotEquals(r1, diferente);
        assertNotEquals(null, r1);
        assertTrue(r1.toString().contains("Mesa"));
    }
}