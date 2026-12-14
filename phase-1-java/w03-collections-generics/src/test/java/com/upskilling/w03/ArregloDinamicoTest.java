package com.upskilling.w03;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArregloDinamicoTest {

    @Test
    void deberiaAgregarObtenerEstablecerYEliminarElementosCorrectamente() {
        ArregloDinamico<String> lista = new ArregloDinamico<>();
        assertTrue(lista.estaVacio());
        assertEquals(0, lista.obtenerTamanio());

        lista.agregar("A");
        lista.agregar("B");
        lista.agregar("C");

        assertFalse(lista.estaVacio());
        assertEquals(3, lista.obtenerTamanio());
        assertEquals("B", lista.obtener(1));

        String valorReemplazado = lista.establecer(1, "B2");
        assertEquals("B", valorReemplazado);
        assertEquals("B2", lista.obtener(1));

        String valorEliminado = lista.eliminar(0);
        assertEquals("A", valorEliminado);
        assertEquals(2, lista.obtenerTamanio());
        assertEquals("B2", lista.obtener(0));
        assertEquals("C", lista.obtener(1));
    }

    @Test
    void deberiaAumentarLaCapacidadAutomaticamenteAlSuperarElLimite() {
        ArregloDinamico<Integer> numeros = new ArregloDinamico<>(2);
        assertEquals(2, numeros.obtenerCapacidad());

        for (int i = 0; i < 10; i++) {
            numeros.agregar(i * 10);
        }

        assertEquals(10, numeros.obtenerTamanio());
        assertTrue(numeros.obtenerCapacidad() >= 10);
        assertEquals(0, numeros.obtener(0));
        assertEquals(90, numeros.obtener(9));
    }

    @Test
    void deberiaInsertarEnUnIndiceYPermitirLaIteracion() {
        ArregloDinamico<String> letras = new ArregloDinamico<>();
        letras.agregar("A");
        letras.agregar("C");
        letras.agregar(1, "B");

        List<String> elementosRecopilados = new ArrayList<>();

        for (String elemento : letras) {
            elementosRecopilados.add(elemento);
        }

        assertEquals(List.of("A", "B", "C"), elementosRecopilados);
    }

    @Test
    void deberiaPermitirElementosNulosYLimpiezaDelArreglo() {
        ArregloDinamico<String> elementos = new ArregloDinamico<>();
        elementos.agregar(null);
        elementos.agregar("valor");

        assertEquals(2, elementos.obtenerTamanio());
        assertNull(elementos.obtener(0));

        elementos.limpiar();
        assertTrue(elementos.estaVacio());
        assertEquals(0, elementos.obtenerTamanio());
    }

    @Test
    void deberiaLanzarExcepcionAlAccederOEliminarUnIndiceInvalido() {
        ArregloDinamico<String> vacio = new ArregloDinamico<>();
        assertThrows(IndexOutOfBoundsException.class, () -> vacio.obtener(0));
        assertThrows(IndexOutOfBoundsException.class, () -> vacio.eliminar(0));

        ArregloDinamico<String> individual = new ArregloDinamico<>();
        individual.agregar("único");

        assertThrows(IndexOutOfBoundsException.class, () -> individual.obtener(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> individual.obtener(1));
        assertThrows(IndexOutOfBoundsException.class, () -> individual.establecer(1, "otro"));
    }

    @Test
    void deberiaLanzarExcepcionConCapacidadInicialNegativaYAlSuperarElIterador() {
        assertThrows(IllegalArgumentException.class, () -> new ArregloDinamico<>(-1));

        ArregloDinamico<Integer> numeros = new ArregloDinamico<>();
        numeros.agregar(1);

        Iterator<Integer> iterador = numeros.iterator();

        assertTrue(iterador.hasNext());
        assertEquals(1, iterador.next());
        assertFalse(iterador.hasNext());
        assertThrows(NoSuchElementException.class, iterador::next);
    }
}
