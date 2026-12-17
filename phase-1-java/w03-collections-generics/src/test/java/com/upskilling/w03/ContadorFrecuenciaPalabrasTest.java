package com.upskilling.w03;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ContadorFrecuenciaPalabrasTest {

    private final ContadorFrecuenciaPalabras contador = new ContadorFrecuenciaPalabras();

    @Test
    void debeContarFrecuenciasIgnorandoMayusculasYEspacios() {
        List<String> palabras = List.of("Java", " java ", "Codigo", "JAVA", "codigo");

        Map<String, Integer> resultado = contador.contar(palabras);

        assertEquals(3, resultado.get("java"));
        assertEquals(2, resultado.get("codigo"));
        assertEquals(2, resultado.size());
    }

    @Test
    void debeIgnorarNulosYVaciosEnLista() {
        List<String> palabras = java.util.Arrays.asList(null, "", "   ", "map");

        Map<String, Integer> resultado = contador.contar(palabras);

        assertEquals(1, resultado.size());
        assertEquals(1, resultado.get("map"));
    }

    @Test
    void debeContarPalabrasDesdeTextoConPuntuacion() {
        String texto = "Hola, mundo! Hola Java, hola código.";

        Map<String, Integer> resultado = contador.contarDesdeTexto(texto);

        assertEquals(3, resultado.get("hola"));
        assertEquals(1, resultado.get("mundo"));
        assertEquals(1, resultado.get("java"));
        assertEquals(1, resultado.get("código"));
    }

    @Test
    void debeDevolverMapaVacioCuandoEntradaEsNulaOVacia() {
        assertTrue(contador.contar(null).isEmpty());
        assertTrue(contador.contar(List.of()).isEmpty());
        assertTrue(contador.contarDesdeTexto(null).isEmpty());
        assertTrue(contador.contarDesdeTexto("   ").isEmpty());
    }
}